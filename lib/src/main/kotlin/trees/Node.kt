package trees

open class Node<K : Comparable<K>, V, TNode : Node<K, V, TNode>>(
    var key: K,
    var value: V,
    var parent: TNode? = null,
    var left: TNode? = null,
    var right: TNode? = null,
)
