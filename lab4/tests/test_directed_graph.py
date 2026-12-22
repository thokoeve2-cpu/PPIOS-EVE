
import unittest
from graph.directed_graph import DirectedGraph
from graph.iterators import GraphIterator, ReverseGraphIterator


class TestDirectedGraph(unittest.TestCase):

    def setUp(self):
        self.graph = DirectedGraph()

        for vertex in ["A", "B", "C", "D"]:
            self.graph.add_vertex(vertex)

        self.graph.add_edge("A", "B")
        self.graph.add_edge("A", "C")
        self.graph.add_edge("B", "C")
        self.graph.add_edge("C", "D")

    def test_empty_graph(self):
        graph = DirectedGraph()
        self.assertTrue(graph.empty())
        self.assertEqual(graph.vertex_count(), 0)
        self.assertEqual(graph.edge_count(), 0)

    def test_add_vertices(self):
        self.assertTrue(self.graph.has_vertex("A"))
        self.assertEqual(self.graph.vertex_count(), 4)

    def test_add_duplicate_vertex(self):
        with self.assertRaises(ValueError):
            self.graph.add_vertex("A")

    def test_add_edges(self):
        self.assertTrue(self.graph.has_edge("A", "B"))
        self.assertEqual(self.graph.edge_count(), 4)

    def test_duplicate_edge(self):
        with self.assertRaises(ValueError):
            self.graph.add_edge("A", "B")

    def test_missing_vertex_edge(self):
        with self.assertRaises(ValueError):
            self.graph.add_edge("A", "Z")

    def test_remove_edge(self):
        self.graph.remove_edge("A", "B")
        self.assertFalse(self.graph.has_edge("A", "B"))

    def test_remove_vertex(self):
        self.graph.remove_vertex("A")
        self.assertFalse(self.graph.has_vertex("A"))
        self.assertFalse(self.graph.has_edge("A", "B"))
        self.assertEqual(self.graph.edge_count(), 2)

    def test_degrees(self):
        self.assertEqual(self.graph.out_degree("A"), 2)
        self.assertEqual(self.graph.in_degree("C"), 2)
        self.assertEqual(self.graph.degree("C"), 3)

    def test_edge_degree(self):
        self.assertEqual(self.graph.edge_degree("A", "B"), 2)

    def test_vertex_iterator(self):
        self.assertEqual(list(self.graph.iter_vertices()), ["A", "B", "C", "D"])

    def test_edge_iterator(self):
        self.assertEqual(len(list(self.graph.iter_edges())), 4)

    def test_adjacent_vertices(self):
        self.assertEqual(
            list(self.graph.iter_adjacent_vertices("A")),
            ["B", "C"]
        )

    def test_incident_edges(self):
        self.assertEqual(
            len(list(self.graph.iter_incident_edges("C"))),
            3
        )

    def test_reverse_iterator(self):
        self.assertEqual(
            list(self.graph.reverse_vertices()),
            ["D", "C", "B", "A"]
        )

    def test_const_iterator(self):
        iterator = self.graph.const_vertices()

        with self.assertRaises(TypeError):
            iterator.remove_current()

    def test_copy(self):
        copied = self.graph.copy()
        self.assertEqual(self.graph, copied)

        copied.add_vertex("E")
        self.assertNotEqual(self.graph, copied)

    def test_assignment(self):
        other = DirectedGraph()
        other.assign_from(self.graph)
        self.assertEqual(other, self.graph)

    def test_comparisons(self):
        other = self.graph.copy()
        self.assertTrue(self.graph == other)
        self.assertFalse(self.graph != other)
        self.assertTrue(self.graph <= other)
        self.assertTrue(self.graph >= other)

    def test_clear(self):
        self.graph.clear()
        self.assertTrue(self.graph.empty())

    def test_string_representation(self):
        result = str(self.graph)
        self.assertIn("A -> B", result)

    def test_remove_using_vertex_iterator(self):
        iterator = self.graph.iter_vertices()
        next(iterator)
        self.graph.remove_vertex_at(iterator)

        self.assertFalse(self.graph.has_vertex("A"))

    def test_remove_using_edge_iterator(self):
        iterator = self.graph.iter_edges()
        next(iterator)
        self.graph.remove_edge_at(iterator)

        self.assertFalse(self.graph.has_edge("A", "B"))

    def test_missing_vertex_degree(self):
        with self.assertRaises(ValueError):
            self.graph.degree("Z")


    
    def test_length_and_contains(self):
        self.assertEqual(len(self.graph), 4)
        self.assertIn("A", self.graph)
        self.assertNotIn("Z", self.graph)

    def test_empty_alias(self):
        graph = DirectedGraph()
        self.assertTrue(graph.is_empty())

    def test_copy_method(self):
        copied = self.graph.copy()
        self.assertEqual(copied, self.graph)

    def test_assign_from_self(self):
        self.graph.assign_from(self.graph)
        self.assertEqual(self.graph.vertex_count(), 4)

    def test_invalid_assignment(self):
        with self.assertRaises(TypeError):
            self.graph.assign_from([1, 2, 3])

    def test_remove_missing_vertex(self):
        with self.assertRaises(ValueError):
            self.graph.remove_vertex("Z")

    def test_remove_missing_edge(self):
        with self.assertRaises(ValueError):
            self.graph.remove_edge("A", "D")

    def test_missing_vertex_out_degree(self):
        with self.assertRaises(ValueError):
            self.graph.out_degree("Z")

    def test_missing_vertex_in_degree(self):
        with self.assertRaises(ValueError):
            self.graph.in_degree("Z")

    def test_missing_edge_degree(self):
        with self.assertRaises(ValueError):
            self.graph.edge_degree("A", "D")

    def test_all_reverse_iterators(self):
        self.assertEqual(
            list(self.graph.reverse_edges()),
            list(reversed(list(self.graph.iter_edges())))
        )

        self.assertEqual(
            list(self.graph.reverse_incident_edges("C")),
            list(reversed(list(self.graph.iter_incident_edges("C"))))
        )

        self.assertEqual(
            list(self.graph.reverse_adjacent_vertices("A")),
            ["C", "B"]
        )

    def test_all_const_iterators(self):
        self.assertEqual(len(list(self.graph.const_edges())), 4)
        self.assertEqual(len(list(self.graph.const_incident_edges("C"))), 3)
        self.assertEqual(
            list(self.graph.const_adjacent_vertices("A")),
            ["B", "C"]
        )

        for iterator in (
            self.graph.const_edges(),
            self.graph.const_incident_edges("C"),
            self.graph.const_adjacent_vertices("A")
        ):
            with self.assertRaises(TypeError):
                iterator.remove_current()

    def test_comparison_with_non_graph(self):
        self.assertNotEqual(self.graph, "not a graph")
        self.assertNotEqual(self.graph, None)

    def test_comparison_operators(self):
        other = self.graph.copy()
        other.add_vertex("E")

        self.assertTrue(self.graph < other)
        self.assertTrue(self.graph <= other)
        self.assertTrue(other > self.graph)
        self.assertTrue(other >= self.graph)

    def test_iterator_removal(self):
        iterator = self.graph.iter_vertices()
        next(iterator)
        iterator.remove_current()

        self.assertFalse(self.graph.has_vertex("A"))

    def test_reverse_iterator_removal(self):
        iterator = self.graph.reverse_vertices()
        next(iterator)
        iterator.remove_current()

        self.assertFalse(self.graph.has_vertex("D"))

    
class TestGraphIterators(unittest.TestCase):

    def test_previous_element(self):
        iterator = GraphIterator([10, 20, 30])
        self.assertEqual(next(iterator), 10)
        self.assertEqual(iterator.prev(), 10)

    def test_current_element(self):
        iterator = GraphIterator([10, 20, 30])
        self.assertEqual(next(iterator), 10)
        self.assertEqual(iterator.current, 10)

    def test_current_before_iteration(self):
        iterator = GraphIterator([10, 20])

        with self.assertRaises(StopIteration):
            _ = iterator.current

    def test_previous_at_beginning(self):
        iterator = GraphIterator([10, 20])

        with self.assertRaises(StopIteration):
            iterator.prev()

    def test_reverse_previous(self):
        iterator = ReverseGraphIterator([10, 20, 30])
        self.assertEqual(next(iterator), 30)
        self.assertEqual(iterator.prev(), 30)

    def test_forward_exhaustion(self):
        iterator = GraphIterator([10])

        self.assertEqual(next(iterator), 10)

        with self.assertRaises(StopIteration):
            next(iterator)

    def test_reverse_exhaustion(self):
        iterator = ReverseGraphIterator([10])

        self.assertEqual(next(iterator), 10)

        with self.assertRaises(StopIteration):
            next(iterator)

    def test_remove_without_callback(self):
        iterator = GraphIterator([10, 20])
        next(iterator)

        with self.assertRaises(RuntimeError):
            iterator.remove_current()



if __name__ == "__main__":
    unittest.main()


class TestConstReverseIterators(unittest.TestCase):

    def setUp(self):
        self.graph = DirectedGraph()

        for vertex in ["A", "B", "C"]:
            self.graph.add_vertex(vertex)

        self.graph.add_edge("A", "B")
        self.graph.add_edge("A", "C")
        self.graph.add_edge("B", "C")

    def test_const_reverse_vertices(self):
        result = list(self.graph.const_reverse_vertices())
        self.assertEqual(result, ["C", "B", "A"])

    def test_const_reverse_edges(self):
        result = list(self.graph.const_reverse_edges())
        self.assertEqual(
            result,
            [("B", "C"), ("A", "C"), ("A", "B")]
        )

    def test_const_reverse_incident_edges(self):
        result = list(
            self.graph.const_reverse_incident_edges("A")
        )
        self.assertEqual(
            result,
            [("A", "C"), ("A", "B")]
        )

    def test_const_reverse_adjacent_vertices(self):
        result = list(
            self.graph.const_reverse_adjacent_vertices("A")
        )
        self.assertEqual(result, ["C", "B"])

    def test_const_reverse_iterator_cannot_remove(self):
        iterator = self.graph.const_reverse_vertices()
        next(iterator)

        with self.assertRaises(TypeError):
            iterator.remove_current()

