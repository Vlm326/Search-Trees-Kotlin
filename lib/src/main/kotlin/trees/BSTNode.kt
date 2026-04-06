package trees

class BinarySearchNode<K: Comparable<K>, V> (
    key: K,
    value: V,
    parent: BinarySearchNode<K, V>? = null,
    left: BinarySearchNode<K, V>? = null,
    right: BinarySearchNode<K, V>? = null,
) : Node<K, V, BinarySearchNode<K, V>>(key, value, parent, left, right)

