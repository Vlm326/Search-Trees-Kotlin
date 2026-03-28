package trees

open class BinarySearchTree<K, V, TNode> : Tree<K, V, TNode>
    where K : Comparable<K>, TNode : Node<K, V, TNode> {
    override var root: TNode? = null

    override fun insert(key: K, value: V) {
        TODO("Not yet implemented")
    }

    override fun delete(key: K) {
        TODO("Not yet implemented")
    }

    override fun get(key: K): V? {
        TODO("Not yet implemented")
    }

    override fun contains(key: K): Boolean {
        TODO("Not yet implemented")
    }

    override fun bfs(): List<TNode> {
        TODO("Not yet implemented")
    }

    override fun bfsIterator(): Iterator<Pair<K, V>> {
        TODO("Not yet implemented")
    }

    override fun iterator(): Iterator<Pair<K, V>> {
        TODO("Not yet implemented")
    }
}
