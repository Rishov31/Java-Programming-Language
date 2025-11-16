import java.util.*;

public class JobSequenceProb {
    static class Job { //bluprint of job( jobinfo ke job class er from e difine korlam)
        int deadline;
        int profit;
        int id; // 0(A), 1(B), .. 

        public Job(int i, int d, int p) {
            id = i;
            deadline = d;
            profit = p;
        }
    }
    public static void main(String[] args) {
        int jobsInfo[][] = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};

        ArrayList<Job> jobs = new ArrayList<>(); //joto gulo job er information ache toto size er ami object(Job type obj)
                                               // er array banalam 
        for(int i=0; i<jobsInfo.length; i++) {
            jobs.add(new Job(i, jobsInfo[i][0], jobsInfo[i][1]));
        }
        //sort in basis of profit ON A OBJECT...
        Collections.sort(jobs, (obj1, obj2) -> obj2.profit-obj1.profit); //descending order of profit; jodi ascending korte chai then obj1.profit-obj2.profit

        ArrayList<Integer> seq = new ArrayList<>();
        int time = 0;
        for(int i=0; i<jobs.size(); i++) {
            Job curr = jobs.get(i);
            if(curr.deadline > time) {
                seq.add(curr.id);
                time++;
            }
        }

        //print seq
        System.out.println("Max jobs = " + seq.size());
        for(int i=0; i<seq.size(); i++) {
            System.out.print(seq.get(i) + " ");
        }
        System.out.println();
    }                                           
}
 