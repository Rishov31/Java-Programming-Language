import java.util.*; // this is for level order Traversal

public class BuildBinaryTrees { // O(n)
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {//Constructor
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;// we take it static because har recursion me idx update ho...

        public static Node buildTree(int nodes[]) { // it returns a Node
            idx++;
            if(nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes); //Recursively call buildTree for left subtree ->'=' ta jorar kaj korche
            newNode.right = buildTree(nodes);

            return newNode;
        }

        public static void preorder(Node root) { // O(n)
            if(root == null) {
                return;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }

        public static void inorder(Node root) {
            if(root == null) {
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }

        public static void postorder(Node root) {
            if(root == null) {
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+" ");
        }

        //Level order Traversal
        public static void levelOrder(Node root) {
            if(root == null) {
                return;
            }

            Queue<Node> q = new LinkedList<>();//Queue<Node> -> bcz queue te amader node store korate hobe
            q.add(root);//root to print kortei hobe
            q.add(null);//this will show next line

            while(!q.isEmpty()) {
                Node currNode = q.remove();// current node biyre chole asbe
                if(currNode == null) {//if next line print next line
                    System.out.println();
                    if(q.isEmpty()) {//jodi khali hoye jai
                        break;
                    } else { // jodi khali na thake then abar null ke dhukiye debo bcz agle lvl me bhi next line print kar seke
                        q.add(null);//null beronor somoy arekta null ke dhukiye jachee 
                    }
                } else { //jodi null na hoy
                    System.out.print(currNode.data+" ");
                    if(currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if(currNode.right != null) {
                        q.add(currNode.right);
                    }
                }
            }
        }
    }


    /*Striver - Level order triversal -  */
    /*
    import java.util.*;
    class Solution {
        public List<List<Integer>> levelOrder(TreeNode root) { 
            List<List<Integer>> ans = new ArrayList<>(); // Create a list of lists to store levels
            if (root == null) {
                return ans; // If the tree is empty, return an empty list
            }

            // Create a queue to store nodes for level-order traversal
            Queue<TreeNode> q = new LinkedList<>();
            
            q.add(root); // Push the root node to the queue

            while (!q.isEmpty()) {
                // Get the size of the current level
                int size = q.size();
                // Create a list to store
                // nodes at the current level
                List<Integer> level = new ArrayList<>();

                for (int i = 0; i < size; i++) {
                    // Get the front node in the queue
                    TreeNode node = q.poll();
                    // Store the node value
                    // in the current level list
                    level.add(node.val);

                    // Enqueue the child nodes if they exist
                    if (node.left != null) {
                        q.add(node.left);
                    }
                    if (node.right != null) {
                        q.add(node.right);
                    }
                }
                // Store the current level
                // in the answer list
                ans.add(level);
            }
            // Return the level-order
            // traversal of the tree
            return ans;
        }
    }

     */

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};//preorder sequence 
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        //System.out.println(root.data);

        //tree.preorder(root);
        //tree.inorder(root);
        //tree.postorder(root);
        tree.levelOrder(root);
    }
}
