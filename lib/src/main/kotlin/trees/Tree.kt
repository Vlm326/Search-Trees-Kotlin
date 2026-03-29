package trees

interface Tree<K, V, TNode> : Iterator<Pair<K, V>>
    where K : Comparable<K>, TNode : Node<K, V, TNode> {
    var root: TNode?

    fun insert(key: K, value: V)

    fun delete(key: K)

    fun contains(key: K): Boolean

    operator fun get(key: K): V?

    fun bfs(): List<TNode>

    fun bfsIterator(): Iterator<Pair<K, V>>

    fun dfsIterator(): Iterator<Pair<K, V>>

    override fun hasNext(): Boolean

    override fun next(): Pair<K, V>
}
