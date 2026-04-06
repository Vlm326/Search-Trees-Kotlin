# Search Trees Library

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/) [![Gradle](https://img.shields.io/badge/Gradle-9.x-02303A?logo=gradle&logoColor=white)](https://gradle.org/) [![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white)](https://junit.org/junit5/) [![SourceCraft CI](https://img.shields.io/badge/SourceCraft-CI-blue)](./.sourcecraft/ci.yaml) [![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](./LICENSE) [![Trees](https://img.shields.io/badge/Trees-BST%20%7C%20RB%20%7C%20AVL-E67E22)](#)

Учебная библиотека на Kotlin с реализациями бинарного дерева поиска, красно-черного дерева и AVL-дерева.
Проект оформлен как Gradle multi-project, рассчитан на демонстрацию
базовых и сбалансированных поисковых структур данных в едином API.

### Что есть в проекте

В библиотеке реализованы три основные структуры:

- `BinarySearchTree` — базовое бинарное дерево поиска
- `RBTree` — красно-черное дерево
- `AVLTree` — AVL-дерево

Общий интерфейс дерева задается в `Tree` и включает:

- `insert(key, value)`
- `delete(key)`
- `contains(key)`
- `get(key)`
- `iterator()`
- `bfs()`
- `bfsIterator()`

Это позволяет использовать все деревья в одном стиле и сравнивать их поведение на одинаковых операциях.

### Текущее состояние

На текущий момент проект находится в рабочем состоянии:

- `BinarySearchTree` реализовано и поддерживает вставку, удаление, поиск и обходы
- `RBTree` реализовано с балансировкой после вставки и удаления
- `AVLTree` полностью завершено: реализованы повороты, балансировка, вставка, удаление узла и вспомогательные функции
- проект успешно собирается и проходит тесты
- для репозитория настроен SourceCraft CI с автоматическим запуском `./gradlew test`

### Что реализовано по деревьям

#### BinarySearchTree

`BinarySearchTree` является базовой структурой библиотеки.
В нем есть:

- вставка новых элементов
- обновление значения по существующему ключу
- удаление узла по ключу
- поиск значения по ключу
- проверка наличия ключа
- симметричный обход через стандартный итератор
- обход в ширину через `bfs()` и `bfsIterator()`

Эта реализация используется как базовая точка для сравнения со сбалансированными деревьями.

#### RBTree

`RBTree` реализует классическое красно-черное дерево и сохраняет основные инварианты структуры:

- корень черный
- у красного узла нет красных детей
- для всех путей сохраняется одинаковая black-height

В дереве поддержаны:

- вставка с ребалансировкой
- удаление с ребалансировкой
- повороты и вспомогательные операции внутри реализации
- корректная работа с заменой значения по существующему ключу
- обработка крайних случаев удаления

Для `RBTree` есть отдельный набор тестов, включая проверки инвариантов после серий вставок и удалений.

#### AVLTree

`AVLTree` в текущем `main` полностью завершено по основным операциям.
В реализации присутствуют:

- левый и правый повороты
- двойные повороты через комбинации базовых
- пересчет высоты узлов
- ребалансировка после вставки
- ребалансировка после удаления
- вставка узлов
- удаление узлов
- поиск нужного узла
- поиск минимального элемента в поддереве
- служебные операции пересадки узлов

Для AVL-дерева добавлены отдельные тесты на:

- вставку в пустое дерево
- обновление значения по существующему ключу
- удаление из пустого дерева
- удаление отсутствующего ключа
- серию удалений
- удаление всех узлов
- все основные типы поворотов
- работу с `Int.MIN_VALUE` и `Int.MAX_VALUE`
- корректность обхода в ширину

### Тесты и CI

Проект сопровождается автоматическими тестами.
Сейчас в репозитории есть:

- `RBTreeTest` — подробные тесты для красно-черного дерева
- `AVLTreeTest` — подробные тесты для AVL-дерева

Тесты проверяют:

- корректность вставки и удаления
- сохранение инвариантов сбалансированных деревьев
- корректность родительских ссылок
- корректность обходов
- поведение на крайних случаях

### Структура репозитория

Основные файлы проекта:

- `lib/src/main/kotlin/trees/Tree.kt` — общий интерфейс деревьев
- `lib/src/main/kotlin/trees/Node.kt` — базовая модель узла
- `lib/src/main/kotlin/trees/BinarySearchTree.kt` — реализация BST
- `lib/src/main/kotlin/trees/RBNode.kt` и `RBTree.kt` — красно-черное дерево
- `lib/src/main/kotlin/trees/AVLNode.kt` и `AVLTree.kt` — AVL-дерево
- `lib/src/test/kotlin/trees` — набор тестов
- `.sourcecraft/ci.yaml` — CI-конфигурация

### Сборка и запуск тестов

Запуск тестов:

```bash
./gradlew test
```

Если нужен полный цикл проверки перед пушем, достаточно убедиться, что:

1. проект собирается без ошибок
2. тесты проходят локально
3. рабочая ветка синхронизирована с актуальным `main`

### Краткий итог

Сейчас библиотека уже содержит:

- базовое бинарное дерево поиска
- красно-черное дерево с балансировкой
- полностью реализованное AVL-дерево
- автоматические тесты
- CI-конфигурацию для проверки изменений

Проект подходит как учебная библиотека по поисковым деревьям и как аккуратная база для дальнейших доработок.

---

## English Version

### What the project contains

The library includes three main tree structures:

- `BinarySearchTree` — a basic binary search tree
- `RBTree` — a red-black tree
- `AVLTree` — an AVL tree

The shared `Tree` interface provides the following operations:

- `insert(key, value)`
- `delete(key)`
- `contains(key)`
- `get(key)`
- `iterator()`
- `bfs()`
- `bfsIterator()`

This makes it possible to use all tree implementations in a uniform way and compare their behavior on the same set of
operations.

### Current status

At the moment, the project is in a working state:

- `BinarySearchTree` is implemented and supports insertion, deletion, lookup, and traversal
- `RBTree` is implemented with rebalancing after both insertion and deletion
- `AVLTree` is fully completed: rotations, balancing, insertion, node deletion, and helper operations are implemented
- the project builds successfully and passes its test suite
- SourceCraft CI is configured to run `./gradlew test` automatically

### Implemented tree functionality

#### BinarySearchTree

`BinarySearchTree` is the base structure of the library.
It supports:

- inserting new elements
- updating the value for an existing key
- deleting a node by key
- retrieving a value by key
- checking whether a key exists
- in-order traversal through the standard iterator
- breadth-first traversal through `bfs()` and `bfsIterator()`

This implementation is used as the baseline for comparing balanced trees.

#### RBTree

`RBTree` implements the classic red-black tree and preserves its core invariants:

- the root is black
- a red node cannot have red children
- all root-to-leaf paths have the same black height

The implementation includes:

- insertion with rebalancing
- deletion with rebalancing
- rotations and internal helper operations
- correct value replacement for an existing key
- handling of edge-case deletions

`RBTree` has dedicated tests that validate invariants after insertion and deletion sequences.

#### AVLTree

`AVLTree` is fully completed in the current `main` branch.
The implementation includes:

- left and right rotations
- double rotations built from the base ones
- node height recalculation
- rebalancing after insertion
- rebalancing after deletion
- node insertion
- node deletion
- target node lookup
- minimum lookup inside a subtree
- transplant-style helper operations

AVL tests cover:

- insertion into an empty tree
- value update for an existing key
- deletion from an empty tree
- deletion of a missing key
- repeated deletions
- deletion of all nodes
- all main rotation scenarios
- behavior with `Int.MIN_VALUE` and `Int.MAX_VALUE`
- correctness of breadth-first traversal

### Tests and CI

The project is backed by automated tests.
The repository currently includes:

- `RBTreeTest` — detailed tests for the red-black tree
- `AVLTreeTest` — detailed tests for the AVL tree

The tests validate:

- correct insertion and deletion
- preservation of balanced-tree invariants
- correct parent links
- correct traversal behavior
- edge-case scenarios

SourceCraft CI is configured in `.sourcecraft/ci.yaml`.
The pipeline runs automatically for `main`, pull requests targeting `main`, and working branches matching `*-tree`.

### Repository structure

Main project files:

- `lib/src/main/kotlin/trees/Tree.kt` — shared tree interface
- `lib/src/main/kotlin/trees/Node.kt` — base node model
- `lib/src/main/kotlin/trees/BinarySearchTree.kt` — BST implementation
- `lib/src/main/kotlin/trees/RBNode.kt` and `RBTree.kt` — red-black tree
- `lib/src/main/kotlin/trees/AVLNode.kt` and `AVLTree.kt` — AVL tree
- `lib/src/test/kotlin/trees` — test suite
- `.sourcecraft/ci.yaml` — CI configuration
- `LICENSE` — MIT license

### Build and run tests

Run the full test suite with:

```bash
./gradlew test
```

Before pushing changes, the usual flow is:

1. make sure the project builds without errors
2. run the tests locally
3. sync your working branch with the latest `main`

### Summary

In its current state, the repository already provides:

- a basic binary search tree
- a red-black tree with balancing
- a fully implemented AVL tree
- automated tests
- CI configuration for routine validation
- the MIT license

The project works well both as an educational tree library and as a compact base for further improvements.
