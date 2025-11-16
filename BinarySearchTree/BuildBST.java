public class BuildBST {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data) { //Constructor
            this.data = data;
        }
    }    

    public static Node insert(Node root, int val) { // This func Amader BST er modhye node ke insert korbe ar return ak node type 
        if(root == null){         //er value korbe which is nothing but root 
            root = new Node(val);
            return root;
        }         
        
        if(root.data > val) {
            //insert in left subtree
            root.left = insert(root.left, val);//root.left means root er left e giye store hoye jabe
        } else {
            //right subtree
            root.right = insert(root.right, val); //root.right means root er right subtree te giye store hoye jabe 
        }
        return root;
    }

    public static void inorder(Node root) {
        if(root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void main(String[] args) {
        int values[] = {5, 1, 3, 4, 2, 7};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = insert(root, values[i]);
        }
        //for checkingour tree is bst 
        inorder(root);
    }
}
