
from typing import TypeVar, Generic, List, Tuple, Iterator
from copy import deepcopy

from graph.iterators import (
    GraphIterator,
    ReverseGraphIterator,
    ConstGraphIterator,
    ConstReverseGraphIterator
)

T = TypeVar("T")


class DirectedGraph(Generic[T]):
    Edge = Tuple[T, T]

    def __init__(self):
        self._vertices: List[T] = []
        self._edges: List[Edge] = []

    def __len__(self) -> int:
        return len(self._vertices)

    def __iter__(self) -> Iterator[T]:
        return self.iter_vertices()

    def __contains__(self, vertex: T) -> bool:
        return self.has_vertex(vertex)

    def empty(self) -> bool:
        return len(self._vertices) == 0

    def is_empty(self) -> bool:
        return self.empty()

    def clear(self) -> None:
        self._vertices.clear()
        self._edges.clear()

    def copy(self):
        return deepcopy(self)

    def __copy__(self):
        return self.copy()

    def __deepcopy__(self, memo):
        result = DirectedGraph()
        memo[id(self)] = result
        result._vertices = deepcopy(self._vertices, memo)
        result._edges = deepcopy(self._edges, memo)
        return result

    def assign_from(self, other: "DirectedGraph[T]") -> None:
        if not isinstance(other, DirectedGraph):
            raise TypeError("Expected a DirectedGraph")

        if other is self:
            return

        copied = other.copy()
        self._vertices = copied._vertices
        self._edges = copied._edges

    def has_vertex(self, vertex: T) -> bool:
        return vertex in self._vertices

    def contains_vertex(self, vertex: T) -> bool:
        return self.has_vertex(vertex)

    def has_edge(self, source: T, destination: T) -> bool:
        return (source, destination) in self._edges

    def contains_edge(self, source: T, destination: T) -> bool:
        return self.has_edge(source, destination)

    def vertex_count(self) -> int:
        return len(self._vertices)

    def edge_count(self) -> int:
        return len(self._edges)

    def add_vertex(self, vertex: T) -> None:
        if self.has_vertex(vertex):
            raise ValueError("Vertex already exists")

        self._vertices.append(vertex)
        self._vertices.sort()

    def add_edge(self, source: T, destination: T) -> None:
        self._check_vertex(source)
        self._check_vertex(destination)

        edge = (source, destination)

        if self.has_edge(source, destination):
            raise ValueError("Edge already exists")

        self._edges.append(edge)
        self._edges.sort()

    def remove_vertex(self, vertex: T) -> None:
        self._check_vertex(vertex)

        self._vertices.remove(vertex)

        self._edges = [
            edge for edge in self._edges
            if edge[0] != vertex and edge[1] != vertex
        ]

    def remove_edge(self, source: T, destination: T) -> None:
        edge = (source, destination)

        if not self.has_edge(source, destination):
            raise ValueError("Edge does not exist")

        self._edges.remove(edge)

    def _check_vertex(self, vertex: T) -> None:
        if not self.has_vertex(vertex):
            raise ValueError("Vertex does not exist")

    def out_degree(self, vertex: T) -> int:
        self._check_vertex(vertex)

        return sum(
            1 for source, destination in self._edges
            if source == vertex
        )

    def in_degree(self, vertex: T) -> int:
        self._check_vertex(vertex)

        return sum(
            1 for source, destination in self._edges
            if destination == vertex
        )

    def degree(self, vertex: T) -> int:
        return self.in_degree(vertex) + self.out_degree(vertex)

    def edge_degree(self, source: T, destination: T) -> int:
        edge = (source, destination)

        if edge not in self._edges:
            raise ValueError("Edge does not exist")

        return sum(
            1 for current in self._edges
            if current != edge
            and (
                current[0] == source
                or current[1] == source
                or current[0] == destination
                or current[1] == destination
            )
        )

    # Forward vertex iterator

    def iter_vertices(self):
        return GraphIterator(
            self._vertices,
            remove_callback=self.remove_vertex
        )

    # Forward edge iterator

    def iter_edges(self):
        return GraphIterator(
            self._edges,
            remove_callback=lambda edge: self.remove_edge(*edge)
        )

    # Edges connected to a vertex

    def iter_incident_edges(self, vertex: T):
        self._check_vertex(vertex)

        edges = [
            edge for edge in self._edges
            if edge[0] == vertex or edge[1] == vertex
        ]

        return GraphIterator(
            edges,
            remove_callback=lambda edge: self.remove_edge(*edge)
        )

    # Vertices reached by outgoing edges

    def iter_adjacent_vertices(self, vertex: T):
        self._check_vertex(vertex)

        adjacent = [
            destination
            for source, destination in self._edges
            if source == vertex
        ]

        return GraphIterator(adjacent)

    # Reverse iterators

    def reverse_vertices(self):
        return ReverseGraphIterator(
            self._vertices,
            remove_callback=self.remove_vertex
        )

    def reverse_edges(self):
        return ReverseGraphIterator(
            self._edges,
            remove_callback=lambda edge: self.remove_edge(*edge)
        )

    def reverse_incident_edges(self, vertex: T):
        self._check_vertex(vertex)

        edges = [
            edge for edge in self._edges
            if edge[0] == vertex or edge[1] == vertex
        ]

        return ReverseGraphIterator(edges)

    def reverse_adjacent_vertices(self, vertex: T):
        self._check_vertex(vertex)

        adjacent = [
            destination
            for source, destination in self._edges
            if source == vertex
        ]

        return ReverseGraphIterator(adjacent)

    # Read-only iterators

    def const_vertices(self):
        return ConstGraphIterator(self._vertices)

    def const_edges(self):
        return ConstGraphIterator(self._edges)

    def const_incident_edges(self, vertex: T):
        self._check_vertex(vertex)

        edges = [
            edge for edge in self._edges
            if edge[0] == vertex or edge[1] == vertex
        ]

        return ConstGraphIterator(edges)

    def const_adjacent_vertices(self, vertex: T):
        self._check_vertex(vertex)

        adjacent = [
            destination
            for source, destination in self._edges
            if source == vertex
        ]

        return ConstGraphIterator(adjacent)

    
    # Read-only reverse iterators
    def const_reverse_vertices(self):
        return ConstReverseGraphIterator(self._vertices)

    def const_reverse_edges(self):
        return ConstReverseGraphIterator(self._edges)

    def const_reverse_incident_edges(self, vertex: T):
        self._check_vertex(vertex)

        edges = [
            edge for edge in self._edges
            if edge[0] == vertex or edge[1] == vertex
        ]

        return ConstReverseGraphIterator(edges)

    def const_reverse_adjacent_vertices(self, vertex: T):
        self._check_vertex(vertex)

        adjacent = [
            destination
            for source, destination in self._edges
            if source == vertex
        ]

        return ConstReverseGraphIterator(adjacent)


    # Remove elements through iterators

    def remove_vertex_at(self, iterator: GraphIterator):
        return iterator.remove_current()

    def remove_edge_at(self, iterator: GraphIterator):
        return iterator.remove_current()

    # Comparison operations

    def __eq__(self, other):
        if not isinstance(other, DirectedGraph):
            return NotImplemented

        return (
            self._vertices == other._vertices
            and self._edges == other._edges
        )

    def __ne__(self, other):
        return not self == other

    def __lt__(self, other):
        if not isinstance(other, DirectedGraph):
            return NotImplemented

        return (
            self._vertices,
            self._edges
        ) < (
            other._vertices,
            other._edges
        )

    def __le__(self, other):
        return self == other or self < other

    def __gt__(self, other):
        return other < self

    def __ge__(self, other):
        return self == other or self > other

    # Text representation

    def __str__(self):
        vertices = ", ".join(
            str(vertex)
            for vertex in self.iter_vertices()
        )

        edges = ", ".join(
            f"{source} -> {destination}"
            for source, destination in self.iter_edges()
        )

        return (
            f"Vertices: [{vertices}]\n"
            f"Edges: [{edges}]"
        )

    def __repr__(self):
        return str(self)
