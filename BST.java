//Name: Jian Acol
//PD: 6
//Description: Makes a BST using nodes, and has different functions that would keep the tree as a BST.

import java.util.ArrayList;

class BST {

    Node root;

    public BST() {
        root = null;
    }

    // Precondition: BST is initialized.
    // Postcondition: inserts the key into its correct position.
    private void insert(int key) {
        root = insertHelper(key, root);
    }

    // Precondition: node is the current subtree.
    // Postcondition: inserts the key in the correct position and returns the updated subtree.
    Node insertHelper(int key, Node node) {
        if (node == null) {
            return new Node(key);
        }
        if (key < node.key) {
            node.left = insertHelper(key, node.left);
        } else if (key > node.key) {
            node.right = insertHelper(key, node.right);
        }
        return node;
    }

    // Precondition: BST is initialized.
    // Postcondition: returns true if the key exists, otherwise returns false.
    boolean search(int key) {
        return searchHelper(key, root);
    }

    // Precondition: node is the current subtree.
    // Postcondition: returns true if the key is found, otherwise returns false.
    boolean searchHelper(int key, Node node) {
        if (node == null) {
            return false;
        } else if (node.key == key) {
            return true;
        } else if (node.key > key) {
            return searchHelper(key, node.left);
        } else {
            return searchHelper(key, node.right);
        }
    }

    // Precondition: BST is initialized.
    // Postcondition: returns the parent of the node containing key, or null if the key is the root or does not exist.
    Node findParent(int key, Node current) {
        if (current == null) {
            return null;
        } else if ((current.left != null && current.left.key == key)
                || (current.right != null && current.right.key == key)) {
            return current;
        } else if (key < current.key) {
            return findParent(key, current.left);
        } else {
            return findParent(key, current.right);
        }
    }

    // Precondition: BST is initialized.
    // Postcondition: removes the key if it exists and returns the removed key. If it does not exist, returns -1
    int remove(int key) {
        if (!search(key)) {
            return -1;
        }

        Node parent = findParent(key, root);
        Node current = root;

        if (parent != null) {
            if (parent.left != null && parent.left.key == key) {
                current = parent.left;
            } else {
                current = parent.right;
            }
        } // No children
        if (current.left == null && current.right == null) {
            if (parent == null) {
                root = null;
            } else if (parent.left == current) {
                parent.left = null;
            } else {
                parent.right = null;
            }
        } // One child
        else if (current.left == null || current.right == null) {
            Node child;

            if (current.left != null) {
                child = current.left;
            } else {
                child = current.right;
            }

            if (parent == null) {
                root = child;
            } else if (parent.left == current) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        } // Two children
        else {
            Node predecessor = findLargest(current.left);
            current.key = predecessor.key;
            current.left = removePredecessor(current.left, predecessor.key);
        }

        return key;
    }

    // Precondition: node is not null.
    // Postcondition: returns the largest node in the subtree.
    Node findLargest(Node node) {

        if (node.right == null) {
            return node;
        }

        return findLargest(node.right);
    }

    // Precondition: key is the predecessor we want to remove.
    // Postcondition: removes that node and returns the updated subtree.
    Node removePredecessor(Node node, int key) {

        if (node == null) {
            return null;
        }

        if (key < node.key) {
            node.left = removePredecessor(node.left, key);
        } else if (key > node.key) {
            node.right = removePredecessor(node.right, key);
        } else {
            return node.left;
        }

        return node;
    }

    // Precondition: BST is initialized.
    // Postcondition: returns a String with each tree level on a separate line.
    public String toString() {
        ArrayList<ArrayList<Integer>> levels = new ArrayList<ArrayList<Integer>>();
        toStringHelper(root, 0, levels);
        String result = "";

        for (int i = 0; i < levels.size(); i++) {
            for (int j = 0; j < levels.get(i).size(); j++) {
                result += levels.get(i).get(j);

                if (j < levels.get(i).size() - 1) {
                    result += ", ";
                }
            }
            result += "\n";
        }

        return result;
    }

    // Precondition: node is the current node and depth is its level.
    // Postcondition: adds each node's key to the correct level in the ArrayList.
    void toStringHelper(Node node, int depth, ArrayList<ArrayList<Integer>> ret) {
        if (node == null) {
            return;
        }

        if (depth == ret.size()) {
            ret.add(new ArrayList<Integer>());
        }

        ret.get(depth).add(node.key);

        toStringHelper(node.left, depth + 1, ret);
        toStringHelper(node.right, depth + 1, ret);
    }

    // Precondition: subRoot has a right child and prev is its parent, or null if subRoot is the root.
    // Postcondition: rotates the subtree left and reconnects it to its parent.
    private void rotateLeft(Node subRoot, Node prev) {
        Node newSubRoot = subRoot.right;

        subRoot.right = newSubRoot.left;
        newSubRoot.left = subRoot;

        if (prev == null) {
            root = newSubRoot;
        } else if (prev.left == subRoot) {
            prev.left = newSubRoot;
        } else {
            prev.right = newSubRoot;
        }
    }

    // Precondition: subRoot has a left child and prev is its parent, or null if subRoot is the root.
    // Postcondition: rotates the subtree right and reconnects it to its parent.
    private void rotateRight(Node subRoot, Node prev) {
        Node newSubRoot = subRoot.left;

        subRoot.left = newSubRoot.right;
        newSubRoot.right = subRoot;

        if (prev == null) {
            root = newSubRoot;
        } else if (prev.left == subRoot) {
            prev.left = newSubRoot;
        } else {
            prev.right = newSubRoot;
        }
    }

    // Precondition: node is the current node or null.
    // Postcondition: Returns an int that is the longest path of how many nodes there are in the tree including itself
    private int height(Node node){
        if (node == null){
            return 0;
        }

        int leftheight = height(node.left);
        int rightheight = height(node.right);

        return 1 + Math.max(leftheight, rightheight);
    }

    // Precondition: node is the current node or null.
    // Postcondition: Returns the 
    private int balance(Node node){
        if (node == null){
            return 0;
        }

        return height(node.left) - height(node.right);
    }

    private void checkBalance(Node node){
        if (balance(node) == 2){
            rotateRight(node, findParent(node.key, root));
        } else if (balance(node) == -2){
            rotateLeft();
        }
    }

    public boolean isBSTOrNot() {
        return isBSTOrNot(this.root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isBSTOrNot(Node root, int minValue, int maxValue) {
        // check for root is not null or not
        if (root == null) {
            return true;
        }
        // check for current node value with left node value and right node value and
        // recursively check for left sub tree and right sub tree
        if (root.key >= minValue && root.key <= maxValue && isBSTOrNot(root.left, minValue, root.key)
                && isBSTOrNot(root.right, root.key, maxValue)) {
            return true;
        }
        return false;
    }

    // please use the following pieces of code to display your tree in a more easy
    // to follow style (Note* you'll need to place the Trunk class in it's own file)
    public static void showTrunks(Trunk p) {
        if (p == null) {
            return;
        }

        showTrunks(p.prev);
        System.out.print(p.str);
    }

    public void printTree() {
        printTree(root, null, false);
    }

    private void printTree(Node root, Trunk prev, boolean isLeft) {
        if (root == null) {
            return;
        }

        String prev_str = "    ";
        Trunk trunk = new Trunk(prev, prev_str);

        printTree(root.right, trunk, true);

        if (prev == null) {
            trunk.str = "———";
        } else if (isLeft) {
            trunk.str = ".———";
            prev_str = "   |";
        } else {
            trunk.str = "`———";
            prev.str = prev_str;
        }

        showTrunks(trunk);
        System.out.println(" " + root.key);

        if (prev != null) {
            prev.str = prev_str;
        }
        trunk.str = "   |";

        printTree(root.left, trunk, false);
    }

    public static void main(String[] args) {

        BST test = new BST();
        System.out.println("Inserting:");
        test.insert(20);
        test.insert(10);
        test.insert(5);
        test.insert(0);
        test.insert(40);
        test.insert(35);
        test.insert(14);
        test.insert(8);
        test.insert(99);
        test.insert(26);
        test.insert(132);

        test.printTree();

        System.out.println("Searching:");
        System.out.println(test.search(8));
        System.out.println(test.search(6));

        System.out.println("Removing:");
        // No children
        System.out.println(test.remove(0));
        test.printTree();
        System.out.println(test.isBSTOrNot());
        // One child
        System.out.println(test.remove(5));
        test.printTree();
        System.out.println(test.isBSTOrNot());
        // Two children
        System.out.println(test.remove(20));
        System.out.println(test.isBSTOrNot());
        test.printTree();
        // Does not exist
        System.out.println(test.remove(500));
        test.printTree();
        System.out.println(test.isBSTOrNot());

        System.out.println("toString:");
        System.out.println(test.toString());

        System.out.println("LEFT ROTATION:");

        BST leftTest = new BST();

        leftTest.insert(30);
        leftTest.insert(20);
        leftTest.insert(50);
        leftTest.insert(40);
        leftTest.insert(60);

        leftTest.printTree();

        leftTest.rotateLeft(leftTest.root, null);

        System.out.println("After left rotation:");
        leftTest.printTree();
        System.out.println(leftTest.isBSTOrNot());

        System.out.println("RIGHT ROTATION:");

        BST rightTest = new BST();

        rightTest.insert(50);
        rightTest.insert(30);
        rightTest.insert(60);
        rightTest.insert(20);
        rightTest.insert(40);

        rightTest.printTree();

        rightTest.rotateRight(rightTest.root, null);

        System.out.println("After right rotation:");
        rightTest.printTree();
        System.out.println(rightTest.isBSTOrNot());

        System.out.println("Height and balance");
        BST balance = new BST();
        balance.insert(5);
        balance.insert(50);
        balance.insert(25);
        balance.insert(4);
        balance.printTree();
        System.out.println("Height: ");
        System.out.println(balance.height(balance.root));
        System.out.println("Balance: ");
        System.out.println(balance.balance(balance.root));

        BST test2 = new BST();
        test2.insert(41);
        test2.insert(67);
        test2.insert(5);
        test2.printTree();
        System.out.println("Height: ");
        System.out.println(test2.height(test2.root));
        System.out.println("Balance: ");
        System.out.println(test2.balance(test2.root));

    }

}