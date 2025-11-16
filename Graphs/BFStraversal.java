import java.util.*;

public class BFStraversal {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) { //constructor
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }
    static void createGraph(ArrayList<Edge> graph[]) { //O(V+E)
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        //1 vertex
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        //2 vertex
        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        //3 vertex
        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        //4 vertex
        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        //5 vertex
        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        //6 vertex
        graph[6].add(new Edge(6, 5, 1));
    }

    public static void bfs(ArrayList<Edge>[] graph) { //T.C = O(n) = O(V+E)-> for bfs by adjacency list & 
                                                        // O(n^2) -> when we do it by adjaceny matrix.
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[graph.length];
        q.add(0); //source = 0

        while(!q.isEmpty()) {
            int curr = q.remove();

            if(!vis[curr]) { //then visit curr
            //3 stps -> 1.print 2.visted=true 3.all neighbours of that node ke add in queue

                System.out.print(curr+" ");

                vis[curr] = true;

                for(int i=0; i<graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i); //information of all edges of curr
                    q.add(e.dest); //edge er destination = neighbour of that node
                } 
            }
        }
    }
    public static void main(String[] args) {
        int V = 7; // toatal vertices
        ArrayList<Edge>[] graph = new ArrayList[V]; // This is my Array of arraylist 
        createGraph(graph);
        bfs(graph);
    }
}

