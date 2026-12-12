package assignments.graphs;

import org.jgrapht.*;

import org.jgrapht.graph.*;

import org.jgrapht.Graphs;

import java.io.*;

import java.net.*;

import java.util.*;

public class EulerPaths {

    // add graph initializations
    private Graph<String, DefaultEdge> g = new Multigraph<>(DefaultEdge.class);


    private List<String> solved = new ArrayList<>();


   
    public void FindSolution() {

        solved.clear();

        // Step 1, Check how many "odd" vertices exist. (and odd vertice is one with an odd numer of edges)
        int odd = 0;
        String start = null;

        for (String v : g.vertexSet()) {

            int deg = g.degreeOf(v);

            if (deg % 2 != 0) {
                odd++;
            }

            if (deg > 0 && start == null) {
                start = v;
            }

            if (deg % 2 != 0) {
                start = v;
            }
        }

        // step 2, check Euler path condition. (A euler path or circuit only exists if there is exactly 0 or 2 odd certicies)
        if (odd != 0 && odd != 2) {
            System.out.println("Graph is unsolvable");
            return;
        }

        // Empty graph
        if (g.edgeSet().isEmpty()) {
            System.out.println("No edges to traverse.");
            return;
        }


        // step 3, check if start is connected
        Set<String> used = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.add(start);
        used.add(start);

        while (!queue.isEmpty()) {
            String cursor = queue.poll();

            for (DefaultEdge e : g.edgesOf(cursor)) {
                String next = Graphs.getOppositeVertex(g, e, cursor);

                if (!used.contains(next)) {
                    used.add(next); 
                    queue.add(next);
                }
            }
        }

        for (String v : g.vertexSet()) {
            if (g.degreeOf(v) > 0 && !used.contains(v)) {
                System.out.println("Graph is unconnected");
                return;
            }
        }

        
        // step 4, find the Euler path

        Stack<String> stack = new Stack<>();
        Set<DefaultEdge> usedE = new HashSet<>();

        List<String> route = new ArrayList<>();

        // Added this to store unused edges for each vertex
        Map<String, Deque<DefaultEdge>> unusedEdges = new HashMap<>();

        for (String v : g.vertexSet()) {
            unusedEdges.put(v, new ArrayDeque<>(g.edgesOf(v)));
        }

        stack.push(start);

        while (!stack.isEmpty()){

            String cursor = stack.peek();

            DefaultEdge unCrossed = null;

            Deque<DefaultEdge> edges = unusedEdges.get(cursor);

            while (!edges.isEmpty()) {

                DefaultEdge e = edges.removeFirst();

                if (usedE.add(e)) {
                    unCrossed = e;
                    break;
                }
            }

            if (unCrossed != null) {

                String next = Graphs.getOppositeVertex(g, unCrossed, cursor);

                stack.push(next);
            }
            else {
                route.add(stack.pop());
            }
        }


        // step 5, verify every edge was used.

        if (usedE.size() != g.edgeSet().size()) {
            System.out.println("Euler path not found.");
            return;
        }

        Collections.reverse(route);
        solved = route;

        System.out.println("Euler path found!");
        PrintGraph();
    }

    public void PrintGraph() {
        // TODO: ?

        System.out.println("Euler Path:");

        for (int i = 0; i < solved.size(); i++) {

            System.out.print(solved.get(i));

            if (i < solved.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
    }


    public void displayGraph() {

        //TODO: Add some visual graph representation.
        // USING JGRAPHX and JGRAPHT imports.
    }

    public static void main(String[] args) {

        EulerPaths bridgesOfKonigsberg = new EulerPaths();

        // Initialize the Konigsberg bridge graph representation
        bridgesOfKonigsberg.g.addVertex("North");
        bridgesOfKonigsberg.g.addVertex("South");
        bridgesOfKonigsberg.g.addVertex("West");
        bridgesOfKonigsberg.g.addVertex("East");

        // Northern bridges
        bridgesOfKonigsberg.g.addEdge("North", "West");
        bridgesOfKonigsberg.g.addEdge("West", "North");
        bridgesOfKonigsberg.g.addEdge("East", "North");

        // southern bridges
        bridgesOfKonigsberg.g.addEdge("West", "South");
        bridgesOfKonigsberg.g.addEdge("West", "South");
        bridgesOfKonigsberg.g.addEdge("East", "South");

        // middle bridge
        bridgesOfKonigsberg.g.addEdge("West", "East");

        // Find Euler path
        bridgesOfKonigsberg.FindSolution();
        

        //
        //Test a solvable graph
        //

        System.out.println("\n--- Testing Solvable Graph ---");

        EulerPaths testGraph = new EulerPaths();

        // Add vertices
        testGraph.g.addVertex("A");
        testGraph.g.addVertex("B");
        testGraph.g.addVertex("C");
        testGraph.g.addVertex("D");
        testGraph.g.addVertex("E");

        // Add edges
        testGraph.g.addEdge("A", "B");
        testGraph.g.addEdge("B", "C");
        testGraph.g.addEdge("C", "D");
        testGraph.g.addEdge("D", "E");
        testGraph.g.addEdge("E", "B");

        // Find Euler path
        testGraph.FindSolution();


        //
        //Test A Euler Circuit
        //

        System.out.println("\n--- Testing Euler Circuit ---");

        EulerPaths circuitGraph = new EulerPaths();

        // Add vertices
        circuitGraph.g.addVertex("A");
        circuitGraph.g.addVertex("B");
        circuitGraph.g.addVertex("C");

        // Add edges
        circuitGraph.g.addEdge("A", "B");
        circuitGraph.g.addEdge("B", "C");
        circuitGraph.g.addEdge("C", "A");

        // Find Euler circuit
        circuitGraph.FindSolution();
            
    }
}
