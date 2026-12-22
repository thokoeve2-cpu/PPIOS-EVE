from typing import TypeVar, Callable, Optional

T = TypeVar("T")


class Node:
    def __init__(self, value: T):
        self.value = value
        self.left = None
        self.right = None


def binary_tree_sort(data, key: Optional[Callable] = None):
    if key is None:
        key = lambda x: x

    root = None

    def insert(node, value):
        if node is None:
            return Node(value)

        if key(value) < key(node.value):
            node.left = insert(node.left, value)
        else:
            node.right = insert(node.right, value)

        return node

    for item in data:
        root = insert(root, item)

    result = []

    def inorder(node):
        if node is not None:
            inorder(node.left)
            result.append(node.value)
            inorder(node.right)

    inorder(root)
    return result