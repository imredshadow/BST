class BST {

    public BST()
    {
         root = null;
    }

   

    void insert(int key){
        if (key < root){
            if (root.left == null){
                root.left = key;
            } else {
                insert(root.left);
            }
        }
    }

    int insertHelper(int key, Node node){
        
    }

    // boolean search(int key){

    // }

    int remove(int key){
        //empty
        if (root == null){
            return;
        }
        //root
        if (root == key){
            
        }
    }

    // public String toString(){
        
    // }

}