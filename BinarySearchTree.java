class Node{
    int data;
    Node left;
    Node right;

    Node(int data){
        this.data = data;
        left = right = null;
    }
}

class BinarySearchTreeMethods{
    Node root = null;

    // Insert node in BST
    public Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (root.data > data) {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }

    // Inorder Traversal
    public void inOrder(Node root) {
        if (root == null) return;
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    // Preorder Traversal
    public void preOrder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    // Postorder Traversal
    public void postOrder(Node root) {
        if (root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    // Search a key
    public boolean search(Node root, int key) {
        if (root == null) return false;
        if (root.data == key) return true;

        return search(root.left, key) || search(root.right, key);
    }

    // Find minimum value in BST
    public int findMin(Node root){
        while (root.left != null) {
            root = root.left;
        }
        return root.data;
    }

    // Find maximum value in BST
    public int findMax(Node root){
        while (root.right != null) {
            root = root.right;
        }
        return root.data;
    }

    // Mirror the tree
    public Node mirror(Node root){
        if(root == null) return null;

        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        mirror(root.left);
        mirror(root.right);
        return root;
    }

    // Helper to get minimum value node in subtree
    public int minValue(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root.data;
    }

    // Delete a node by value
    public Node deleteByValue(Node root, int value){
        if(root == null){
            return null;
        }

        if(root.data < value){
            root.right = deleteByValue(root.right, value);
        }
        else if(root.data > value){
            root.left = deleteByValue(root.left, value);
        }
        else {
            // Case 1: No child
            if(root.left == null && root.right == null){
                return null;
            }
            // Case 2: One child
            if(root.left == null){
                return root.right;
            }
            if(root.right == null){
                return root.left;
            }
            // Case 3: Two children
            int min = minValue(root.right);
            root.data = min;
            root.right = deleteByValue(root.right, min);
        }

        return root;
    }
}

public class BinarySearchTree {
    public static void main(String[] args) {
        BinarySearchTreeMethods bst = new BinarySearchTreeMethods();

        bst.root = bst.insert(bst.root, 50);
        bst.root = bst.insert(bst.root, 30);
        bst.root = bst.insert(bst.root, 70);
        bst.root = bst.insert(bst.root, 20);
        bst.root = bst.insert(bst.root, 40);
        bst.root = bst.insert(bst.root, 60);
        bst.root = bst.insert(bst.root, 80);

        System.out.print("Inorder: ");
        bst.inOrder(bst.root);
        System.out.println();

        System.out.print("Preorder: ");
        bst.preOrder(bst.root);
        System.out.println();

        System.out.print("Postorder: ");
        bst.postOrder(bst.root);
        System.out.println();

        System.out.println("Searching 5: " + bst.search(bst.root, 5));
        System.out.println("Searching 10: " + bst.search(bst.root, 10));

        System.out.println("Minimum Value: " + bst.findMin(bst.root));
        System.out.println("Maximum Value: " + bst.findMax(bst.root));

        // DELETE BEFORE MIRROR
        bst.root = bst.deleteByValue(bst.root, 20);

        System.out.println("After deleting 20 (Inorder):");
        bst.inOrder(bst.root);
        System.out.println();

        bst.mirror(bst.root);
        System.out.println("Mirror Tree (Inorder):");
        bst.inOrder(bst.root);
        System.out.println();
    }
}
