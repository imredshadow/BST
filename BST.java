class BST {

    Node root;

    public BST() {
        root = null;
    }

    private void insert(int key) {
        root = insertHelper(key, root);
    }

    Node insertHelper(int key, Node node) {
        if (node == null) {
            return new Node(key);
        }
        if (key < node.key) {
            if (node.left == null) {
                node.left = new Node(key);
            } else {
                insertHelper(key, node.left);
            }
        } else if (key > node.key) {
            if (node.right == null) {
                node.right = new Node(key);
            } else {
                insertHelper(key, node.right);
            }
        }

        return node;
    }

    boolean search(int key) {
        return searchHelper(key, root);
    }

    Boolean searchHelper(int key, Node node) {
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

    int remove(int key) {
        if (!search(key)){
            return -1;
        }

        Node parent = findParent(key, root);
        Node current = root;

        if (parent != null){
            if (parent.left != null && parent.left.key == key){
                current = parent.left;
            } else {
                current = parent.right;
            }
        }

        //no child
        if (current.left == null && current.right == null){
            if (parent == null){
                root = null;
            } else if (parent.left == current) {
                parent.left = null;
            } else {
                parent.right = null;
            }
        } //one child
        else if (current.left == null || current.right == null){
            Node child;

            if (current.left != null){
                child = current.left;
            } else {
                child = current.right;
            }

            if (parent == null){
                root = child;
            } else if (parent.left == current){
                parent.left = child;
            } else {
                parent.right = child;
            }
        }
    }

    // public String toString(){

    // }

    // string toStringHelper(Node node, int depth, ArrayList<ArrayList<Integer>>
    // ret){

    // }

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

        System.out.println(test.search(8));
        System.out.println(test.search(6));
    }

}