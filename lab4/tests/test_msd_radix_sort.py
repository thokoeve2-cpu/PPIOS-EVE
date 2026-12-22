import unittest
from array import array
from sorting.msd_radix_sort import msd_radix_sort


class Student:
    def __init__(self, name, student_id):
        self.name = name
        self.student_id = student_id


class TestMSDRadixSort(unittest.TestCase):

    def test_positive_integers(self):
        self.assertEqual(
            msd_radix_sort([170, 45, 75, 90, 802, 24, 2, 66]),
            [2, 24, 45, 66, 75, 90, 170, 802]
        )

    def test_array_input(self):
        numbers = array('i', [170, 45, 75, 802, 24, 2, 66])
        self.assertEqual(
            msd_radix_sort(numbers),
            [2, 24, 45, 66, 75, 170, 802]
        )

    def test_negative_integers(self):
        self.assertEqual(
            msd_radix_sort([-45, -10, -100, -2, -75]),
            [-100, -75, -45, -10, -2]
        )

    def test_mixed_integers(self):
        self.assertEqual(
            msd_radix_sort([5, -10, 0, 100, -2, 45]),
            [-10, -2, 0, 5, 45, 100]
        )

    def test_empty_list(self):
        self.assertEqual(msd_radix_sort([]), [])

    def test_duplicates(self):
        self.assertEqual(
            msd_radix_sort([5, 2, 5, 1, 2]),
            [1, 2, 2, 5, 5]
        )

    def test_custom_objects(self):
        students = [
            Student("Anna", 305),
            Student("John", 102),
            Student("Mary", 201)
        ]

        result = msd_radix_sort(
            students,
            key=lambda student: student.student_id
        )

        self.assertEqual(
            [student.student_id for student in result],
            [102, 201, 305]
        )

    def test_invalid_key(self):
        with self.assertRaises(TypeError):
            msd_radix_sort(["Anna", "John"])


if __name__ == "__main__":
    unittest.main()