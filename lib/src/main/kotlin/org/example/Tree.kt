package org.example

interface Tree<T, U, TNode> : Iterator<Pair<T, U>>
    where T : Comparable<T>, TNode : Node<T, U> {
    val root: TNode?

    fun insert(key: T, value: U)

    fun delete(key: T)

    fun get(key: T): U?

    fun contains(key: T): Boolean

    fun bfs(): List<TNode>

    fun bfsIterator(): Iterator<Pair<T, U>>

    fun dfsIterator(): Iterator<Pair<T, U>>
}
