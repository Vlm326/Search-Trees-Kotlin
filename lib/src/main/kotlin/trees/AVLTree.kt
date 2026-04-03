package trees


class AVLTree<K, V> : BinarySearchTree<K, V, AVLNode<K, V>>(
    null,
    ::AVLNode
)
    where K : Comparable<K> {
    override fun insert(key: K, value: V) {
        super.insert(key, value)
        val node = findNode(key) ?: return
        var current: AVLNode<K, V>? = node
        while (current != null) {
            rebalance(current)
            current = current.parent
        }

    }

    override fun delete(key: K) {
        val node = findNode(key) ?: if (root == null) {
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
        if (balance == -2) {
            var newNode: AVLNode<K, V>
            if ((node.right?.left?.height ?: 0) <= (node.right?.right?.height ?: 0)) {
                newNode = rotations(node, true)
            }
            else {
                val rightNode = node.right ?: return
                node.right = rotations(rightNode, false)
                newNode = rotations(node, true)
            }
            transplant(node, newNode)

        } else if ((balance == 2)) {
            var newNode: AVLNode<K, V>
            if ((node.left?.right?.height ?: 0) <= (node.left?.left?.height ?: 0)) {
                newNode = rotations(node, false)
            }
            else {
                val leftNode = node.left ?: return
                node.left = rotations(leftNode, true)
                newNode = rotations(node, false)
            }
            transplant(node, newNode)
        }

    }

    protected fun rotations(node: AVLNode<K, V>, isLeft: Boolean): AVLNode<K, V> {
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
