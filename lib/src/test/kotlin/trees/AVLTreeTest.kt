package trees

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class AVLTreeTest {
    @Test
    fun `insert node in empty avl tree it must be root`() {
        val emptyTree = AVLTree<Int, String>()
        emptyTree.insert(0, "v0")
        assertAVLTreeProperties(emptyTree, setOf(0))
        assertEquals(0, emptyTree.root?.key)
        assertEquals("v0", emptyTree.root?.value)
    }

    @Test
    fun `delete node from empty avl tree`() {
        val emptyTree = AVLTree<Int, String>()
        assertNull(emptyTree.root)
        assertThrows(NoSuchElementException::class.java) {
            emptyTree.delete(5162)
        }
    }

    @Test
    fun `insert node with an existing key maintains properties and update value`() {
        val tree = createTree(515, 635, 235, 134, 63, 1, 51, 66883)
        val expectedKeys = setOf(515, 635, 235, 134, 63, 1, 51, 66883)
        assertAVLTreeProperties(tree, expectedKeys)
        tree.insert(1, "update")
        assertAVLTreeProperties(tree, expectedKeys)
        assertEquals("update", tree[1], "Node with key 1 must be updated")
    }

    @Test
    fun `delete node with an unexisting key`() {
        val tree = createTree(1, 5, 4, 67, 2)
        val expectedKeys = setOf(1, 5, 4, 67, 2)
        assertAVLTreeProperties(tree, expectedKeys)
        assertThrows(NoSuchElementException::class.java) {
            tree.delete(78)
        }
        assertAVLTreeProperties(tree, expectedKeys)
    }

    @Test
    fun `multiple delete maintains properties`() {
        val tree = createTree(57891, 242541, 6653, 245, 73, 1, 7, 3, 8)
        val expectedKeys = mutableSetOf(57891, 242541, 6653, 245, 73, 1, 7, 3, 8)
        val deletions = setOf(242541, 6653, 245, 8)
        assertAVLTreeProperties(tree, expectedKeys)

        for (key in deletions) {
            tree.delete(key)
            assertFalse(tree.contains(key))
            expectedKeys.remove(key)
            assertAVLTreeProperties(tree, expectedKeys)
        }
    }

    @Test
    fun `delete all nodes`() {
        val tree = createTree(5, 7, 788, 245, 62, 1341, 2, 235, 22889)
        val expectedKeys = mutableSetOf(1341, 5, 62, 235, 7, 2, 788, 245, 22889)
        val deletions = listOf(1341, 5, 62, 788, 245, 22889, 235, 7, 2)

        for (key in deletions) {
            assertAVLTreeProperties(tree, expectedKeys)
            tree.delete(key)
            assertFalse(tree.contains(key))
            expectedKeys.remove(key)
        }

        assertNull(tree.root)
    }

    @Test
    fun `double delete node`() {
        val tree = createTree(41, 5, 6, 3434, 6136, 1446, 17, 8)
        val expectedKeys = mutableSetOf(41, 5, 1446, 17, 3434, 8, 6, 6136)

        assertAVLTreeProperties(tree, expectedKeys)
        tree.delete(6136)
        expectedKeys.remove(6136)
        assertFalse(tree.contains(6136))
        assertAVLTreeProperties(tree, expectedKeys)

        assertThrows(NoSuchElementException::class.java) {
            tree.delete(6136)
        }
    }

    @Test
    fun `insert causes right rotation`() {
        val tree = createTree(1, 2, 3)
        assertAVLTreeProperties(tree, setOf(1, 2, 3))
        assertEquals(2, tree.root?.key, "Right rotation work with errors")
    }

    @Test
    fun `insert causes left rotation`() {
        val tree = createTree(3, 2, 1)
        assertAVLTreeProperties(tree, setOf(1, 2, 3))
        assertEquals(2, tree.root?.key, "Left rotation work with errors")
    }

    @Test
    fun `insert causes left-right rotation`() {
        val tree = createTree(3, 1, 2)
        assertAVLTreeProperties(tree, setOf(1, 2, 3))
        assertEquals(2, tree.root?.key, "Big right rotation work with errors")
    }

    @Test
    fun `insert causes right-left rotation`() {
        val tree = createTree(1, 3, 2)
        assertAVLTreeProperties(tree, setOf(1, 2, 3))
        assertEquals(2, tree.root?.key, "Big left rotation work with errors")
    }

    @Test
    fun `bfs iterator returns correct order`() {
        val tree = createTree(5, 3, 7, 2, 4)
        val bfsOrder =
            tree
                .bfsIterator()
                .asSequence()
                .map { it.first }
                .toList()

        assertEquals(setOf(5, 3, 7, 2, 4), bfsOrder.toSet(), "bfsIterator contain not all keys")
    }

    @Test
    fun `works with Int min and max`() {
        val tree = AVLTree<Int, String>()
        tree.insert(Int.MIN_VALUE, "min")
        tree.insert(Int.MAX_VALUE, "max")
        tree.insert(0, "zero")
        assertAVLTreeProperties(tree, setOf(Int.MIN_VALUE, Int.MAX_VALUE, 0))
    }

    private fun createTree(vararg keys: Int): AVLTree<Int, String> {
        val tree = AVLTree<Int, String>()
        for (key in keys) {
            tree.insert(key, "v$key")
        }
        return tree
    }

    private fun assertAVLTreeProperties(
        tree: AVLTree<Int, String>,
        expectedKeys: Set<Int>?,
    ) {
        assertNotNull(tree.root)
        val iteratedKeys =
            tree
                .iterator()
                .asSequence()
                .map { it.first }
                .toList()
        assertEquals(iteratedKeys.sorted(), iteratedKeys, "In-order traversal must stay sorted")
        expectedKeys?.let { assertEquals(it, iteratedKeys.toSet()) }

        assertEquals(null, tree.root?.parent, "The parent of the root must be null")

        var counterKeys = 0

        fun validateNode(node: AVLNode<Int, String>?) {
            if (node == null) {
                return
            }

            counterKeys += 1
            node.left?.let { assertEquals(node, it.parent, "Left child parent link must be preserved") }
            node.right?.let { assertEquals(node, it.parent, "Right child parent link must be preserved") }

            assertEquals(
                1 + maxOf(node.left?.height ?: 0, node.right?.height ?: 0),
                node.height,
                "The height of a node should depend on the heights of the left and right nodes",
            )

            val balance = (node.left?.height ?: 0) - (node.right?.height ?: 0)
            if (balance > 1 || balance < -1) {
                assertEquals(0, balance, "The tree is not balanced")
            }

            node.left?.let { assertTrue(node.key > it.key, "Node's key must be greater than left child's key") }
            node.right?.let { assertTrue(node.key < it.key, "Node's key must be less than right child's key") }

            if (node.left == null && node.right == null) {
                assertEquals(1, node.height, "The height of the leaf must be 1")
                return
            }

            validateNode(node.left)
            validateNode(node.right)

            return
        }

        validateNode(tree.root)
        assertEquals(iteratedKeys.size, counterKeys, "Not all keys have links in the tree")
    }
}
