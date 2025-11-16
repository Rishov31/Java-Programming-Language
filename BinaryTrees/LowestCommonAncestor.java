import java.util.*;

public class LowestCommonAncestor {
    static class Node {
        int data;
        Node left, right;
    
        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static boolean getPath(Node root, int n, ArrayList<Node> path) {//jis bhi node tak ka hum path ko store karna cha rehe haan wo node konsa subtree ke andar exist karta hann
        if(root == null) {
            return false;
        }
        path.add(root);

        if(root.data == n) { //jodi root er data tai node hoy then sekhan thekei return true kore debo ar left ba right check korar dorkar nei
            return true;
        }

       boolean foundLeft = getPath(root.left, n, path);//call for left path and right path
       boolean foundRight = getPath(root.right, n, path);

       if(foundLeft || foundRight) { //jodi left ba right subtree te peye jai then we return true...
        return true;
       }

       path.remove(path.size()-1);//if node is not found in left subtree or right subtree then remove this root
                                //mane last e path e jeta add hoye chilo seta leftsubtree teo nei abr right subtree teo nei tai last er take remove kore dichii     
       return false;
    }

    public static Node lca(Node root, int n1, int n2) { // O(n)
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);// root se lekar n1 ka path store kore nebe path1 e
        getPath(root, n2, path2);//same 

        //last common ancestor
        int i=0;
        for(i=0; i<path1.size() && i<path2.size(); i++) {
            if(path1.get(i) != path2.get(i)) { //for loop totokhon cholbe jotokhon equal value pete thakbo...jokhon e unequal value pabo tokhon break kore jabo 
                break;                  // ar rokhon i ta unequal value er upor thakbe
            }
        }
        //last equal node -> i-1th
        Node lca = path1.get(i-1);
        return lca;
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

        int n1 = 4, n2 = 5;
        System.out.println(lca(root, n1, n2).data);//lca er return type holo Node ..but we want to print the data of that node
    }
}
