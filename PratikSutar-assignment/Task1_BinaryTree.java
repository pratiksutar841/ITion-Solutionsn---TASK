// Task1_BinaryTree.java
class Node {
    int data;
    Node left;
    Node right;
    
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class Task1_BinaryTree {

    /**
     * Recursive method to print all nodes at distance k from the given node.
     * Approach:
     * - If the root is null or k is less than 0, we simply return.
     * - If k is 0, it means we have reached the desired distance, so we print the node's data.
     * - If k is greater than 0, we recursively call the method for the left and right children,
     *   decrementing the distance k by 1 at each step.
     */
    public static void printNodesAtDistanceK(Node root, int k) {
        // Base case: If tree is empty or k is negative
        if (root == null || k < 0) {
            return;
        }
        
        // If we reach the desired distance k, print the node
        if (k == 0) {
            System.out.print(root.data + " ");
            return;
        }
        
        // Recursively look into left and right subtrees with decremented k
        printNodesAtDistanceK(root.left, k - 1);
        printNodesAtDistanceK(root.right, k - 1);
    }

    public static void main(String[] args) {
        /*
         * Constructing the following binary tree:
         *          1
         *        /   \
         *       2     3
         *      / \   /
         *     4   5 8
         */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(8);

        int k = 2;
        System.out.println("Task 1: Binary Tree Nodes at Distance K");
        System.out.print("Nodes at distance " + k + " from root are: ");
        printNodesAtDistanceK(root, k);
        System.out.println("\n");
    }
}
