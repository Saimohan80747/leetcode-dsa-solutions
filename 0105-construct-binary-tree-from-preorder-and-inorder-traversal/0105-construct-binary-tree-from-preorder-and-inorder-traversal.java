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
    private int[] pre,in;
    private int n;
    private Map<Integer,Integer> map=new HashMap<>();
    TreeNode build(int l1,int r1,int l2,int r2){
        if(l1>r1 || l2>r2) return null;
        int idx=map.get(pre[l1]);
        TreeNode newnode=new TreeNode(pre[l1]);
        newnode.left=build(l1+1,l1+idx-l2,l2,idx-1);
        newnode.right=build(l1+idx-l2+1,r1,idx+1,r2);
        return newnode;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.pre=preorder;
        this.in=inorder;
        this.n=pre.length;
        for(int i=0;i<n;i++) map.put(in[i],i);
        return build(0,n-1,0,n-1);
    }
}