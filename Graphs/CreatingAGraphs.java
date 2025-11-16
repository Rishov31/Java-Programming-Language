import java.util.*;
public class CreatingAGraphs {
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
    public static void main(String[] args) {
        int V = 5; // toatal vertices
        //int arr[] = new int[]; //this os a normal array
        ArrayList<Edge>[] graph = new ArrayList[V]; // This is my Array of arraylist ->name of the array is graph of size v of type arrayList
                                                    //ArrayList<Edge>[] is an array of lists of edges.

        //making the arrayList from null to empty arrayList
        for(int i=0; i<V; i++) {
            graph[i] = new ArrayList<>(); //ith inedx means ami i wala vertex e giye akta notin array list create korbo jekhane amra edges ke store korabo
        }

        //0 -vertex
        graph[0].add(new Edge(0, 1, 5));

        //1 vertex
        graph[1].add(new Edge(1, 0, 5));
        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 3));

        //2 vertex
        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
        graph[2].add(new Edge(2, 4, 4));

        //3 vertex
        graph[3].add(new Edge(3, 1, 3));
        graph[3].add(new Edge(3, 2, 1));

        //4 vertex
        graph[4].add(new Edge(4, 2, 2));

        //to print the 2's neighbour
        for(int i=0; i<graph[2].size(); i++) {//graph array 2nd index er je arrayList ache tar size obdhi loop cholbe
            Edge e = graph[2].get(i); //find the edge information ->src, dest, wt
            System.out.println(e.dest);
        }
    }
}
