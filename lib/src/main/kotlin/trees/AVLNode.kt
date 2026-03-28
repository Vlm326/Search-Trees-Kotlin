package trees

class AVLNode<T, U>(
    key: T,
    value: U,
    parent: AVLNode<T, U>? = null,
    left: AVLNode<T, U>? = null,
    right: AVLNode<T, U>? = null,
    var height: Int = 1,
) : Node<T, U, AVLNode<T, U>>(key, value, parent, left, right)
    where T : Comparable<T>
