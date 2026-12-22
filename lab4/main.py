
from sorting.binary_tree_sort import binary_tree_sort
from sorting.msd_radix_sort import msd_radix_sort
from graph.directed_graph import DirectedGraph
from graph.visualize import visualize_graph


def sorting_menu():
    while True:
        print("\n========== SORTING ALGORITHMS ==========")
        print("1. Binary Tree Sort")
        print("2. MSD Radix Sort")
        print("0. Back")

        choice = input("Choose an option: ")

        if choice == "1":
            values = [45, 12, 78, 3, 25, 12, 90]
            print("\nOriginal list:", values)
            print("Sorted list:", binary_tree_sort(values))

        elif choice == "2":
            values = [170, 45, 75, -90, 802, 24, 2, 66]
            print("\nOriginal list:", values)
            print("Sorted list:", msd_radix_sort(values))

        elif choice == "0":
            break

        else:
            print("Invalid choice. Try again.")


def display_adjacency_list(graph):
    print("\n========== ADJACENCY LIST ==========")

    for vertex in graph.iter_vertices():
        adjacent = list(graph.iter_adjacent_vertices(vertex))

        print(f"\n{vertex}:")

        if adjacent:
            for destination in adjacent:
                print(f"  -> {destination}")
        else:
            print("  No outgoing connections")


def display_graph(graph):
    print("\n========== GRAPH STRUCTURE ==========")
    print(graph)

    display_adjacency_list(graph)

    try:
        filename = visualize_graph(graph)
        print("\nVisual graph saved as:", filename)
    except Exception as error:
        print("\nCould not generate visual graph:", error)


def graph_menu():
    graph = DirectedGraph()

    while True:
        print("\n========== DIRECTED GRAPH ==========")
        print("1. Add vertex")
        print("2. Add edge")
        print("3. Display graph")
        print("4. Show vertex and edge counts")
        print("5. Show vertex degrees")
        print("6. Remove vertex")
        print("7. Remove edge")
        print("8. Display vertices in reverse")
        print("9. Display edges in reverse")
        print("10. Display adjacent vertices")
        print("11. Display incident edges")
        print("12. Check vertex existence")
        print("13. Check edge existence")
        print("14. Clear graph")
        print("0. Back")

        choice = input("Choose an option: ")

        try:
            if choice == "1":
                vertex = input("Enter vertex: ")
                graph.add_vertex(vertex)
                print("Vertex added.")

            elif choice == "2":
                source = input("Enter source vertex: ")
                destination = input("Enter destination vertex: ")
                graph.add_edge(source, destination)
                print("Edge added.")

            elif choice == "3":
                display_graph(graph)

            elif choice == "4":
                print("Vertices:", graph.vertex_count())
                print("Edges:", graph.edge_count())

            elif choice == "5":
                vertex = input("Enter vertex: ")
                print("In-degree:", graph.in_degree(vertex))
                print("Out-degree:", graph.out_degree(vertex))
                print("Total degree:", graph.degree(vertex))

            elif choice == "6":
                vertex = input("Enter vertex to remove: ")
                graph.remove_vertex(vertex)
                print("Vertex removed.")

            elif choice == "7":
                source = input("Enter source vertex: ")
                destination = input("Enter destination vertex: ")
                graph.remove_edge(source, destination)
                print("Edge removed.")

            elif choice == "8":
                print("Reverse vertices:", list(graph.reverse_vertices()))

            elif choice == "9":
                print("Reverse edges:", list(graph.reverse_edges()))

            elif choice == "10":
                vertex = input("Enter vertex: ")
                print("Adjacent vertices:",
                      list(graph.iter_adjacent_vertices(vertex)))

            elif choice == "11":
                vertex = input("Enter vertex: ")
                print("Incident edges:",
                      list(graph.iter_incident_edges(vertex)))

            elif choice == "12":
                vertex = input("Enter vertex: ")
                print("Vertex exists:", graph.has_vertex(vertex))

            elif choice == "13":
                source = input("Enter source vertex: ")
                destination = input("Enter destination vertex: ")
                print("Edge exists:", graph.has_edge(source, destination))

            elif choice == "14":
                graph.clear()
                print("Graph cleared.")

            elif choice == "0":
                break

            else:
                print("Invalid choice. Try again.")

        except (ValueError, TypeError, RuntimeError) as error:
            print("Error:", error)


def main():
    while True:
        print("\n========== LABORATORY WORK 4 ==========")
        print("1. Sorting algorithms")
        print("2. Directed graph")
        print("0. Exit")

        choice = input("Choose an option: ")

        if choice == "1":
            sorting_menu()

        elif choice == "2":
            graph_menu()

        elif choice == "0":
            print("Exiting Laboratory Work 4.")
            break

        else:
            print("Invalid choice. Try again.")


if __name__ == "__main__":
    main()
