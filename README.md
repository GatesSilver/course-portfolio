# Computer Science Coursework & Software Portfolio

---

## Repository Structure

```text
├── java/
│   ├── ImplementingLinkedList.java
│   ├── Graphs.java
│   ├── Recursion.java
│   ├── Merge.java
│   ├── Insertion.java
│   ├── Bubble.java
│   └── LSBS.java
├── cpp/
│   ├── Array.h
│   ├── array_driver.cpp
│   ├── linked_list.cpp
│   └── sentence_generator.cpp
├── python/
│   ├── fast_food.py
│   ├── prod_worker.py
│   ├── recursive_lines.py
│   ├── lo_shu_magic.py
│   └── star_and_circle.py
├── sql/
│   ├── ch05_dml_transactions.sql
│   ├── ch06_sequences_indexes.sql
│   ├── ch07_users_roles_rbac.sql
│   ├── ch08_filtering_sorting.sql
│   ├── ch09_joins_set_operators.sql
│   ├── ch10_single_row_functions.sql
│   ├── ch11_group_functions.sql
│   ├── ch12_subqueries_ctes.sql
│   └── ch13_views_top_n.sql
└── web/
    ├── auto-reviews/
    └── javajam-coffee-house/
```

---

## Java — Data Structures & Algorithms
* **`ImplementingLinkedList.java`**: Custom generic `MyLinkedList<E>` and dynamically resizing `MyArrayList<E>` implementations built from scratch, complete with a shared `MyList<E>` interface and custom `Iterator<E>` support for enhanced `for` loops.
* **`Graphs.java`**: Undirected graph implementation using adjacency lists and Depth-First Search (DFS) backtracking to find and print all valid paths to designated exit nodes.
* **`Recursion.java`**: N-ary organizational tree structure demonstrating both recursive and iterative (stack-based) tree traversal, subtree printing, node counting, and budget aggregation.
* **`Merge.java`**: Generic divide-and-conquer `mergeSort` algorithm and recursive minimum-element finder supporting any `Comparable` type.
* **`Insertion.java`**: In-place insertion sort implementation benchmarked and verified against `java.util.Arrays.sort()`.
* **`Bubble.java`**: Generic bubble sort with early-exit swap optimization.
* **`LSBS.java`**: Generic iterative binary search algorithm (`O(log n)`) returning element indices across sorted collections.

---

## C++ — Memory Management & Templates
* **`Array.h` & `array_driver.cpp`**: Custom templated `Array<T>` class featuring dynamic heap allocation, destructor cleanup, bounds checking, and overloaded operators (`<<`, `>>`, `=`, `==`, `[]`).
* **`linked_list.cpp`**: Interactive CLI menu-driven singly linked list supporting dynamic node insertion, search, deletion, and full list memory deallocation.
* **`sentence_generator.cpp`**: Random sentence generator utilizing C-style strings, pointer arrays, and character manipulation.

---

## Python — OOP, Recursion & GUI
* **`fast_food.py`**: Desktop point-of-sale ordering interface built with `tkinter`, featuring itemized checkboxes, custom order notes, and dynamic receipt calculation.
* **`prod_worker.py`**: Object-oriented employee management program demonstrating class inheritance, encapsulation, and input validation.
* **`recursive_lines.py`**: Recursive algorithm to locate the maximum value in a randomly generated dataset.
* **`lo_shu_magic.py`**: 2D matrix validator verifying row, column, and diagonal sums for a 4x4 magic square.
* **`star_and_circle.py`**: Nested loop geometric pattern renderer using Python's `turtle` graphics library.

---

## Oracle SQL — Database Design & Administration
* **Schema & Transactions (`ch05`, `ch06`)**: Table creation, foreign key constraints, `INSERT`/`UPDATE`/`DELETE` operations, transaction rollbacks, custom sequences, synonyms, and function-based indexes.
* **Security & Access Control (`ch07`)**: User provisioning and Role-Based Access Control (RBAC) enforcing the principle of least privilege across distinct business roles.
* **Querying & Analytics (`ch08`–`ch13`)**: Multi-table `JOIN`s, set operators (`MINUS`), aggregate reporting (`GROUP BY`/`HAVING`), nested subqueries, Common Table Expressions (`WITH`), read-only views, and Top-N analysis.

---

## HTML & CSS — Mock Small-Business Websites
* **`web/`**: Mock commercial small-business websites with efficient layouts.