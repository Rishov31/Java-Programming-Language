import java.util.*;
class BuildBT {
    public BinaryTree() {

    }

    private static class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value =value;
        }
    }
    private Node root;

    //insert elements
    public void populate(Scanner sc) {
        System.out.println("Enter the root node value:");
        int value = sc.nextInt();
        root = new Node(value);
        populate(sc, root);//helper func
    }

    private void populate(Scanner sc, Node node) {
        System.out.println("Do you want to enter left of "+ node.value);
        boolean left = sc.nextBoolean();
        if(left) {//if left is true
            System.out.println("Enter the value of the left of "+node.value);
            int value = sc.nextInt();
            node.left = new Node(value);
            populate(sc,node.left);//call recursively 
        }

        System.out.println("Do you want to enter right of "+ node.value);
        boolean right = sc.nextBoolean();
        if(right) {//if right is true
            System.out.println("Enter the value of the right of "+node.value);
            int value = sc.nextInt();
            node.right = new Node(value);
            populate(sc,node.right);//call recursively 
        }
    }

    public void display() {
        display(root, "");//"" this indentation is for create space
    }
    private display(Node node, string indent) {
        if(node != null) {
            return;
        }
        System.out.println(indent + node.value);
    }
}
