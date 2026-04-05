package trees

class AVLTree<K, V> :
    BinarySearchTree<K, V, AVLNode<K, V>>(
        null,
        ::AVLNode,
    )
    where K : Comparable<K> {
    private data class DeleteResult<AVLNode>(
        val target: AVLNode,
        val detached: AVLNode,
        val replacement: AVLNode?,
        val replacementParent: AVLNode?,
    )

    private fun findNode(searchKey: K): AVLNode<K, V>? {
        var current = root
        while (current != null) {
            current =
                when {
                    searchKey == current.key -> return current
                    searchKey < current.key -> current.left
                    else -> current.right
                }
        }
        return null
    }

    private fun transplant(
        target: AVLNode<K, V>,
        replacement: AVLNode<K, V>?,
    ) {
        when (val parent = target.parent) {
            null -> {
                root = replacement
            }

            else -> {
                if (parent.left == target) {
                    parent.left = replacement
                } else {
                    parent.right = replacement
                }
            }
        }
        replacement?.parent = target.parent
    }

    private fun minimum(node: AVLNode<K, V>): AVLNode<K, V> {
        var current = node
        while (current.left != null) {
            current = current.left!!
        }
        return current
    }

    override fun insert(
        key: K,
        value: V,
    ) {
        super.insert(key, value)
        val node = findNode(key) ?: return
        var current: AVLNode<K, V>? = node
        while (current != null) {
            rebalance(current)
            current = current.parent
        }
    }

    private fun deleteNode(node: AVLNode<K, V>): DeleteResult<AVLNode<K, V>> {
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
        val replacementParent: AVLNode<K, V>?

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

    override fun delete(key: K) {
        val node =
            findNode(key) ?: if (root == null) {
                throw NoSuchElementException("Tree is empty")
            } else {
                throw NoSuchElementException("Key $key is not found")
            }

        val result = deleteNode(node)
        var current: AVLNode<K, V>? = result.replacementParent
        while (current != null) {
            rebalance(current)
            current = current.parent
        }
    }

    protected fun rebalance(node: AVLNode<K, V>) {
        node.height = 1 + maxOf(node.left?.height ?: 0, node.right?.height ?: 0)
        val balance = (node.left?.height ?: 0) - (node.right?.height ?: 0)
        val parent = node.parent

        if (balance == -2) {
            var newNode: AVLNode<K, V>
            if ((node.right?.left?.height ?: 0) <= (node.right?.right?.height ?: 0)) {
                newNode = rotations(node, true)
            } else {
                val rightNode = node.right ?: return
                node.right = rotations(rightNode, false)
                newNode = rotations(node, true)
            }

            if (parent == null) {
                root = newNode
            } else {
                if (parent.left == node) {
                    parent.left = newNode
                } else {
                    parent.right = newNode
                }
            }
        } else if ((balance == 2)) {
            var newNode: AVLNode<K, V>
            if ((node.left?.right?.height ?: 0) <= (node.left?.left?.height ?: 0)) {
                newNode = rotations(node, false)
            } else {
                val leftNode = node.left ?: return
                node.left = rotations(leftNode, true)
                newNode = rotations(node, false)
            }

            if (parent == null) {
                root = newNode
            } else {
                if (parent.left == node) {
                    parent.left = newNode
                } else {
                    parent.right = newNode
                }
            }
        }
    }

    protected fun rotations(
        node: AVLNode<K, V>,
        isLeft: Boolean,
    ): AVLNode<K, V> {
        if (isLeft) {
            val secondNode = node.right ?: return node
            node.right = secondNode.left
            secondNode.left = node

            node.right?.parent = node
            secondNode.parent = node.parent
            node.parent = secondNode

            node.height = 1 + maxOf(node.left?.height ?: 0, node.right?.height ?: 0)
            secondNode.height = 1 + maxOf(secondNode.left?.height ?: 0, secondNode.right?.height ?: 0)
            return secondNode
        } else {
            val secondNode = node.left ?: return node
            node.left = secondNode.right
            secondNode.right = node

            node.left?.parent = node
            secondNode.parent = node.parent
            node.parent = secondNode

            node.height = 1 + maxOf(node.left?.height ?: 0, node.right?.height ?: 0)
            secondNode.height = 1 + maxOf(secondNode.left?.height ?: 0, secondNode.right?.height ?: 0)
            return secondNode
        }
    }
}
