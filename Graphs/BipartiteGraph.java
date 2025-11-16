import java.util.*;

public class BipartiteGraph {
// GRAPH COLORING TO FIND THE GRAPH IS BIPARTITE OR NOT
    static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) { //constructor
            this.src = s;
            this.dest = d;
        }
    }
    static void createGraph(ArrayList<Edge> graph[]) { //O(V+E)
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1 ));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0 ));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 3));
    }

    public static boolean isBipartite(ArrayList<Edge>[] graph) {
        int col[] = new int[graph.length];
        for(int i=0; i<col.length; i++) {
            col[i] = -1;// No colour
        }

        Queue<Integer> q = new LinkedList<>();//for performing bfs

        for(int i=0; i<graph.length; i++) { //this outer 'for' loop is for ->if there is multiple graph(non-connected) present -> for checking all the graph (by applying bfs for all all component) return true(means bipartite)
            if(col[i] == -1) { //When kono vertex er color assign hoyni then perform BFS
                q.add(i);
                col[i] = 0;//yellow
                while(!q.isEmpty()) {
                    int curr = q.remove();
                    for(int j=0; j<graph[curr].size(); j++) {//For checking it's neighbour
                        Edge e = graph[curr].get(j); //e.dest
                        //performing 3 steps
                        if(col[e.dest] == -1) { // Case-3 : neighbour-> no colr exist
                            int nextCol = col[curr] == 0 ? 1 : 0; //if current node er color '0' then next color(neighbour) should be '1' otherwise '0'
                            col[e.dest] = nextCol;
                            q.add(e.dest);
                        } else if(col[e.dest] == col[curr]) { // case 1: neighbour-> same colr exist
                            return false; //Not Bipartite
                        }
                    }
                }
            }
        }
        return true;
    }
    // If Graph doesn't have cycle ->it must be BIPARTITE
    public static void main(String args[]) {
         int V=5;
         ArrayList<Edge> graph[] = new ArrayList[V];
         createGraph(graph);
         System.out.println(isBipartite(graph)); // -> False
    }
}
