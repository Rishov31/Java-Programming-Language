import java.util.*;

public class TopSortKahnsAlgo {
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

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    public static void calcIndeg(ArrayList<Edge> graph[], int indeg[]) { //sob node er khetree ei function ta indegree calculate kore debe
        for(int i=0; i<graph.length; i++) {
            int v = i;
            for(int j=0; j<graph[v].size(); j++) { //ami graph er sob edge bar kore tar destination e ++ korbo ..bcz dest er ja value indegree mane tar dike asche so tar value + 1 hobe
                Edge e = graph[v].get(j);
                indeg[e.dest]++;
            }
        }
    }
    public static void topSort(ArrayList<Edge> graph[]) {
        int indeg[] = new int[graph.length];
        calcIndeg(graph, indeg);
        Queue<Integer> q = new LinkedList<>();

        for(int i=0; i<indeg.length; i++) {
            if(indeg[i] == 0) {//firstly , we add those nodes whose indegree is 0.
                q.add(i); //FIFO -> jara first e dhukbe tara age print hobe
            }
        }

        //bfs
        while(!q.isEmpty()) { //jotokhon queue khali na hobe totokhon traversal korbo
            int curr = q.remove();
            System.out.print(curr+" "); //Print topological sort
        //ei curr er joto gulo neighbour ache tader indegree ke kordebo -1
            for(int i=0; i<graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);
                indeg[e.dest]--;
                if(indeg[e.dest] == 0) { //after '--' if my indegree is 0 then add it in queue 
                    q.add(e.dest);
                }
            }
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int V = 6;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);

        topSort(graph);
    }
}
 