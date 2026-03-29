package trees

import java.util.Deque
import java.util.LinkedList

open class BinarySearchTree<K, V, TNode>(
    override var root: TNode? = null,
    private val nodeFactory: (K, V) -> TNode
): Tree<K, V, TNode> where K: Comparable<K>, TNode : Node<K, V, TNode> {
    protected data class DeleteResult<TNode>(
        val target: TNode,
        val detached: TNode,
        val replacement: TNode?,
        val replacementParent: TNode?,
    )

    override fun insert(key: K, value: V) {
        if (root == null){
            root = nodeFactory(key, value)
            return
        }
        var current = root
        val NewNode = nodeFactory(key, value)
        var parent: TNode? = null
        while(current != null){
            if(key < current.key){
                parent = current
                current = current.left
            }else if(key > current.key){
                parent = current
                current = current.right
            }else{
                current.value = value
                return
            }
        }
        if(key < parent!!.key){
            parent.left = NewNode
        }else{
            parent.right = NewNode
        }
        NewNode.parent = parent
    }

    override fun delete(key: K) {
        val node = findNode(key) ?: if (root == null) {
            throw NoSuchElementException("Tree is empty")
        } else {
            throw NoSuchElementException("Key $key is not found")
        }
        deleteNode(node)
    }

    override fun get(key: K): V? {
        var current = root
        while(current != null){
            if(current.key == key){
                return current.value
            }else if(key < current.key){
                current = current.left
            }else{
                current = current.right
            }
        }
        return null
    }

    override fun contains(key: K): Boolean {
        if(root == null){
            return false
        }
        var current : TNode? = root
        while(current != null){
            if(current.key == key){
                return true
            }else if(key < current.key){
                current = current.left
            }else{
                current = current.right
            }
        }
        return false
    }

    override fun bfs(): List<TNode> {
        if (root == null){
            return emptyList()
        }
        val result = LinkedList<TNode>()
        val nodeQueue: Deque<TNode> = LinkedList<TNode>()
        nodeQueue.addLast(root)
        var cur : TNode? = null
        while(!nodeQueue.isEmpty()){
            cur = nodeQueue.removeFirst()
            cur.left?.let { nodeQueue.addLast(it) }
            cur.right?.let { nodeQueue.addLast(it) }
            result.add(cur)
        }
        return result
    }

    override fun bfsIterator(): Iterator<Pair<K, V>> {
        val queue: Deque<TNode> = LinkedList<TNode>()
        root?.let { queue.addLast(it) }

        return object : Iterator<Pair<K, V>> {
            override fun hasNext(): Boolean = queue.isNotEmpty()

            override fun next(): Pair<K, V> {
                if (queue.isEmpty()) {
                    throw NoSuchElementException()
                }

                val node = queue.removeFirst()
                node.left?.let { queue.addLast(it) }
                node.right?.let { queue.addLast(it) }
                return Pair(node.key, node.value)
            }
        }
    }

    override fun iterator(): Iterator<Pair<K, V>> = object : Iterator<Pair<K, V>>{
        private val stack: Deque<TNode> = LinkedList<TNode>()
        init {
            var current = root
            while(current != null){
                stack.push(current)
                current = current.left
            }
        }

        override fun hasNext(): Boolean = stack.isNotEmpty()
        override fun next(): Pair<K, V> {
            if(stack.isEmpty()) throw NoSuchElementException()
            val node = stack.pop()
            var cur = node.right
            while (cur != null){
                stack.push(cur)
                cur = cur.left
            }
            return Pair(node.key, node.value)
        }
    }

    protected fun findNode(key: K): TNode? {
        var current = root
        while (current != null) {
            current =
                when {
                    key == current.key -> return current
                    key < current.key -> current.left
                    else -> current.right
                }
        }
        return null
    }

    protected fun minimum(node: TNode): TNode {
        var current = node
        while (current.left != null) {
            current = current.left!!
        }
        return current
    }

    protected fun transplant(target: TNode, replacement: TNode?) {
        when (val parent = target.parent) {
            null -> root = replacement
            else -> if (parent.left == target) {
                parent.left = replacement
            } else {
                parent.right = replacement
            }
        }
        replacement?.parent = target.parent
    }

    protected open fun deleteNode(node: TNode): DeleteResult<TNode> {
        val target = node

        if (node.left == null) {
            val replacement = node.right
            val replacementParent = node.parent
            transplant(node, replacement)
            node.parent = null
            node.left = null
            node.right = null
            return DeleteResult(target, node, replacement, replacementParent)
        }

        if (node.right == null) {
            val replacement = node.left
            val replacementParent = node.parent
            transplant(node, replacement)
            node.parent = null
            node.left = null
            node.right = null
            return DeleteResult(target, node, replacement, replacementParent)
        }

        val successor = minimum(node.right!!)
        val replacement = successor.right
        val replacementParent: TNode?

        if (successor.parent == node) {
            replacementParent = successor
        } else {
            replacementParent = successor.parent
            transplant(successor, successor.right)
            successor.right = node.right
            successor.right?.parent = successor
        }

        transplant(node, successor)
        successor.left = node.left
        successor.left?.parent = successor

        node.parent = null
        node.left = null
        node.right = null

        return DeleteResult(target, successor, replacement, replacementParent)
    }
}
