
import unittest
from array import array
from sorting.binary_tree_sort import binary_tree_sort


class Student:
    def __init__(self, name, age):
        self.name = name
        self.age = age


class TestBinaryTreeSort(unittest.TestCase):

    def test_integers(self):
        self.assertEqual(
            binary_tree_sort([5, 2, 8, 1, 3]),
            [1, 2, 3, 5, 8]
        )

    def test_array_input(self):
        numbers = array('i', [5, 2, 8, 1, 3])
        result = binary_tree_sort(numbers)
        self.assertEqual(result, [1, 2, 3, 5, 8])

    def test_empty_list(self):
        self.assertEqual(binary_tree_sort([]), [])

    def test_duplicates(self):
        self.assertEqual(
            binary_tree_sort([4, 2, 4, 1, 2]),
            [1, 2, 2, 4, 4]
        )

    def test_negative_numbers(self):
        self.assertEqual(
            binary_tree_sort([-3, 5, -1, 0]),
            [-3, -1, 0, 5]
        )

    def test_custom_objects(self):
        students = [
            Student("Anna", 22),
            Student("John", 19),
            Student("Mary", 21)
        ]

        result = binary_tree_sort(students, key=lambda s: s.age)

        self.assertEqual(
            [student.age for student in result],
            [19, 21, 22]
        )


if __name__ == "__main__":
    unittest.main()
