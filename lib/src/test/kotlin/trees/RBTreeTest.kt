package trees

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RBTreeTest {
    @Test
    fun `insert maintains red-black properties and updates existing value`() {
        val tree = RBTree<Int, String>()
        val keys = listOf(10, 20, 30, 15, 25, 5, 1, 50, 60, 55, 40)

        for (key in keys) {
            tree.insert(key, "v$key")
            assertRedBlackProperties(tree)
        }

        tree.insert(25, "updated")

        assertEquals("updated", tree[25])
        assertEquals(keys.toSet().size, tree.iterator().asSequence().map { it.first }.toSet().size)
        assertRedBlackProperties(tree)
    }

    @Test
    fun `delete leaf maintains properties`() {
        val tree = createTree(10, 5, 20, 3, 7, 15, 25)

        tree.delete(3)

        assertFalse(tree.contains(3))
        assertRedBlackProperties(tree, setOf(5, 7, 10, 15, 20, 25))
    }

    @Test
    fun `delete node with one child maintains properties`() {
        val tree = createTree(10, 5, 15, 12)

        tree.delete(15)

        assertFalse(tree.contains(15))
        assertEquals("v12", tree[12])
        assertRedBlackProperties(tree, setOf(5, 10, 12))
    }

    @Test
    fun `delete node with two children maintains properties`() {
        val tree = createTree(20, 10, 30, 5, 15, 25, 35, 13, 17)

        tree.delete(10)

        assertFalse(tree.contains(10))
        assertRedBlackProperties(tree, setOf(5, 13, 15, 17, 20, 25, 30, 35))
    }

    @Test
    fun `delete root maintains properties`() {
        val tree = createTree(10, 5, 15, 3, 7, 12, 18)

        tree.delete(10)

        assertFalse(tree.contains(10))
        assertNotNull(tree.root)
        assertEquals(Color.BLACK, tree.root?.color)
        assertRedBlackProperties(tree, setOf(3, 5, 7, 12, 15, 18))
    }

    @Test
    fun `delete single node leaves tree empty`() {
        val tree = createTree(10)

        tree.delete(10)

        assertNull(tree.root)
        assertRedBlackProperties(tree, emptySet())
    }

    @Test
    fun `delete root from two node tree with left child maintains properties`() {
        val tree = createTree(10, 5)

        tree.delete(10)

        assertEquals("v5", tree[5])
        assertEquals(Color.BLACK, tree.root?.color)
        assertRedBlackProperties(tree, setOf(5))
    }

    @Test
    fun `delete root from two node tree with right child maintains properties`() {
        val tree = createTree(10, 15)

        tree.delete(10)

        assertEquals("v15", tree[15])
        assertEquals(Color.BLACK, tree.root?.color)
        assertRedBlackProperties(tree, setOf(15))
    }

    @Test
    fun `delete remaining node after shrinking small tree leaves tree empty`() {
        val tree = createTree(10, 5)

        tree.delete(10)
        assertRedBlackProperties(tree, setOf(5))

        tree.delete(5)

        assertNull(tree.root)
        assertRedBlackProperties(tree, emptySet())
    }

    @Test
    fun `repeated deletes maintain properties for both directions`() {
        val tree = createTree(7, 3, 18, 10, 22, 8, 11, 26, 2, 6, 13)
        val deletions = listOf(18, 11, 3, 10, 22, 26, 13, 8, 7, 6, 2)
        val expectedKeys = mutableSetOf(7, 3, 18, 10, 22, 8, 11, 26, 2, 6, 13)

        for (key in deletions) {
            tree.delete(key)
            expectedKeys.remove(key)
            assertFalse(tree.contains(key))
            assertRedBlackProperties(tree, expectedKeys)
        }

        assertNull(tree.root)
    }

    @Test
    fun `delete throws for empty tree and missing key`() {
        val emptyTree = RBTree<Int, String>()
        assertThrows(NoSuchElementException::class.java) {
            emptyTree.delete(1)
        }

        val tree = createTree(10, 5, 15)
        assertThrows(NoSuchElementException::class.java) {
            tree.delete(99)
        }
    }

    private fun createTree(vararg keys: Int): RBTree<Int, String> {
        val tree = RBTree<Int, String>()
        for (key in keys) {
            tree.insert(key, "v$key")
        }
        return tree
    }

    private fun assertRedBlackProperties(
        tree: RBTree<Int, String>,
        expectedKeys: Set<Int>? = null,
    ) {
        tree.root?.let { root ->
            assertEquals(Color.BLACK, root.color, "Root must be black")
        }

        val iteratedKeys = tree.iterator().asSequence().map { it.first }.toList()
        assertEquals(iteratedKeys.sorted(), iteratedKeys, "In-order traversal must stay sorted")
        expectedKeys?.let { assertEquals(it, iteratedKeys.toSet()) }

        fun validateNode(
            node: RBNode<Int, String>?,
            minKey: Int?,
            maxKey: Int?,
        ): Int {
            if (node == null) {
                return 1
            }

            minKey?.let { assertTrue(node.key > it, "Node key must be greater than lower bound") }
            maxKey?.let { assertTrue(node.key < it, "Node key must be less than upper bound") }

            node.left?.let { assertEquals(node, it.parent, "Left child parent link must be preserved") }
            node.right?.let { assertEquals(node, it.parent, "Right child parent link must be preserved") }

            if (node.color == Color.RED) {
                assertEquals(Color.BLACK, node.left?.color ?: Color.BLACK, "Red node cannot have red left child")
                assertEquals(Color.BLACK, node.right?.color ?: Color.BLACK, "Red node cannot have red right child")
            }

            val leftBlackHeight = validateNode(node.left, minKey, node.key)
            val rightBlackHeight = validateNode(node.right, node.key, maxKey)
            assertEquals(leftBlackHeight, rightBlackHeight, "Black height must match on both subtrees")

            return leftBlackHeight + if (node.color == Color.BLACK) 1 else 0
        }

        validateNode(tree.root, null, null)
    }
}
