package trees

import java.util.Deque
import java.util.LinkedList

open class BinarySearchTree<K, V, TNode>(
    override var root: TNode? = null,
    private val nodeFactory: (K, V) -> TNode,
) : Tree<K, V, TNode> where K : Comparable<K>, TNode : Node<K, V, TNode> {
    override fun insert(key: K, value: V) {
        if (root == null) {
            root = nodeFactory(key, value)
            return
        }

        var current = root
        val newNode = nodeFactory(key, value)
        var parent: TNode? = null

        while (current != null) {
            if (key < current.key) {
                parent = current
                current = current.left
            } else if (key > current.key) {
                parent = current
                current = current.right
            } else {
                current.value = value
                return
            }
        }

        if (key < parent!!.key) {
            parent.left = newNode
        } else {
            parent.right = newNode
        }

        newNode.parent = parent
    }

    override fun delete(key: K) {
        if (root == null) {
            throw NoSuchElementException("Tree is empty")
        }

        var current = root
        val isNotRoot = root?.key != key

        while (current != null) {
            if (key == current.key) {
                var descendantIsRight = false
                if (isNotRoot && current.parent!!.right == current) {
                    descendantIsRight = true
                }

                if (current.left == null && current.right == null) {
                    if (isNotRoot && descendantIsRight) {
                        current.parent!!.right = null
                    } else if (isNotRoot) {
                        current.parent!!.left = null
                    } else {
                        root = null
                    }

                    if (isNotRoot) {
                        current.parent = null
                    }

                    return
                } else if (current.left != null && current.right == null) {
                    if (isNotRoot && descendantIsRight) {
                        current.parent!!.right = current.left
                        current.left = null
                    } else if (isNotRoot) {
                        current.parent!!.left = current.left
                        current.left = null
                    } else {
                        root = current.left
                        root?.parent = null
                        current.left = null
                    }

                    if (isNotRoot) {
                        current.parent = null
                    }

                    return
                } else if (current.right != null && current.left == null) {
                    if (isNotRoot && descendantIsRight) {
                        current.parent!!.right = current.right
                        current.right = null
                    } else if (isNotRoot) {
                        current.parent!!.left = current.right
                        current.right = null
                    } else {
                        root = current.right
                        root?.parent = null
                        current.right = null
                    }

                    if (isNotRoot) {
                        current.parent = null
                    }

                    return
                } else {
                    var substitution = current.right
                    if (substitution!!.left == null) {
                        substitution.parent!!.right = substitution.right
                        if (substitution.right != null) {
                            substitution.right!!.parent = substitution.parent
                        }
                        substitution.parent = null
                        substitution.right = null
                        current.key = substitution.key
                        current.value = substitution.value
                        return
                    }

                    while (true) {
                        if (substitution!!.left == null) {
                            substitution.parent!!.left = substitution.right
                            if (substitution.right != null) {
                                substitution.right!!.parent = substitution.parent
                            }
                            substitution.parent = null
                            substitution.left = null
                            current.key = substitution.key
                            current.value = substitution.value
                            return
                        }

                        substitution = substitution.left
                    }
                }
            } else if (key < current.key) {
                current = current.left
            } else {
                current = current.right
            }
        }

        throw NoSuchElementException("Key $key is not found")
    }

    override fun get(key: K): V? {
        var current = root
        while (current != null) {
            if (current.key == key) {
                return current.value
            } else if (key < current.key) {
                current = current.left
            } else {
                current = current.right
            }
        }

        return null
    }

    override fun contains(key: K): Boolean {
        if (root == null) {
            return false
        }

        var current: TNode? = root
        while (current != null) {
            if (current.key == key) {
                return true
            } else if (key < current.key) {
                current = current.left
            } else {
                current = current.right
            }
        }

        return false
    }

    override fun bfs(): List<TNode> {
        if (root == null) {
            return emptyList()
        }

        val result = LinkedList<TNode>()
        val nodeQueue: Deque<TNode> = LinkedList<TNode>()
        nodeQueue.addLast(root)
        var currentNode: TNode? = null

        while (nodeQueue.isNotEmpty()) {
            currentNode = nodeQueue.removeFirst()
            currentNode.left?.let { nodeQueue.addLast(it) }
            currentNode.right?.let { nodeQueue.addLast(it) }
            result.add(currentNode)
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

    override fun iterator(): Iterator<Pair<K, V>> =
        object : Iterator<Pair<K, V>> {
            private val stack: Deque<TNode> = LinkedList<TNode>()

            init {
                var current = root
                while (current != null) {
                    stack.push(current)
                    current = current.left
                }
            }

            override fun hasNext(): Boolean = stack.isNotEmpty()

            override fun next(): Pair<K, V> {
                if (stack.isEmpty()) {
                    throw NoSuchElementException()
                }

                val node = stack.pop()
                var current = node.right
                while (current != null) {
                    stack.push(current)
                    current = current.left
                }

                return Pair(node.key, node.value)
            }
        }
}
