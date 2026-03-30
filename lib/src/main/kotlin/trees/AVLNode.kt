package trees

class AVLNode<K, V>(
    key: K,
    value: V,
    parent: AVLNode<K, V>? = null,
    left: AVLNode<K, V>? = null,
    right: AVLNode<K, V>? = null,
    var height: Int = 1,
) : Node<K, V, AVLNode<K, V>>(key, value, parent, left, right)
    where K : Comparable<K>
