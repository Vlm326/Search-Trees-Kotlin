package trees

class RBNode<K : Comparable<K>, V>(
    key: K,
    value: V,
    var color: Color = Color.RED,
    parent: Node<K, V>? = null,
    left: Node<K, V>? = null,
    right: Node<K, V>? = null,
) : Node<K, V>(key, value, parent, left, right)
