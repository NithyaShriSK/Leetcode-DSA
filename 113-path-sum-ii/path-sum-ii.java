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
    List<List<Integer>>res=new ArrayList();
    void recur(TreeNode root,int tar,int sum,List<Integer> li){
        if(root==null) return;
        sum+=root.val;
        li.add(root.val);
        if(root.left == null && root.right == null) {
            if(tar == sum) {
                res.add(new ArrayList<>(li));
            }
        }
        else{
        recur(root.left,tar,sum,li);
        recur(root.right,tar,sum,li);
        }
        li.remove(li.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        recur(root,targetSum,0,new ArrayList()); 
        return res;  
    }
}