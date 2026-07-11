import java.util.*;
public class BST {
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        public TreeNode(int val){
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }
    public static TreeNode buildBST(TreeNode root, int val){
        if(root == null){
            root = new TreeNode(val);
            return root;
        }

        if(root.val < val){
            root.right = buildBST(root.right, val);
        } else {
            root.left = buildBST(root.left, val);
        }

        return root;
    }

    public static void levelOrderTraversal(TreeNode root){
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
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
                System.out.print(curr.val + " ");

                if(curr.left != null){
                    q.add(curr.left);
                }

                if(curr.right != null){
                    q.add(curr.right);
                }
            }
        }

        System.out.println();
    }

    public static boolean search(TreeNode root, int key){
        if(root == null){
            return false;
        }

        if(root.val == key){
            return true;
        } else if(root.val < key){
            return search(root.right, key);
        } else {
            return search(root.left, key);
        }
    }

    public static TreeNode InOrderSuccessor(TreeNode root){
        while(root.left != null){
            root = root.left;
        }

        return root;
    }

    public static TreeNode delete(TreeNode root, int val){
        if(root.val < val){
            root.right = delete(root.right, val);
        } else if(root.val > val){
            root.left = delete(root.left, val);
        } else {
            if(root.left == null && root.right == null){
                return null;
            } else if(root.left == null){
                return root.right;
            } else if(root.right == null){
                return root.left;
            } else {
                TreeNode IOS = InOrderSuccessor(root.right);
                root.val = IOS.val;
                root.right = delete(root.right, IOS.val);
            }
        }
        return root;
    }

    public static void printInRange(TreeNode root, int k1, int k2){
        if(root == null){
            return;
        }
        printInRange(root.left, k1, k2);
        if(root.val >= k1 && root.val <= k2){
            System.out.print(root.val + " ");
        }
        printInRange(root.right, k1, k2);
    }

    public static void printPath(ArrayList<Integer> path){
        for(int i = 0; i < path.size(); i++){
            System.out.print(path.get(i) + " ");
        }
        System.out.println();
    }

    public static void printLeafToPath(TreeNode root, ArrayList<Integer> path){
        if(root == null){
            return;
        }

        path.add(root.val);
        if(root.left == null && root.right == null){
            printPath(path);
        }

        printLeafToPath(root.left, path);
        printLeafToPath(root.right, path);

        path.remove(path.size()-1);
    }

    public static boolean isBST(TreeNode root, TreeNode min, TreeNode max){ //Check if maxValue in leftTree > node && minvalue in right < node
        if(root == null){
            return true;
        }

        if(min != null && min.val >= root.val){
            return false;
        }

        if(max != null && max.val <= root.val){
            return false;
        }

        return isBST(root.left, min, root) && isBST(root.right, root, max);
    }

    public static TreeNode mirrorBST(TreeNode root){
        if(root == null){
            return null;
        }
        
        TreeNode left = mirrorBST(root.right); //Store in variables first always....
        TreeNode right = mirrorBST(root.left);
        root.left = left;
        root.right = right;

        return root;
    }

    public static TreeNode createBST(int arr[], int si, int ei){
        if(si > ei){
            return null;
        }
        int mid = si + (ei - si)/2;
        TreeNode newNode = new TreeNode(arr[mid]);
        newNode.left = createBST(arr, si, mid - 1);
        newNode.right = createBST(arr, mid + 1, ei);
        return newNode;
    }

    public static void main(String[] args) {
        int nodes[] = {5,1,3,4,2,7};
        TreeNode root = null;
        int arr[] = {1,2,3,4,5,6,7};
        for(int i = 0; i < nodes.length; i++){
            root = buildBST(root, nodes[i]);
        }
        TreeNode root2 = createBST(arr, 0, arr.length - 1);
        levelOrderTraversal(root2);
    }
}
