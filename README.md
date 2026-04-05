# Binary search trees

Kotlin library with educational implementations of search trees.

## Current Status

- `BinarySearchTree` is implemented and supports:
  - `insert`
  - `delete`
  - `get`
  - `contains`
  - in-order iteration
  - breadth-first traversal
  - `bfsIterator`
- `RBTree` is implemented on top of the shared tree abstractions and includes insertion, deletion rebalancing, and dedicated tests.
- `AVLTree` is only partially implemented:
  - `AVLNode` exists
  - rotation and rebalance helpers exist
  - `insert` and `delete` are still `TODO`

## Project Structure

- `lib/src/main/kotlin/trees`
  - core tree implementations and node types
- `lib/src/test/kotlin/trees`
  - automated tests for the library

Main classes:

- `Tree` — common tree interface
- `Node` — base node abstraction
- `BinarySearchTree` — generic BST implementation
- `RBTree` / `RBNode` — red-black tree implementation
- `AVLTree` / `AVLNode` — partial AVL implementation

## Build And Test

Run the full test suite:

```bash
./gradlew test
```

## Notes

- The project currently compiles successfully.
- `RBTree` has dedicated tests in `RBTreeTest`.
- `AVLTree` should be treated as work in progress.