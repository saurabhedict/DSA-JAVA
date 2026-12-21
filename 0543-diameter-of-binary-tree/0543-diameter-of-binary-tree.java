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
//  */


// class Solution {
//     public int level(TreeNode root){
//         if(root == null) return 0;
//         int lefetLevel = level(root.left);
//         int rightLevel = level(root.right);
//         return 1 + Math.max(lefetLevel, rightLevel);
//     }
//     public int diameterOfBinaryTree(TreeNode root) {
//         int myDia = level(root.left) + level(root.right);
//         return myDia;
//     }
// }



// class Solution {
//     public int level(TreeNode root){
//         if(root == null) return 0;
//         int lefetLevel = level(root.left);
//         int rightLevel = level(root.right);
//         return 1 + Math.max(lefetLevel, rightLevel);
//     }
//     public int diameterOfBinaryTree(TreeNode root) {
//         if(root == null) return 0;
//         int myDia = level(root.left) + level(root.right);
//         int rightDia = diameterOfBinaryTree(root.left);
//         int leftDia = diameterOfBinaryTree(root.right);
//         return Math.max(myDia, Math.max(rightDia, leftDia));
//     }
// }


// class Solution {
//     public int level(TreeNode root){
//         if(root == null) return 0;
//         int lefetLevel = level(root.left);
//         int rightLevel = level(root.right);
//         return 1 + Math.max(lefetLevel, rightLevel);
//     }
//     public int diameterOfBinaryTree(TreeNode root) {
//         if(root == null) return 0;
//         int myDia = level(root.left) + level(root.right);
//         int rightDia = diameterOfBinaryTree(root.left);
//         int leftDia = diameterOfBinaryTree(root.right);
//         return Math.max(myDia, Math.max(rightDia, leftDia));
//     }
// }




class Solution {
    public int level(TreeNode root){
        if(root == null) return 0;
        int lefetLevel = level(root.left);
        int rightLevel = level(root.right);
        return 1 + Math.max(lefetLevel, rightLevel);
    }
    public int diameter(TreeNode root) {
        if(root == null) return 0;
        int myDia = level(root.left) + level(root.right);
        int rightDia = diameter(root.left);
        int leftDia = diameter(root.right);
        return Math.max(myDia, Math.max(rightDia, leftDia));
    }
    public int diameterOfBinaryTree(TreeNode root) {
        return diameter(root);
    }
}