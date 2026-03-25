package org.example

open class Node<T, U>(
    val key: T,
    var value: U,
    var parent: Node<T, U>? = null,
    var left: Node<T, U>? = null,
    var right: Node<T, U>? = null,
) where T : Comparable<T>
