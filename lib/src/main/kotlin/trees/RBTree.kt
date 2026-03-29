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
                    key < current.key -> current.left
                    key > current.key -> current.right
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
        val node = findNode(key) ?: throw NoSuchElementException("Key $key is not found")
        val deleteResult = deleteNode(node)
        fixDelete(deleteResult.replacement, deleteResult.replacementParent)
        root?.color = Color.BLACK
    }

    private fun grandparent(current: RBNode<K, V>): RBNode<K, V>? = current.parent?.parent

    private fun uncle(current: RBNode<K, V>): RBNode<K, V>? {
        val grandparent = grandparent(current) ?: return null
        return if (current.parent == grandparent.left) grandparent.right else grandparent.left
    }

    private fun rotateLeft(current: RBNode<K, V>) {
        val pivot =
            current.right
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
            current.left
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

        while (current.parent?.color == Color.RED) {
            val parent = current.parent ?: break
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

                    current.parent?.color = Color.BLACK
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

                    current.parent?.color = Color.BLACK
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

    protected fun fixDelete(node: RBNode<K, V>?, parent: RBNode<K, V>? = node?.parent) {
        if (node == null) {
            root?.color = Color.BLACK
            return
        }

        root?.color = Color.BLACK
    }
}
