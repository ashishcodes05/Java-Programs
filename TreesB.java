import java.util.*;
public class TreesB {
    static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }

    static int idx = -1;

    public static Node buildTree(int nodes[]) {
        idx++;
        if (nodes[idx] == -1) {
            return null;
        }

        Node newNode = new Node(nodes[idx]);
        newNode.left = buildTree(nodes);
        newNode.right = buildTree(nodes);

        return newNode;
    }

    public static void preOrder(Node root){
        if(root == null){
            return;
        }

        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void inOrder(Node root){
        if(root == null){
            return;
        }

        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);
    }

    public static void postOrder(Node root){
        if(root == null){
            return;
        }

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val + " ");
    }

    public static void preOrderTraversal(Node root){
        Stack<Node> s = new Stack<>();
        s.push(root);
        while(!s.isEmpty()){
            Node curr = s.pop();

            System.out.print(curr.val + " ");

            if(curr.right != null){
                s.push(curr.right);
            }

            if(curr.left != null){
                s.push(curr.left);
            }
        }
    }

    public static void inOrderTraversal(Node root){
        Stack<Node> s = new Stack<>();
        Node curr = root;
        while(curr != null || !s.isEmpty()){
            while(curr != null){
                s.push(curr);
                curr = curr.left;
            }

            curr = s.pop();
            System.out.print(curr.val + " ");

            curr = curr.right;
        }
    }

    public static void postOrderTraversal(Node root){
        Stack<Node> s1 = new Stack<>();
        Stack<Node> s2 = new Stack<>();

        s1.push(root);
        Node curr = null;
        while(!s1.isEmpty()){
            curr = s1.pop();
            s2.push(curr);
            if(curr.left != null){
                s1.push(curr.left);
            }

            if(curr.right != null){
                s1.push(curr.right);
            }
        }

        while(!s2.isEmpty()){
            System.out.print(s2.pop().val + " ");
        }

    }

    public static void levelOrderTraversal(Node root){
        Queue<Node> q = new LinkedList<>();
        boolean vis[] = new boolean[8];
        Node curr = null;
        q.add(root);
        while(!q.isEmpty()){
            curr = q.remove();
            if(!vis[curr.val]){
                System.out.print(curr.val + " ");
                vis[curr.val] = true;
                if(curr.left != null ){
                    q.add(curr.left);
                }

                if(curr.right != null){
                    q.add(curr.right);
                }
            }
        }
    }

    public static int totalNodes(Node root){
        if(root == null){
            return 0;
        }

        int left = totalNodes(root.left);
        int right = totalNodes(root.right);
        int nodes = left + right + 1;
        return nodes;
    }

    public static int height(Node root){
        if(root == null){
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);
        int height = Math.max(lh, rh) + 1;
        return height;
    }

    public static int sumNodes(Node root){
        if(root == null){
            return 0;
        }

        int leftSum = sumNodes(root.left);
        int rightSum = sumNodes(root.right);
        int sum = leftSum + rightSum + root.val;
        return sum;
    }

    static class Info{
        int ht;
        int diam;
        public Info(int ht, int diam){
            this.ht = ht;
            this.diam = diam;
        }
    }

    public static Info diameter(Node root){
        if(root == null){
            return new Info(0, 0);
        }

        Info left = diameter(root.left);
        Info right = diameter(root.right);
        int height = Math.max(left.ht, right.ht) + 1;
        int diameter = left.ht + right.ht + 1;
        return new Info(height, diameter);
    }

    public static boolean isIdentical(Node root, Node subroot){
        if(root == null && subroot == null){
            return true;
        } else if(root == null || subroot == null || root.val != subroot.val){
            return false;
        }

        if(!isIdentical(root.left, subroot.left)){
            return false;
        }

        if(!isIdentical(root.right, subroot.right)){
            return false;
        }

        return true;
    }

    public static boolean isSubTree(Node root, Node subroot){
        if(root == null){
            return false;
        }

        if(root.val == subroot.val){
            if(isIdentical(root, subroot)){
                return true;
            }
        }

        return isSubTree(root.left, subroot) || isSubTree(root.right, subroot);
    }

    static class TreeNode{
        Node node;
        int hd;
        public TreeNode(Node node, int hd){
            this.node = node;
            this.hd = hd;
        }
    }

    public static void topView(Node root){
        Queue<TreeNode> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();
        int min = 0;
        int max = 0;
        q.add(new TreeNode(root, 0));
        q.add(null);

        while(!q.isEmpty()){
            TreeNode curr = q.remove();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if(!map.containsKey(curr.hd)){
                    map.put(curr.hd, curr.node);
                }
    
                if(curr.node.left != null){
                    q.add(new TreeNode(curr.node.left, curr.hd - 1));
                    min = Math.min(min, curr.hd - 1);
                }
    
                if(curr.node.right != null){
                    q.add(new TreeNode(curr.node, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);
                }
            }

        }

        for(int i = min; i <= max; i++){
            System.out.print(map.get(i).val + " ");
        }
    }

    public static void kth_Level_Iterative(Node root, int k){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int level = 1;
        while(!q.isEmpty()){
            Node curr = q.remove();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                } else {
                    q.add(null);
                    level++;
                }
            } else {
                if(level == k){
                    System.out.print(curr.val + " ");
                }

                if(curr.left != null){
                    q.add(curr.left);
                }

                if(curr.right != null){
                    q.add(curr.right);
                }
            }
        }
    }

    public static void kth_Level(Node root, int k, int level){
        if(root == null){
            return;
        }

        if(level == k){
            System.out.print(root.val + " ");
        }

        kth_Level(root.left, k, level+1);
        kth_Level(root.right, k, level+1);
    }

    public static boolean getPath(Node root, int n, ArrayList<Node> path){
        if(root == null){
            return false;
        }

        path.add(root);
        if(root.val == n){
            return true;
        }

        boolean leftPath = getPath(root.left, n, path);
        boolean rightPath = getPath(root.right, n, path);

        if(leftPath || rightPath){
            return true;
        }

        path.remove(path.size()-1);
        return false;
    }

    public static int lowestCommonAncestor(Node root, int n1, int n2){  //Approach 1
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);
        
        int i = 0; 
        while(i < path1.size()){
            if(path1.get(i) != path2.get(i)){
                break;
            }
            i++;
        }

        return path1.get(i - 1).val;
    }

    public static Node LCA(Node root, int n1, int n2){
        if(root == null || root.val == n1 || root.val == n2){
            return root;
        }

        Node left = LCA(root.left, n1, n2);
        Node right = LCA(root.right, n1, n2);

        if(left == null && right == null){
            return null;
        }

        if(left == null){
            return right;
        }

        if(right == null){
            return left;
        }

        return root;
    }

    public static int getDist(Node root, int n){
        if(root == null){
            return -1;
        }

        if(root.val == n){
            return 0;
        }

        int left = getDist(root.left, n);
        int right = getDist(root.right, n);

        if(left == -1 && right == -1){
            return -1;
        } else if(left == -1){
            return right + 1;
        } else {
            return left + 1;
        }

    }

    public static int minDistanceBtwNodes(Node root, int n1, int n2){
        Node lca = LCA(root, n1, n2);

        int left = getDist(lca, n1);
        int right = getDist(lca, n2);

        return left + right;
    }

    public static int kthAncestor(Node root, int n, int k){
        if(root == null){
            return -1;
        }

        if(root.val == n){
            return 0;
        }

        int left = kthAncestor(root.left, n, k);
        int right = kthAncestor(root.right, n, k);

        if(left == -1 && right == -1){
            return -1;
        }

        int max = Math.max(left, right);
        if(max + 1 == k){
            System.out.print(root.val + " ");
        }

        return max + 1;
    }

    public static int sumTree(Node root){
        if(root == null){
            return 0;
        }

        int left = sumTree(root.left);
        int right = sumTree(root.right);
        int sum = left + right;
        int s = root.val + sum;
        root.val = sum;
        return s;
    }

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1,-1,3,6,-1,-1,7,-1,-1};

        Node root = buildTree(nodes);
        //System.out.println(minDistanceBtwNodes(root, 5, 6));
        sumTree(root);
        preOrder(root);
    }
}
