package org.example

abstract class BinarySearchTree<T, U, TNode> : Tree<T, U, TNode>
    where T : Comparable<T>, TNode : Node<T, U> {
    override var root: TNode? = null

    override fun insert(key: T, value: U) {
        TODO("Not yet implemented")
    }

    override fun delete(key: T) {
        TODO("Not yet implemented")
    }

    override fun get(key: T): U? {
        TODO("Not yet implemented")
    }

    override fun contains(key: T): Boolean {
        TODO("Not yet implemented")
    }

    override fun bfs(): List<TNode> {
        TODO("Not yet implemented")
    }

    override fun bfsIterator(): Iterator<Pair<T, U>> {
        TODO("Not yet implemented")
    }

    override fun dfsIterator(): Iterator<Pair<T, U>> {
        TODO("Not yet implemented")
    }

    override fun hasNext(): Boolean {
        TODO("Not yet implemented")
    }

    override fun next(): Pair<T, U> {
        TODO("Not yet implemented")
    }
}
