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
    public boolean isValidBST(TreeNode root) {
       return validNode(root,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }

    public boolean validNode(TreeNode root, int minVal,int maxVal){
        if(root==null){
            return true;
        }

        if(root.val<=minVal || root.val>=maxVal){
            return false;
        }

        return validNode(root.left,minVal,root.val) && validNode(root.right,root.val,maxVal);
    }
}
