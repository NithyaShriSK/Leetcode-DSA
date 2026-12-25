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
    int max=0;
    void recur(TreeNode root,boolean left,int depth){
        if(root==null)return;
        max=Math.max(max,depth);
        if(left){
            recur(root.right,false,1+depth);
            recur(root.left,true,1);
        }
        else{
            recur(root.left,true,1+depth);
            recur(root.right,false,1);
        }
    }
    public int longestZigZag(TreeNode root) {
        recur(root,true,0);
        return max;
    }
}