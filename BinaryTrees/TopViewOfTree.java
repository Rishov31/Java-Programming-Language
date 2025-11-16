import java.util.*;
public class TopViewOfTree {
    static class Node {
        int data;
        Node left, right;
    
        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class Info {
        Node node;
        int hd;

        public Info(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public static void topView(Node root) {
        //Level Order Traversal -> for lvl order traversal we use Queue
        Queue<Info> q = new LinkedList<>(); //ekhon proteekk bar akta node er jonno duto information store korabo 
                                            //So we cann't write Queue<Node> bcz we store 1.node tar complete information 2. tar horizontal distance
        HashMap<Integer, Node> map = new HashMap<>(); //for store Node data & horizontal dist we make hashMap                                                       

        int min = 0, max = 0;
        q.add(new Info(root, 0));
        q.add(null); //this null node track where my single lvl end

        while(!q.isEmpty()) {
            Info curr = q.remove();
            if(curr == null) {//if my curr is a null node means hote pare amar lvl ses hoyeche ba amar puro loop e khatam ho geya haan
                if(q.isEmpty()) {
                    break;
                } else {// jodi empty na hoy tahole null ke re-insert kore debo 
                    q.add(null);
                }
            } else {
                if(!map.containsKey(curr.hd)) {//(containsKey check that one key is exist in a map or not) //if return true->exist in map; false -> not exist //(!map.containsKey) means key not not exist in my map means First time my hd is occuring
                    map.put(curr.hd, curr.node);//map er modhye key ar value add korlam                        
                }

                if(curr.node.left != null) {
                    q.add(new Info(curr.node.left, curr.hd-1));
                    min = Math.min(min, curr.hd-1);
                }
                if(curr.node.right != null) {
                    q.add(new Info(curr.node.right, curr.hd+1));
                    max = Math.max(max, curr.hd+1);
                }
            }
        }
//top view print ---
        for(int i=min; i<=max; i++) {
            System.out.print(map.get(i).data+" "); //map.get(i) is return a node ..so seta print korle adress print hobe..so '.data' likhte hobe
        }
        System.out.println();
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

        topView(root);
    }
}
