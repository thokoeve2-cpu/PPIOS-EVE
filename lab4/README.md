# Laboratory Work 4 – Variant 8

## Project Description

This project implements two sorting algorithms and a directed graph using Python.

### Task 1: Sorting Algorithms

The project implements:

1. **Binary Tree Sort** – sorts elements by inserting them into a binary search tree and performing an in-order traversal.
2. **MSD Radix Sort** – sorts elements by processing digits from the most significant digit to the least significant digit.

Both algorithms support Python built-in values and user-defined objects through key functions.

### Task 2: Directed Graph

The project implements a generic directed graph using ordered edge lists.

The graph supports:
- Adding and removing vertices and edges.
- Checking whether vertices and edges exist.
- Counting vertices and edges.
- Calculating vertex degrees.
- Forward and reverse iterators.
- Read-only iterator variants.
- Removing vertices and edges through iterators.
- Copying and comparing graphs.
- Clearing the graph.
- Displaying the graph structure.

Graph visualization is also supported using Graphviz.

## Project Structure

```text
lab4/
├── graph/
│   ├── __init__.py
│   ├── directed_graph.py
│   ├── iterators.py
│   └── visualize.py
├── sorting/
│   ├── __init__.py
│   ├── binary_tree_sort.py
│   └── msd_radix_sort.py
├── tests/
│   ├── test_binary_tree_sort.py
│   ├── test_directed_graph.py
│   └── test_msd_radix_sort.py
├── main.py
├── requirements.txt
└── README.md

## Installation

Create and activate a virtual environment:

    python3 -m venv .venv
    source .venv/bin/activate

Install dependencies:

    pip install -r requirements.txt

Graphviz must also be installed on the system for graph visualization.

## Running the Program

Run:

    python main.py

Use the console menu to select sorting algorithms or directed graph operations.

## Running Tests

Run all unit tests:

    python -m unittest discover -s tests -v

## Checking Test Coverage

Run:

    coverage erase
    coverage run --source=sorting,graph -m unittest discover -s tests
    coverage report -m

The current test suite contains 67 tests and achieves 93% total code coverage.

## Technologies Used

- Python
- Python unittest
- Coverage.py
- Graphviz
