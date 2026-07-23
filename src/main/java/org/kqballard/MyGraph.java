package org.kqballard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack; 

//This class represents a directed graph using adjacency list 
//representation 
public class MyGraph {
	
	private int V; // No. of vertices 
	private LinkedList<Integer> adj[]; //Adjacency Lists 

	// Constructor 
	MyGraph(int v) 
	{ 
		V = v; 
		adj = new LinkedList[v]; 
		for (int i=0; i<v; ++i) 
			adj[i] = new LinkedList(); 
	} 

	// Function to add an edge into the graph 
	void addEdge(int v,int w) 
	{ 
		adj[v].add(w); 
	} 

	// Returns breadth first traversal from a given source node 
	public String breadthFirstTraversal(int node, int searchLevel) {
		
		StringBuilder sb = new StringBuilder();
		
		// Mark all the vertices as not visited to start
		int visited[] = new int[V]; 
		Map<Integer, List<Integer>> levels = new HashMap<>();
		
		// Create a queue for BFS
		Queue<Integer> queue = new LinkedList<Integer>(); 

		// Mark the current node as visited and enqueue it
		int level = 1;
		visited[node] = level;
		List<Integer> currentLevel = new ArrayList<>();
		currentLevel.add(node);
		levels.put(level, currentLevel);
		queue.add(node); 

		while (queue.size() != 0) { 
			
			// Dequeue a vertex from queue and print it 
			node = queue.poll(); 
			sb.append(node + " ");

			// Get all adjacent vertices of the dequeued vertex s 
			// If a adjacent has not been visited, then mark it visited and enqueue it 
			Iterator<Integer> i = adj[node].listIterator(); 
			while (i.hasNext()) {
				int n = i.next(); 
				if (visited[n] == 0) {
					level = visited[node] + 1;
					visited[n] = level;
					currentLevel = levels.get(level);
					if (currentLevel == null) {
						currentLevel = new ArrayList<>();
					}
					currentLevel.add(n);
					levels.put(level, currentLevel);
					
					if (searchLevel == 0 || visited[n] < searchLevel) {
						queue.add(n);
					}
				} 
			} 
		}
		
		return levels.toString();
	} 

	// Returns depth first traversal from a given source node 
	public String depthFirstTraversal(int node, boolean[] visited, StringBuilder sb) {

		// Mark the current node as visited and enqueue it 
		visited[node] = true;
		sb.append(node + " ");

		// Get all adjacent vertices of the dequeued vertex s 
		// If a adjacent has not been visited, then mark it traverse it 
		Iterator<Integer> i = adj[node].listIterator(); 
		while (i.hasNext()) {
			int n = i.next(); 
			if (!visited[n]) { 
				depthFirstTraversal(n, visited, sb);
			} 
		}
		
		return sb.toString();
	} 

    // A function used by DFS 
    public void depthFirstTraversalAlt(int v, boolean visited[]) {
    	
        // Mark the current node as visited and print it 
        visited[v] = true; 
        System.out.print(v + " "); 
  
        // Recur for all the vertices adjacent to this vertex 
        Iterator<Integer> i = adj[v].listIterator(); 
        while (i.hasNext()) { 
            int n = i.next(); 
            if (!visited[n]) 
            	depthFirstTraversalAlt(n, visited); 
        } 
    }

    // Transpose the graph 
    public String transpose() {
    	
    	MyGraph transposed = new MyGraph(V);
    	
        for (int node = 0; node < V; node++) {
        	for (int i = 0; i < adj[node].size(); i++) {
        		transposed.addEdge(adj[node].get(i), node);
        	}
        }
        
		return transposed.adj.toString(); 
    }
    
    public String shortestPathUnweighted(int start, int dest) {
    	
        int distances[] = new int[V];
        boolean visited[] = new boolean[V];
        int prevNodes[] = new int[V];
        for (int i = 0; i < distances.length; i++) {
        	distances[i] = Integer.MAX_VALUE;
        	prevNodes[i] = -1;
        }
		
		// Create a queue for BFS
		Queue<Integer> queue = new LinkedList<Integer>(); 
		  
        queue.add(start);
        distances[start] = 0;
        visited[start] = true;
        while (queue.size() != 0) {
        	
        	int i = queue.poll();
        	
            Iterator<Integer> iter = adj[i].listIterator();
            while (iter.hasNext()) {
            	int node = iter.next();
            	if (!visited[node]) {
            		if (distances[i] + 1 < distances[node]) {
            			distances[node] = distances[i] + 1;
            			prevNodes[node] = i;
            		}
            		if (!queue.contains(node)) {
            			queue.add(node);
            		}
            	}
            }
            visited[i] = true;
        }
        
        int shortestDist = distances[dest];
        int prevNode = prevNodes[dest];
        String shortestPath = "Distance: " + shortestDist + ", Path: ";
        Stack<Integer> path = new Stack<>();
        path.push(dest);
        while (prevNode != start) {
        	path.push(prevNode);
        	prevNode = prevNodes[prevNode];
        }
        path.push(start);
        while (!path.isEmpty()) {
        	shortestPath += path.pop() + " ";
        }
                
		return shortestPath; 
    }
    
    // Driver method to 
	public static void main(String args[]) 
	{ 
		MyGraph g = new MyGraph(11); 

		g.addEdge(0, 2); 
		g.addEdge(1, 2); 
		g.addEdge(1, 5); 
		g.addEdge(2, 0); 
		g.addEdge(2, 1); 
		g.addEdge(2, 3); 
		g.addEdge(2, 5); 
		g.addEdge(3, 2); 
		g.addEdge(3, 4); 
		g.addEdge(3, 7); 
		g.addEdge(4, 3); 
		g.addEdge(4, 5); 
		g.addEdge(4, 6); 
		g.addEdge(5, 2); 
		g.addEdge(5, 4); 
		g.addEdge(5, 8); 
		g.addEdge(5, 9); 
		g.addEdge(6, 4); 
		g.addEdge(7, 3); 
		g.addEdge(8, 5); 
		g.addEdge(8, 9); 
		g.addEdge(9, 5); 
		g.addEdge(9, 8); 
		g.addEdge(9, 10); 
		g.addEdge(10, 9); 

		int n = 0;
		System.out.println("Breadth first traversal from " + n + ": " + g.breadthFirstTraversal(n, 0));
		System.out.println();

		boolean[] visited = new boolean[11];
		StringBuilder sb = new StringBuilder();
		System.out.println("Depth first traversal from " + n + ": " + g.depthFirstTraversal(n, visited, sb));
		System.out.println();
		
		System.out.print("Depth first traversal alternate from " + n + ": ");
		visited = new boolean[11];
		g.depthFirstTraversalAlt(n, visited);
		System.out.println();
		
		System.out.println("Transposed: " + g.transpose());
		System.out.println();
		
		int start = 7;
		int end = 8;
		System.out.println("Shortest path " + start + " to " + end + ": " + g.shortestPathUnweighted(start, end));
		System.out.println();

	}
} 
//This code is contributed by Aakash Hasija 
