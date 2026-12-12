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
    int diameter=0;

    public int diameterOfBinaryTree(TreeNode root) {
        diameter(root);
        return diameter;
    }

    public void diameter(TreeNode node){
        if(node == null){
            return;
        }

        diameter = Math.max(diameter,depth(node.left)+depth(node.right));

        diameter(node.left);
        diameter(node.right);
    }

    public int depth(TreeNode node){
        if(node==null){
            return 0;
        }

        return 1+Math.max(depth(node.left),depth(node.right));
    }
}
