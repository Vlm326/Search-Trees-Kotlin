package trees

class RBTree<K : Comparable<K>, V>(
    root: RBNode<K, V>? = null,
) : BinarySearchTree<K, V, RBNode<K, V>>(root, ::RBNode) {
    override fun insert(
        key: K,
        value: V,
    ) {
        var parent: RBNode<K, V>? = null
        var current = root

        while (current != null) {
            parent = current
            current =
                when {
                    key < current.key -> current.left as RBNode<K, V>?
                    key > current.key -> current.right as RBNode<K, V>?
                    else -> {
                        current.value = value
                        return
                    }
                }
        }

        val newNode = RBNode(key = key, value = value, parent = parent)
        if (parent == null) {
            root = newNode
        } else if (key < parent.key) {
            parent.left = newNode
        } else {
            parent.right = newNode
        }

        fixInsert(newNode)
    }

    override fun delete(key: K) {
        super.delete(key)
        fixDelete(root)
        root?.color = Color.BLACK
    }

    private fun grandparent(current: RBNode<K, V>): RBNode<K, V>? =
        current.parent?.parent as RBNode<K, V>?

    private fun uncle(current: RBNode<K, V>): RBNode<K, V>? {
        val grandparent = grandparent(current) ?: return null
        return if (current.parent == grandparent.left) {
            grandparent.right as RBNode<K, V>?
        } else {
            grandparent.left as RBNode<K, V>?
        }
    }

    private fun rotateLeft(current: RBNode<K, V>) {
        val pivot =
            current.right as RBNode<K, V>?
                ?: throw IllegalStateException("Cannot rotate left on a node with no right child")

        current.right = pivot.left
        pivot.left?.parent = current

        pivot.parent = current.parent
        if (current.parent == null) {
            root = pivot
        } else if (current.parent?.left == current) {
            current.parent?.left = pivot
        } else {
            current.parent?.right = pivot
        }

        pivot.left = current
        current.parent = pivot
    }

    private fun rotateRight(current: RBNode<K, V>) {
        val pivot =
            current.left as RBNode<K, V>?
                ?: throw IllegalStateException("Cannot rotate right on a node with no left child")

        current.left = pivot.right
        pivot.right?.parent = current

        pivot.parent = current.parent
        if (current.parent == null) {
            root = pivot
        } else if (current.parent?.left == current) {
            current.parent?.left = pivot
        } else {
            current.parent?.right = pivot
        }

        pivot.right = current
        current.parent = pivot
    }

    protected fun fixInsert(node: RBNode<K, V>) {
        var current = node

        while ((current.parent as RBNode<K, V>?)?.color == Color.RED) {
            val parent = current.parent as RBNode<K, V>? ?: break
            val grandparent = grandparent(current) ?: break

            if (parent == grandparent.left) {
                val uncle = uncle(current)
                if (uncle?.color == Color.RED) {
                    parent.color = Color.BLACK
                    uncle.color = Color.BLACK
                    grandparent.color = Color.RED
                    current = grandparent
                } else {
                    if (current == parent.right) {
                        current = parent
                        rotateLeft(current)
                    }

                    (current.parent as RBNode<K, V>?)?.color = Color.BLACK
                    val newGrandparent = grandparent(current)
                    if (newGrandparent != null) {
                        newGrandparent.color = Color.RED
                        rotateRight(newGrandparent)
                    }
                }
            } else {
                val uncle = uncle(current)
                if (uncle?.color == Color.RED) {
                    parent.color = Color.BLACK
                    uncle.color = Color.BLACK
                    grandparent.color = Color.RED
                    current = grandparent
                } else {
                    if (current == parent.left) {
                        current = parent
                        rotateRight(current)
                    }

                    (current.parent as RBNode<K, V>?)?.color = Color.BLACK
                    val newGrandparent = grandparent(current)
                    if (newGrandparent != null) {
                        newGrandparent.color = Color.RED
                        rotateLeft(newGrandparent)
                    }
                }
            }
        }

        root?.color = Color.BLACK
    }

    protected fun fixDelete(node: RBNode<K, V>?) {
        if (node == null) {
            root?.color = Color.BLACK
            return
        }

        root?.color = Color.BLACK
    }
}
