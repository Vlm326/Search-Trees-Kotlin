package trees

import java.util.Deque
import java.util.LinkedList

open class BinarySearchTree<K, V, TNode>(
    override var root: TNode? = null,
    private val nodeFactory: (K, V) -> TNode
): Tree<K, V, TNode> where K: Comparable<K>, TNode : Node<K, V> {
    private val iteratorStack: Deque<TNode> = LinkedList<TNode>()
    private var iteratorInitialized = false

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
                current = current.left as TNode?
            }else if(key > current.key){
                parent = current
                current = current.right as TNode?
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
        if(root == null){
            throw NoSuchElementException("Tree is empty")
        }
        var current = root
        val copyOfRoot = root
        val isNotRoot : Boolean = copyOfRoot?.key != key
        while(current != null){
            if(key == current.key){
                var descendantIsRight = false
                if(isNotRoot && current.parent!!.right == current){
                    descendantIsRight = true
                }

                if(current.left == null && current.right == null){
                    if(isNotRoot && descendantIsRight){
                        current.parent!!.right = null
                    }else if(isNotRoot){
                        current.parent!!.left = null
                    }else{
                        root = null
                    }
                    if(isNotRoot) {
                        current.parent = null
                    }
                    return
                }else if(current.left != null && current.right == null){
                    if(isNotRoot && descendantIsRight){
                        current.parent!!.right = current.left
                        current.left = null
                    }else if(isNotRoot){
                        current.parent!!.left = current.left
                        current.left = null
                    }else{
                        root = current.left as TNode?
                        root?.parent = null
                        current.left = null
                    }
                    if(isNotRoot) {
                        current.parent = null
                    }
                    return
                }else if(current.right != null && current.left == null){
                    if(isNotRoot && descendantIsRight){
                        current.parent!!.right = current.right
                        current.right = null

                    }else if(isNotRoot){
                        current.parent!!.left = current.right
                        current.right = null
                    }else{
                        root = current.right as TNode?
                        root?.parent = null
                        current.right = null
                    }
                    if(isNotRoot) {
                        current.parent = null
                    }
                    return
                }else{
                    var substitution = current.right as TNode?
                    if(substitution!!.left == null){
                        substitution.parent!!.right = substitution.right
                        if(substitution.right != null) {
                            substitution.right!!.parent = substitution.parent
                        }
                        substitution.parent = null
                        substitution.right = null
                        current.key = substitution.key
                        current.value = substitution.value
                        return
                    }
                    while(true){
                        if(substitution!!.left == null){
                            substitution.parent!!.left = substitution.right
                            if(substitution.right != null) {
                                substitution.right!!.parent = substitution.parent
                            }
                            substitution.parent = null
                            substitution.left = null
                            current.key = substitution.key
                            current.value = substitution.value
                            return
                        }
                        substitution = substitution.left as TNode?
                    }
                }
            }else if(key < current.key){
                current = current.left as TNode?
            }else{
                current = current.right as TNode?
            }
        }
        throw NoSuchElementException("Key $key is not found")
    }

    override fun get(key: K): V? {
        var current = root
        while(current != null){
            if(current.key == key){
                return current.value
            }else if(key < current.key){
                current = current.left as TNode?
            }else{
                current = current.right as TNode?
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
                current = current.left as TNode?
            }else{
                current = current.right as TNode?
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
            (cur.left as TNode?)?.let { nodeQueue.addLast(it) }
            (cur.right as TNode?)?.let { nodeQueue.addLast(it) }
            result.add(cur)
        }
        return result
    }

    override fun bfsIterator(): Iterator<Pair<K, V>> {
        TODO("Not yet implemented")
    }

    override fun dfsIterator(): Iterator<Pair<K, V>> {
        TODO("Not yet implemented")
    }

    override fun hasNext(): Boolean {
        if (!iteratorInitialized) {
            initializeIterator()
        }
        return iteratorStack.isNotEmpty()
    }

    override fun next(): Pair<K, V> {
        if (!hasNext()) {
            throw NoSuchElementException()
        }
        val node = iteratorStack.pop()
        var current = node.right as TNode?
        while (current != null) {
            iteratorStack.push(current)
            current = current.left as TNode?
        }
        return Pair(node.key, node.value)
    }

    private fun initializeIterator() {
        iteratorInitialized = true
        iteratorStack.clear()
        var current = root
        while (current != null) {
            iteratorStack.push(current)
            current = current.left as TNode?
        }
    }
}
