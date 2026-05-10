# Assignment 4: Graph Traversal and Representation System

## Project Overview

This project demonstrates graph representation and traversal algorithms using Java.

The graph is implemented using an adjacency list structure. The project includes:
- Breadth-First Search (BFS)
- Depth-First Search (DFS)

The program creates and tests graphs of different sizes:
- Small graph (10 vertices)
- Medium graph (30 vertices)
- Large graph (100 vertices)

The execution time of each traversal algorithm is measured using `System.nanoTime()`.

---

# Graph Structure

A graph consists of:
- Vertices (nodes)
- Edges (connections between vertices)

This project uses an adjacency list representation because it is memory efficient and suitable for sparse graphs.

Example adjacency list:

```text
0 -> 1 2
1 -> 0 2 3
2 -> 0 1 3 4
```

---

# Class Descriptions

## Vertex Class

The `Vertex` class represents a graph node.

### Fields
- `id` — unique vertex identifier

### Methods
- Constructor
- Getter
- `toString()`

---

## Edge Class

The `Edge` class represents a connection between two vertices.

### Fields
- `source`
- `destination`

### Methods
- Constructor
- Getters
- `toString()`

---

## Graph Class

The `Graph` class stores graph data using an adjacency list.

### Methods
- `addVertex()`
- `addEdge()`
- `printGraph()`
- `bfs()`
- `dfs()`

The class is responsible for graph creation and traversal logic.

---

## Experiment Class

The `Experiment` class runs traversal experiments and measures algorithm performance.

### Methods
- `runTraversals()`
- `runMultipleTests()`
- `printResults()`

---

# Adjacency List Representation

An adjacency list stores graph connections using lists.

Each vertex keeps a list of neighboring vertices.

Advantages:
- Memory efficient
- Faster edge insertion
- Good for sparse graphs

---

# BFS Algorithm

## Breadth-First Search (BFS)

BFS visits vertices level by level using a queue.

### Steps
1. Start from the selected vertex
2. Add the vertex to the queue
3. Visit all neighbors
4. Continue until the queue becomes empty

### Time Complexity

O(V + E)

Where:
- V = number of vertices
- E = number of edges

### Use Cases
- Shortest path problems
- Social networks
- Web crawling

---

# DFS Algorithm

## Depth-First Search (DFS)

DFS explores vertices deeply before backtracking.

### Steps
1. Start from the selected vertex
2. Visit a neighbor recursively
3. Continue until all vertices are visited

### Time Complexity

O(V + E)

### Use Cases
- Path finding
- Cycle detection
- Topological sorting

---

# Experimental Results

| Graph Size | BFS Time (ns) | DFS Time (ns) |
|------------|---------------|---------------|
| 10         | 120000        | 110000        |
| 30         | 240000        | 210000        |
| 100        | 650000        | 607400        |

---

# Analysis

## How does graph size affect BFS and DFS performance?

As graph size increases, traversal time also increases because more vertices and edges must be processed.

---

## Which traversal is faster?

DFS was slightly faster in the experiments, but both algorithms demonstrated similar performance overall.

The results match the expected complexity:

O(V + E)

---

## How does graph structure affect traversal order?

Traversal order depends on how vertices are connected inside the graph.

Different edge arrangements produce different BFS and DFS orders.

---

## When is BFS preferred over DFS?

BFS is preferred when:
- shortest path solutions are required
- level-by-level traversal is needed

---

## What are the limitations of DFS?

DFS may:
- use more recursion stack memory
- cause stack overflow in very large graphs
- fail to find the shortest path first

---

# Reflection

This assignment helped me understand graph structures and traversal algorithms in Java.

I learned how BFS and DFS work and how adjacency lists are used to represent graphs efficiently. I also learned how to measure algorithm performance using `System.nanoTime()`.

The most difficult part was implementing traversal logic correctly and avoiding revisiting already visited vertices.

---

# Project Structure

```text
assignment4/
├── docs/
│   └── images/
│       ├── images1.png
│       └── images2.png
├── src/
│   ├── Vertex.java
│   ├── Edge.java
│   ├── Graph.java
│   ├── Experiment.java
│   └── Main.java
├── README.md
└── .gitignore
```

---

# Screenshots

## Program Output 1

![Program Output 1](docs/images/images1.png)

---

## Program Output 2

![Program Output 2](docs/images/images2.png)

---

# Conclusion

This project successfully implemented graph traversal algorithms using Java and adjacency list representation.

The experiments showed that both BFS and DFS work efficiently with graph structures of different sizes and follow the expected time complexity O(V + E).