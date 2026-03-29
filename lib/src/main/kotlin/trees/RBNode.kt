package trees

class RBNode<K : Comparable<K>, V>(
    key: K,
    value: V,
    var color: Color = Color.RED,
    parent: RBNode<K, V>? = null,
    left: RBNode<K, V>? = null,
    right: RBNode<K, V>? = null,
) : Node<K, V, RBNode<K, V>>(key, value, parent, left, right)
