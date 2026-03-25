package org.example

class AVLTree<T, U> : BinarySearchTree<T, U, AVLNode<T, U>>()
    where T : Comparable<T> {
    override fun insert(key: T, value: U) {
        TODO("Not yet implemented")
    }

    override fun delete(key: T) {
        TODO("Not yet implemented")
    }

    protected fun rebalance(node: AVLNode<T, U>) {
        TODO("Not yet implemented")
    }

    protected fun rotations(node: AVLNode<T, U>, isLeft: Boolean): AVLNode<T, U> {
        TODO("Not yet implemented")
    }
}
