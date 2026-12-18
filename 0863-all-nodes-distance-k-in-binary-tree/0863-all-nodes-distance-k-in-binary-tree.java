/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    List<Integer> ans=new ArrayList<>();
    void dfs(TreeNode root,int n){
        if(root==null) return;
        if(n==0){
            ans.add(root.val);
            return;
        }
        dfs(root.left,n-1);
        dfs(root.right,n-1);
    }
    int dfs1(TreeNode root,TreeNode target,int k){
        if(root==null) return -1;
        if(root==target) return 0; 
        int l=dfs1(root.left,target,k);
        if(l>=k) return -1;
        if(l==k-1){
            ans.add(root.val);
            return -1;
        }
        if(l!=-1){
            dfs(root.right,k-l-2);
            return l+1;
        }
        int r=dfs1(root.right,target,k);
        if(r>=k) return -1;
        if(r==k-1){
            ans.add(root.val);
            return -1;
        }
        if(r!=-1){
            dfs(root.left,k-r-2);
            return r+1;
        }
        return -1;
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
       dfs(target,k);
       if(k==0) return ans;
       dfs1(root,target,k);
       return ans;
    }
}