package assignments.graphs;

import org.jgrapht.*;
// TODO: Import other JgraphT files. It should look like this


import java.io.*;

import java.net.*;

import java.util.*;

public class EulerPaths {

    // add graph initializations
    private Graph<String, DefaultEdge> g = new Multigraph<>(DefaultEdge.class);


    private List<String> solved = new ArrayList<>();


   
    public void FindSolution() {

        // TODO

        // Step 1, Check how many "odd" vertices exist. (and odd vertice is one with an odd numer of edges)
        int odd = 0;

        for (String v : g.vertexSet()) {
            int deg = g.degreeOf(v);

            if (deg % 2 == 1) {
                odd++;
            }
        }
        // step 2, check Euler path condition. (if "more than two" odd degree verticies exist, then this is unsolvable)
        if (odd > 2) {
            System.out.println("Graph is unsolvable");
        }
        // step 3, choose a starting vertex
        // step 4, find the Euler path
        // step 5, verify every path was used.

        System.out.println("Euler path found");
    }

    public void PrintGraph() {

        // TODO: PRINT FOUND SOLUTIONS? OR FALSE?
    }

    public static void main(String[] args) {

        // Initialize the Konigsberg bridge graph representation
        g.addVertex(north);
        g.addVertex(south);
        g.addVertex(west);
        g.addVertex(east);

        // Northern bridges
        g.addEdge(west, north);
        g.addEdge(west, north);
        g.addEdge(east, north);

        // southern bridges
        g.addEdge(west, south);
        g.addEdge(west, south);
        g.addEdge(east, south);

        // middle bridge
        g.addEdge(west, east);
        

        // TODO: Implement main method with calls to each method
    }
}
