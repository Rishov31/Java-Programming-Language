public class DeleteANode {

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

    public static Node delete(Node root, int val) {
        //search the node
        if(root.data < val) {
            root.right = delete(root.right, val); //then delete from right subtree and after deleteing which tree comes store it in root.right
        }
        else if(root.data > val) {
            root.left = delete(root.left, val);
        } 
        else {
            //case 1- leaf node
            if(root.left == null && root.right == null) {
                return null;//parent ke null return kore diyechi
            }

            //case 2 - single child 
            if(root.left == null) { //if root.left is null means root.right is not null
                return root.right;
            }
            else if(root.right == null) {
                return root.left;
            }

            //case 3 - both children
            Node IS = findInorderSuccessor(root.right);//root.right because Is present in the left most node in the right subtree
            root.data = IS.data;
            root.right = delete(root.right, IS.data);//root.data te ager line e inorder successor er value store hoye giyechilo now here delete sei node theke IS er value ta 
                                            //root er right er value updated hoye root.right e store hoye jabe
        }
        return root;
    }

    public static Node findInorderSuccessor(Node root) {
        while(root.left != null) { //ekdom left e pouche jabo
            root = root.left;
        }
        return root;
    }
    public static void main(String[] args) {
        int values[] = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = insert(root, values[i]);
        }

        inorder(root);
        System.out.println();

        root = delete(root, 10);
        System.out.println();

        inorder(root);
    }
}
