import java.util.*;

import javax.swing.tree.TreeNode;

public class workshop{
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

        if(root.val > val){
            root.left = buildBST(root.left, val);
        } else {
            root.right = buildBST(root.right, val);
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
    }

    public static boolean search(TreeNode root, int key){
        if(root == null) return false;

        if(root.val == key) return true;
        else if(root.val < key){
            return search(root.right, key);
        } else {
            return search(root.left, key);
        }
    }

    public static void main(String[] args) {
        int nodes[] = {5,1,3,4,2,7};
        TreeNode root = null;
        for(int i = 0; i < nodes.length; i++){
            root = buildBST(root, nodes[i]);
        }
        levelOrderTraversal(root);
        System.out.println(search(root, 10));
    }
}