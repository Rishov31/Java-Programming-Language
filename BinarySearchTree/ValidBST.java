public class ValidBST {
    
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data) { //Constructor
            this.data = data;
        }
    }    

    public static void inorder(Node root) {
        if(root == null) { 
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    public static Node insert(Node root, int val) { // This func Amader BST er modhye node ke insert korbe ar return ak node type 
        if(root == null){         //er value korbe which is nothing but root 
            root = new Node(val);
            return root;
        }         
        
        if(root.data > val) {
            //insert in left subtree
            root.left = insert(root.left, val);   
        } else {
            //right subtree
            root.right = insert(root.right, val);
        }
        return root;
    }

    public static boolean isValidBST(Node root, Node min, Node max){
        if(root == null) { //means root e nei mane null then it is a valid bst
            return true;
        }

        if(min != null && root.data <= min.data) {
            return false;
        }

        else if(max != null && root.data >= max.data) {
            return false;
        }

        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }

    public static void main(String[] args) {
        int values[] = {8, 5, 3, 6, 10, 11, 14};//->valid
        //int values[] = {1, 1, 1};// -> Not valid
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = insert(root, values[i]);
        }

        inorder(root);
        System.out.println();

        if(isValidBST(root, null, null)) {
            System.out.println("Valid");
        } else {
            System.out.println("Not Valid");
        }

    }
}
