package trees

class AVLNode<K : Comparable<K>, V>(
    key: K,
    value: V,
    parent: Node<K, V>? = null,
    left: Node<K, V>? = null,
    right: Node<K, V>? = null,
    var height: Int = 1,
) : Node<K, V>(key, value, parent, left, right)
