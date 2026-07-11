public class AVL {
    static class Node {
        int data;
        int height;
        Node left;
        Node right;
        public Node(int data){
            this.data = data;
            height = 1;
        }
    }

    public static int height(Node root){
        if(root == null){
            return 0;
        }

        return root.height;
    }

    //Right rotate subtree rooted with y

    public static Node rightRotate(Node y){ //LL Tree
        Node x = y.left;
        Node T2 = x.right;
        
        //Rotation using 3 Nodes
        x.right = y;
        y.left = T2;

        //Update the heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        //Return the new root
        return x;
    }

    //Left rotate subtree rooted with x
    public static Node leftRotate(Node x){ //RR Tree
        Node y = x.right;
        Node T2 = y.left;

        //Left Rotation using 3 Nodes
        y.left = x;
        x.right = T2;

        //Update the heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        //Return the new root
        return y;
    }

    public static int getBalance(Node root){
        if(root == null){
            return 0;
        }

        return height(root.left) - height(root.right);
    }

    public static Node insert(Node root, int key){
        if(root == null){
            return new Node(key);
        }

        if(key < root.data){
            root.left = insert(root.left, key);
        } else if(key > root.data){
            root.right = insert(root.right, key);
        } else {
            return root;
        }

        root.height = Math.max(height(root.left), height(root.right)) + 1;

        int bf = getBalance(root);

        if(bf > 1 && key < root.left.data){ // LL Rotation
            return rightRotate(root);
        } else if(bf < -1 && key > root.right.data){ // RR Rotation
            return leftRotate(root);
        } else if(bf > 1 && key > root.left.data){ // LR Rotation
            root.left = leftRotate(root.left);
            return rightRotate(root);
        } else if(bf < -1 && key < root.right.data){ // RL Rotation
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    public static void preOrder(Node root){
        if(root == null){
            return;
        }

        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    //Deletion in BST 

    public static Node getMin(Node root){
        Node curr = root;
        if(curr.left != null){
            curr = curr.left;
        }
        return curr;
    }

    public static Node delete(Node root, int key){
        if(root.data < key){
            root.right = delete(root.right, key);
        } else if(root.data > key){
            root.left = delete(root.left, key);
        } else {
            if(root.left == null && root.right == null){
                return null;
            } else if(root.left == null){
                return root.right;
            } else if(root.right == null){
                return root.left;
            } else {
                Node IOS = getMin(root.right);
                root.data = IOS.data;
                root.right = delete(root.right, IOS.data);
            }
        }

        //Update the height
        root.height = 1 + Math.max(height(root.left), height(root.right));

        int bf = getBalance(root);

        if(bf > 1 && getBalance(root.left) >= 0){
            return rightRotate(root);
        } else if(bf > 1 && getBalance(root.left) < 0){
            root.left = leftRotate(root.left);
            return rightRotate(root);
        } else if(bf < -1 && getBalance(root.right) <= 0){
            return leftRotate(root);
        } else if(bf < -1 && getBalance(root.right) > 0){
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    public static void main(String[] args) {
        Node root = null;
        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);
        delete(root, 30);

        preOrder(root);
    }
}
