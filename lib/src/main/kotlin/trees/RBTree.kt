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
        data class DeleteResult<TNode>(
            val replacement: TNode?,
            val replacementParent: TNode?,
        )

        fun findNode(searchKey: K): RBNode<K, V>? {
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

        fun minimum(node: RBNode<K, V>): RBNode<K, V> {
            var current = node
            while (current.left != null) {
                current = current.left!!
            }
            return current
        }

        fun transplant(target: RBNode<K, V>, replacement: RBNode<K, V>?) {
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

        fun deleteNode(node: RBNode<K, V>): DeleteResult<RBNode<K, V>> {
            if (node.left == null) {
                val replacement = node.right
                val replacementParent = node.parent
                transplant(node, replacement)
                node.parent = null
                node.left = null
                node.right = null
                return DeleteResult(replacement, replacementParent)
            }

            if (node.right == null) {
                val replacement = node.left
                val replacementParent = node.parent
                transplant(node, replacement)
                node.parent = null
                node.left = null
                node.right = null
                return DeleteResult(replacement, replacementParent)
            }

            val successor = minimum(node.right!!)
            val replacement = successor.right
            val replacementParent: RBNode<K, V>?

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

            return DeleteResult(replacement, replacementParent)
        }

        val node = findNode(key) ?: throw NoSuchElementException("Key $key is not found")
        val deleteResult = deleteNode(node)
        deleteResult.replacement?.let { fixDelete(it) }
        root?.color = Color.BLACK
    }

    protected fun fixInsert(node: RBNode<K, V>) {
        fun grandparent(current: RBNode<K, V>): RBNode<K, V>? = current.parent?.parent

        fun uncle(current: RBNode<K, V>): RBNode<K, V>? {
            val grandparent = grandparent(current) ?: return null
            return if (current.parent == grandparent.left) grandparent.right else grandparent.left
        }

        fun rotateLeft(current: RBNode<K, V>) {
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

        fun rotateRight(current: RBNode<K, V>) {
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

    protected fun fixDelete(node: RBNode<K, V>) {
        root?.color = Color.BLACK
    }
}
