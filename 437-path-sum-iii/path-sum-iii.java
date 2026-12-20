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
    int count=0;
    void recur(TreeNode root,long sum,int tar){
        if(root==null){
            return;
        }
        if(sum+root.val==tar){
            count++;
        }
        recur(root.left,root.val+sum,tar);
        recur(root.right,root.val+sum,tar);
    }
    public int pathSum(TreeNode root, int tar) {
        if(root==null){
            return 0;
        }
        Stack<TreeNode>st=new Stack();
        st.push(root);
        while(!st.empty()){
            TreeNode curr=st.pop();
            recur(curr,0,tar);
            if(curr.left!=null){
                st.push(curr.left);
            }
            if(curr.right!=null){
                st.push(curr.right);
            }
        }return count;
    }
}