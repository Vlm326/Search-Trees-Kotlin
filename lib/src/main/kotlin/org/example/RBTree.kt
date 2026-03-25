package org.example

class RBTree<T, U> : BinarySearchTree<T, U, RBNode<T, U>>()
    where T : Comparable<T> {
    override fun insert(key: T, value: U) {
        TODO("Not yet implemented")
    }

    override fun delete(key: T) {
        TODO("Not yet implemented")
    }

    protected fun fixInsert(node: RBNode<T, U>) {
        TODO("Not yet implemented")
    }

    protected fun fixDelete(node: RBNode<T, U>) {
        TODO("Not yet implemented")
    }
}
