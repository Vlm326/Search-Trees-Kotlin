package org.example

class AVLNode<T, U>(
    key: T,
    value: U,
    parent: Node<T, U>? = null,
    left: Node<T, U>? = null,
    right: Node<T, U>? = null,
    var height: Int = 1,
) : Node<T, U>(key, value, parent, left, right)
    where T : Comparable<T>
