package trees

class BSTreeNode<K : Comparable<K>, V>(
    key: K,
    value: V,
    parent: BSTreeNode<K, V>? = null,
    left: BSTreeNode<K, V>? = null,
    right: BSTreeNode<K, V>? = null,
) : Node<K, V, BSTreeNode<K, V>>(key, value, parent, left, right)
