//import java.util.*;

public class MinDistBtwNodes {
    static class Node {
        int data;
        Node left, right;
    
        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node lca2(Node root, int n1, int n2) {

        if(root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLca = lca2(root.left, n1, n2);
        Node rightLca = lca2(root.right, n1, n2);

        //leftLCA=value , rightLca = null
        if(rightLca == null) {
            return leftLca;
        }
        if(leftLca == null) {
            return rightLca;
        }

        return root;
    }

    public static int lcaDist(Node root, int n) { //root theke kono node er distance calculate korbo
        if(root == null) {
            return -1;
        }

        if(root.data == n) {
            return 0;
        }

        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if(leftDist == -1 && rightDist == -1) {
            return -1;
        } else if(leftDist == -1) { //jodi leftdist = -1 hoy mane right node theke pabo
            return rightDist+1;
        } else {//jodi rightdist = -1 hoy mane left node theke pabo
            return leftDist+1;
        }
    }
    public static int minDist(Node root, int n1, int n2) {
        //first find the lca of that nodes
        Node lca = lca2(root, n1, n2);
        //then find the dist from lca to that node 
        int dist1 = lcaDist(lca, n1); //lca theke n1 er dist
        int dist2 = lcaDist(lca, n2);

        return dist1 + dist2;
    }
    public static void main(String args[]) {
        /*
                1
               / \ 
              2   3
             / \ / \
            4  5 6  7
        */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        int n1 = 4, n2 = 6;
        System.out.println(minDist(root, n1, n2));
    }
}
