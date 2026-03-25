package org.example

class RBNode<T, U>(
    key: T,
    value: U,
    parent: Node<T, U>? = null,
    left: Node<T, U>? = null,
    right: Node<T, U>? = null,
    var color: Color = Color.RED,
) : Node<T, U>(key, value, parent, left, right)
    where T : Comparable<T>
