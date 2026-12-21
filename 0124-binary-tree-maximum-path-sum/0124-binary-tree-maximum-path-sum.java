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
    int maxSum;
    public int lineSum(TreeNode root){
        if(root == null) return 0;
        int rootVal = root.val;
        int leftVal = lineSum(root.left);
        int rightVal = lineSum(root.right);

        int rootBest = rootVal;
        int oneIsBest =rootVal + Math.max(leftVal, rightVal);
        int combinationOfThree = rootVal + leftVal + rightVal;
        maxSum = Math.max(maxSum, Math.max(rootBest, Math.max(oneIsBest, combinationOfThree)));
        return Math.max(rootBest, oneIsBest);
    }
    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        lineSum(root);
        return maxSum;
    }
}