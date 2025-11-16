import java.util.*;

public class DijkstraAlgo {
    static class Edge {
        int src;
        int dest;
        int wgt;

        public Edge(int s, int d, int wt) { //constructor
            this.src = s;
            this.dest = d;
            this.wgt = wt;
        }
    }

    static void createGraph(ArrayList<Edge> graph[]) {
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 3, 7));
        graph[1].add(new Edge(1, 2, 1));

        graph[2].add(new Edge(2, 4, 3));

        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 3, 2));
        graph[4].add(new Edge(4, 5, 5));

    }

    static class Pair implements Comparable<Pair> { //this pair class is used to store the pair of shortest path
        int n; //node n
        int path;

        public Pair(int n, int path) {
            this.n = n;
            this.path = path;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.path - p2.path;// path base sorting for my pairs ->ei line tar mane holo je path ta choto seta PQ te age asbe
        }
    }
    public static void dijksra(ArrayList<Edge> graph[], int src) {
        int dist[] = new int[graph.length]; //dist[i] -> dist from src to i
        //initialise all the nodes with infinity
        for(int i=0; i<graph.length; i++) {
            if(i != src) {
                dist[i] = Integer.MAX_VALUE; //+infinity
            }
        }

        boolean vis[] = new boolean[graph.length];

        //We make priority queue bcz amake sorboda shortest dist biyre ber korte hobe queue theke ar priority queue by default shortest dist ke sobar first e rakhe
        //So, ami je pair class banabo tate comparable interface use korbo and dist er basis e sort kore debo internally
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(src, 0));
        //loop
        while(!pq.isEmpty()) {
            Pair curr = pq.remove();//jeta amar shortest dist hobe seta pq theke beriye chole asbe
            if(!vis[curr.n]) {//if my current node is not visited
                vis[curr.n] = true;
                for(int i=0; i<graph[curr.n].size(); i++) {//for neighbours
                    Edge e = graph[curr.n].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wgt;

                    if(dist[u]+wt < dist[v]) {// then Update distance of src to v
                        dist[v] = dist[u] + wt;
                        pq.add(new Pair(v, dist[v]));//dist update kore abar sei pair ke push o korte hobe
                    }
                }
            }
        }

        //print all source to vertices shortest dist 
        for(int i=0; i<dist.length; i++) {
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int V = 6;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);

        int src = 0;
        dijksra(graph, src);
    }
}
