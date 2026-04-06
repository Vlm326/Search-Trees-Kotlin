package trees

import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class BSTreeTest {
    @Test
    fun `insert - should set inserted node as root when tree is empty`() {
        val tree = createBinarySearchTree()
        tree.insert(18, "OK")
        assertBinarySearchTreeProperties(tree, setOf(18))
        assertEquals(18, tree.root?.key, "Tree root key should be 18")
        assertEquals("OK", tree.root?.value, "Tree root value should be 'OK'")
    }

    @Test
    fun `contains - should return true when tree contains the given key`() {
        val tree = createBinarySearchTree(10, 32, 543)
        assertBinarySearchTreeProperties(tree, setOf(10, 32, 543))
        assertEquals(true, tree.contains(32), "contains(32) should return true")
        assertEquals(true, tree.contains(543), "contains(543) should return true")
        assertEquals(true, tree.contains(10), "contains(10) should return true")
    }

    @Test
    fun `contains - should return false when tree does not contain the given key`() {
        val tree = createBinarySearchTree(1)
        assertBinarySearchTreeProperties(tree, setOf(1))
        assertEquals(false, tree.contains(78), "contains(78) should return false")
        assertEquals(false, tree.contains(67), "contains(67) should return false")
        assertEquals(false, tree.contains(100), "contains(100) should return false")
    }

    @Test
    fun `contains - should return false when tree is empty`() {
        val tree = createBinarySearchTree()
        assertBinarySearchTreeProperties(tree, setOf())
        assertEquals(false, tree.contains(78), "contains(78) should return false on empty tree")
        assertEquals(false, tree.contains(67), "contains(67) should return false on empty tree")
        assertEquals(false, tree.contains(100), "contains(100) should return false on empty tree")
    }

    @Test
    fun `insert - test insert node then contains confirms existence`() {
        val tree = createBinarySearchTree()
        tree.insert(42, "42")
        tree.insert(67, "67")
        assertBinarySearchTreeProperties(tree, setOf(42, 67))
        assertEquals(true, tree.contains(42), "contains(42) should return true after insert")
        assertEquals(true, tree.contains(67), "contains(67) should return true after insert")
    }

    @Test
    fun `delete - should remove node so that contains returns false for its key`() {
        val tree = createBinarySearchTree(34, 56)
        tree.delete(34)
        assertBinarySearchTreeProperties(tree, setOf(56))
        assertEquals(false, tree.contains(34), "contains(34) should return false after delete")
    }

    @Test
    fun `delete - should throw NoSuchElementException with key message when deleting non-existent key`() {
        val tree = createBinarySearchTree(0)
        assertBinarySearchTreeProperties(tree, setOf(0))
        val exception =
            assertThrows<NoSuchElementException> {
                tree.delete(3)
            }
        assertEquals("Key 3 is not found", exception.message, "Exception message should contain the missing key")
        assertBinarySearchTreeProperties(tree, setOf(0))
    }

    @Test
    fun `delete - should throw NoSuchElementException on second delete of the same key`() {
        val tree = createBinarySearchTree(67, 78)
        tree.delete(67)
        assertBinarySearchTreeProperties(tree, setOf(78))
        val exception =
            assertThrows<NoSuchElementException> {
                tree.delete(67)
            }
        assertEquals("Key 67 is not found", exception.message, "Second delete should throw with key not found message")
        assertBinarySearchTreeProperties(tree, setOf(78))
    }

    @Test
    fun `delete - should throw on delete from empty tree`() {
        val tree = createBinarySearchTree()
        assertBinarySearchTreeProperties(tree, setOf())
        val exception =
            assertThrows<NoSuchElementException> {
                tree.delete(20011953)
            }
        assertEquals(
            "Tree is empty",
            exception.message,
            "Delete on empty tree should throw with 'Tree is empty' message",
        )
    }

    @Test
    fun `get - should return stored value when key exists`() {
        val tree = createBinarySearchTree(67, 78, 98)
        assertEquals("67", tree[67], "get(67) should return stored value '67'")
        assertBinarySearchTreeProperties(tree, setOf(67, 78, 98))
    }

    @Test
    fun `get - should return null when key is not present in non empty tree`() {
        val tree = createBinarySearchTree(67, 56)
        assertEquals(null, tree[78], "get(78) should return null for non-existing key")
        assertBinarySearchTreeProperties(tree, setOf(67, 56))
    }

    @Test
    fun `get - should return null when tree is empty`() {
        val tree = createBinarySearchTree()
        assertEquals(null, tree[78], "get(78) should return null on empty tree")
        assertBinarySearchTreeProperties(tree, setOf())
    }

    @Test
    fun `get - should return same value on two consecutive gets for the same key`() {
        val tree = createBinarySearchTree(4061892, 27051703)
        assertEquals("4061892", tree[4061892], "First get(4061892) should return '4061892'")
        assertBinarySearchTreeProperties(tree, setOf(4061892, 27051703))
        assertEquals("4061892", tree[4061892], "Second get(4061892) should return same value '4061892'")
        assertBinarySearchTreeProperties(tree, setOf(4061892, 27051703))
    }

    @Test
    fun `should traverse all nodes in breadth-first order when using bfsIterator`() {
        val tree = createBinarySearchTree(10, 6, 15, 3, 8)
        val bfsOrder =
            tree
                .bfsIterator()
                .asSequence()
                .map { it.first }
                .toList()

        assertEquals(setOf(10, 6, 15, 3, 8), bfsOrder.toSet(), "BFS iterator did not return all expected keys")
    }

    @Test
    fun `should return nodes in breadth-first order when using bfs`() {
        val tree = createBinarySearchTree(10, 6, 15, 3, 8, 13, 20)
        val bfsOrder =
            tree
                .bfs()
                .map { it.key }

        assertEquals(listOf(10, 6, 15, 3, 8, 13, 20), bfsOrder, "BFS did not return keys in expected order")
    }

    private fun createBinarySearchTree(vararg keys: Int): BinarySearchTree<Int, String, BSTreeNode<Int, String>> {
        val tree =
            BinarySearchTree<Int, String, BSTreeNode<Int, String>>(
                root = null,
                nodeFactory = { key, value -> BSTreeNode(key, value) },
            )

        for (key in keys) {
            tree.insert(key, "$key")
        }

        return tree
    }

    private fun assertBinarySearchTreeProperties(
        tree: BinarySearchTree<Int, String, BSTreeNode<Int, String>>,
        expectedKeys: Set<Int>? = null,
    ) {
        val iteratedKeys = tree.iterator().asSequence().map { it.first }.toList()
        assertEquals(iteratedKeys.sorted(), iteratedKeys, "In-order traversal must stay sorted")
        expectedKeys?.let { assertEquals(it, iteratedKeys.toSet()) }

        tree.root?.let { root ->
            assertEquals(null, root.parent, "The parent of the root must be null")
        }

        var traversedNodes = 0

        fun validateNode(
            node: BSTreeNode<Int, String>?,
            minKey: Int?,
            maxKey: Int?,
        ) {
            if (node == null) {
                return
            }

            traversedNodes += 1

            minKey?.let { assertTrue(node.key > it, "Node key must be greater than lower bound") }
            maxKey?.let { assertTrue(node.key < it, "Node key must be less than upper bound") }

            node.left?.let {
                assertEquals(node, it.parent, "Left child parent link must be preserved")
                assertTrue(node.key > it.key, "Node key must be greater than left child key")
            }
            node.right?.let {
                assertEquals(node, it.parent, "Right child parent link must be preserved")
                assertTrue(node.key < it.key, "Node key must be less than right child key")
            }

            validateNode(node.left, minKey, node.key)
            validateNode(node.right, node.key, maxKey)
        }

        validateNode(tree.root, null, null)
        assertEquals(iteratedKeys.size, traversedNodes, "Not all keys have links in the tree")
    }
}
