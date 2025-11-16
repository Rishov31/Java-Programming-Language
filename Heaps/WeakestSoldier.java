import java.util.*;

public class WeakestSoldier {
    static class Row implements Comparable<Row> {
        int soldiers;
        int idx;

        public Row(int soldiers, int idx) {
            this.soldiers = soldiers;
            this.idx = idx;
        }

        @Override
        public int compareTo(Row r2) {
            if(this.soldiers == r2.soldiers) { //when the count of soldiers are same then sort on the basis of index otherwise sort on the basis of soldiers
                return this.idx - r2.idx;
            } else {
                return this.soldiers - r2.soldiers;
            }
        }
    }

    public static void main(String[] args) {
        int army[][] = {{1, 0, 0, 0},
                        {1, 1, 1, 1},
                        {1, 0, 0, 0},
                        {1, 0, 0, 0}};

        int k=2;

        PriorityQueue<Row> pq = new PriorityQueue<>();

        for(int i=0; i<army.length; i++) {
            int count = 0;
            for(int j=0; j<army[0].length; j++) {
                count += army[i][j] == 1 ? 1 : 0; //if army[i][j] = 1 then add 1 otherwise 0
            }
            pq.add(new Row(count, i));
        }
    //PQ te weakest to strongest sorted obosthai ache ...now first duto ke show korbo
        for(int i=0; i<k; i++) {
            System.out.println("R"+pq.remove().idx);
        }
    }
}
