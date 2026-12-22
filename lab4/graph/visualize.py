from graphviz import Digraph


def visualize_graph(graph, filename="university_network"):
    diagram = Digraph(
        name="University Campus Network",
        format="png"
    )

    diagram.attr(
        rankdir="LR",
        bgcolor="white",
        splines="ortho",
        nodesep="0.7",
        ranksep="1.0",
        label="UNIVERSITY CAMPUS NETWORK",
        labelloc="t",
        fontsize="20",
        fontname="Arial"
    )

    diagram.attr(
        "node",
        shape="box",
        style="rounded,filled",
        fillcolor="#EAF3FF",
        color="#2864A5",
        fontname="Arial",
        fontsize="11",
        margin="0.2,0.12"
    )

    diagram.attr(
        "edge",
        color="#2864A5",
        penwidth="1.8",
        arrowsize="0.8"
    )

    for vertex in graph.iter_vertices():
        diagram.node(str(vertex), str(vertex))

    for source, destination in graph.iter_edges():
        diagram.edge(str(source), str(destination))

    return diagram.render(filename, cleanup=True)