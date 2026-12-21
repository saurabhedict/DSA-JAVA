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
    public int level(TreeNode root){
        if(root == null) return 0;
        int leftLevel = level(root.left);
        int rightLevel = level(root.right);
        return 1 + Math.max(leftLevel, rightLevel);
    }
    public boolean Balanced(TreeNode root){
        if(root == null) return true;
        int lefetLevel = level(root.left);
        int rightLevel = level(root.right);
        if(Math.abs(lefetLevel - rightLevel) <= 1) return true;
        else return false;
    }
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;
        return Balanced(root) && isBalanced(root.left) && isBalanced(root.right);
    }
}