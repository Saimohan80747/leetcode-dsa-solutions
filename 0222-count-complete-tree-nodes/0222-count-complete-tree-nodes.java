/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int getLeft(TreeNode root){
        if(root==null) return 0;
        return getLeft(root.left)+1;
    }
    int getRight(TreeNode root){
        if(root==null) return 0;
        return getRight(root.right)+1;
    }
    public int countNodes(TreeNode root) {
        if(root==null) return 0;
        int lh=getLeft(root);
        int rh=getRight(root);
        if(lh==rh) return (int)Math.pow(2,lh)-1;
        return countNodes(root.left)+countNodes(root.right)+1;
    }
}