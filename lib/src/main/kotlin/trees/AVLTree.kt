package trees


class AVLTree<K, V> : BinarySearchTree<K, V, AVLNode<K, V>>(
    null,
    {key, value -> AVLNode(key, value)}
)
    where K : Comparable<K> {
    override fun insert(key: K, value: V) {
        TODO("Not yet implemented")
    }

    override fun delete(key: K) {
        TODO("Not yet implemented")
    }

    protected fun rebalance(node: AVLNode<K, V>) {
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

            if (node.parent == null) {
                root = newNode
            } else if (node.parent?.left == node) {
                node.parent?.left = newNode
            } else {
                node.parent?.right = newNode
            }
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

            if (node.parent == null) {
                root = newNode
            } else if (node.parent?.left == node) {
                node.parent?.left = newNode
            } else {
                node.parent?.right = newNode
            }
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
