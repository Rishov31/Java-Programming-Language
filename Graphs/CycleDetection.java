import java.util.*;

public class CycleDetection {
    static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) { //constructor
            this.src = s;
            this.dest = d;
        }
    }
    static void createGraph(ArrayList<Edge> graph[]) {
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 0));
    }

    public static boolean isCyle(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];

        for(int i=0; i<graph.length; i++) {//check all dis connected graph that for any graph cycle exist or not
            if(!vis[i]) {
                if(isCycleUtil(graph, i, vis, stack)) {//if isCycleUtil return true then I return true
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCycleUtil(ArrayList<Edge>[] graph, int curr, boolean vis[], boolean stack[]) { //it perform the modified bfs
        vis[curr] = true;
        stack[curr] = true;//it's means abhi jo recursion wala stack chal raha haan uske andar mera current node haan

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(stack[e.dest]) { //it's check abhi jo mera recursion wala stack chal raha haan usme neighbour already exist karta haan so, cycle present
                return true;
            }
            if(!vis[e.dest] && isCycleUtil(graph, e.dest, vis, stack)) {//if mera node of neighbour unvisited(means false) then call isCycleUtil() and eta true return korle tobei ami true return korbo
                return true;
            }
        }

        stack[curr] = false;//cycle na pele false return korar age stack theke node take remove kore debo means return false
        return false;
    }

    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        System.out.println(isCyle(graph));
    }
}

