package trees

class RBTree<K : Comparable<K>, V>(
    root: RBNode<K, V>? = null,
) : BinarySearchTree<K, V, RBNode<K, V>>(root, ::RBNode) {
    private data class DeleteResult<TNode>(
        val replacement: TNode?,
        val replacementParent: TNode?,
    )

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
        var removedNode = node
        var removedColor = removedNode.color
        var replacement: RBNode<K, V>? = null
        var replacementParent: RBNode<K, V>? = null

        if (node.left == null) {
            replacement = node.right
            replacementParent = node.parent
            transplant(node, node.right)
        } else if (node.right == null) {
            replacement = node.left
            replacementParent = node.parent
            transplant(node, node.left)
        } else {
            removedNode = minimum(node.right!!)
            removedColor = removedNode.color
            replacement = removedNode.right

            if (removedNode.parent == node) {
                replacementParent = removedNode
            } else {
                replacementParent = removedNode.parent
                transplant(removedNode, removedNode.right)
                removedNode.right = node.right
                removedNode.right?.parent = removedNode
            }

            transplant(node, removedNode)
            removedNode.left = node.left
            removedNode.left?.parent = removedNode
            removedNode.color = node.color
        }

        node.parent = null
        node.left = null
        node.right = null

        if (removedColor == Color.BLACK) {
            fixDelete(replacement, replacementParent)
        }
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
        fun colorOf(current: RBNode<K, V>?): Color = current?.color ?: Color.BLACK

        var current = node
        var currentParent = parent

        while (current != root && colorOf(current) == Color.BLACK) {
            val parentNode = currentParent ?: break

            if (current == parentNode.left) {
                var sibling = parentNode.right

                if (colorOf(sibling) == Color.RED) {
                    sibling!!.color = Color.BLACK
                    parentNode.color = Color.RED
                    rotateLeft(parentNode)
                    sibling = parentNode.right
                }

                if (colorOf(sibling?.left) == Color.BLACK && colorOf(sibling?.right) == Color.BLACK) {
                    sibling?.color = Color.RED
                    current = parentNode
                    currentParent = parentNode.parent
                } else {
                    if (colorOf(sibling?.right) == Color.BLACK) {
                        sibling?.left?.color = Color.BLACK
                        sibling?.color = Color.RED
                        if (sibling != null) {
                            rotateRight(sibling)
                        }
                        sibling = parentNode.right
                    }

                    sibling?.color = parentNode.color
                    parentNode.color = Color.BLACK
                    sibling?.right?.color = Color.BLACK
                    rotateLeft(parentNode)
                    current = root
                    currentParent = null
                }
            } else {
                var sibling = parentNode.left

                if (colorOf(sibling) == Color.RED) {
                    sibling!!.color = Color.BLACK
                    parentNode.color = Color.RED
                    rotateRight(parentNode)
                    sibling = parentNode.left
                }

                if (colorOf(sibling?.left) == Color.BLACK && colorOf(sibling?.right) == Color.BLACK) {
                    sibling?.color = Color.RED
                    current = parentNode
                    currentParent = parentNode.parent
                } else {
                    if (colorOf(sibling?.left) == Color.BLACK) {
                        sibling?.right?.color = Color.BLACK
                        sibling?.color = Color.RED
                        if (sibling != null) {
                            rotateLeft(sibling)
                        }
                        sibling = parentNode.left
                    }

                    sibling?.color = parentNode.color
                    parentNode.color = Color.BLACK
                    sibling?.left?.color = Color.BLACK
                    rotateRight(parentNode)
                    current = root
                    currentParent = null
                }
            }
        }

        current?.color = Color.BLACK
        root?.color = Color.BLACK
    }

    private fun findNode(searchKey: K): RBNode<K, V>? {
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

    private fun minimum(node: RBNode<K, V>): RBNode<K, V> {
        var current = node
        while (current.left != null) {
            current = current.left!!
        }
        return current
    }

    private fun transplant(target: RBNode<K, V>, replacement: RBNode<K, V>?) {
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
}
