package trees

open class BinarySearchTree<K, V, TNode>(
    override var root: TNode? = null,
    private val nodeFactory: (K, V) -> TNode
): Tree<K, V, TNode> where K: Comparable<K>, TNode : Node<K, V, TNode> {

    override fun insert(key: K, value: V) {
        if (root == null){
            root = nodeFactory(key, value)
            return
        }
        var current = root
        val NewNode = nodeFactory(key, value)
        var parent: TNode? = null
        while(current != null){
            if(key < current.key){
                parent = current
                current = current.left
            }else if(key > current.key){
                parent = current
                current = current.right
            }else{
                current.value = value
                return
            }
        }
        if(key < parent!!.key){
            parent.left = NewNode
        }else{
            parent.right = NewNode
        }
        NewNode.parent = parent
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
