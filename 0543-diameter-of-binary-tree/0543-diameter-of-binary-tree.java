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




// class Solution {
//     public int level(TreeNode root, HashMap<TreeNode,Integer> map){
//         if(root == null) return 0;
//         if(map.containsKey(root)) return map.get(root);
//         int lefetLevel = level(root.left, map);
//         int rightLevel = level(root.right, map);
//         int myLevel = 1 + Math.max(lefetLevel, rightLevel);
//         map.put(root, myLevel);
//         return map.get(root);
//     }
//     public int diameter(TreeNode root, HashMap<TreeNode,Integer> map) {
//         if(root == null) return 0;
//         int myDia = level(root.left, map) + level(root.right, map);
//         int rightDia = diameter(root.left, map);
//         int leftDia = diameter(root.right, map);
//         return Math.max(myDia, Math.max(rightDia, leftDia));
//     }
//     public int diameterOfBinaryTree(TreeNode root) {
//         HashMap<TreeNode,Integer> map = new HashMap<>();
//         return diameter(root, map);
//     }
// }



// class Solution {
//     int maxDia;
//     public int level(TreeNode root){
//         if(root == null) return 0;
//         int lefetLevel = level(root.left);
//         int rightLevel = level(root.right);
//         int myDia = lefetLevel + rightLevel;
//         maxDia = Math.max(myDia, maxDia);
//         int myLevel = 1 + Math.max(lefetLevel, rightLevel);
//         return myLevel;
//     }
//     public int diameterOfBinaryTree(TreeNode root) {
//         maxDia = 0;
//         level(root);
//         return maxDia;
//     }
// }





class Solution {
    public int level(TreeNode root, int[] arr){
        if(root == null) return 0;
        int lefetLevel = level(root.left, arr);
        int rightLevel = level(root.right, arr);
        int myDia = lefetLevel + rightLevel;//particular root's gets stored
        arr[0] = Math.max(myDia, arr[0]); //then i compared with previous roots Diameter and store the max. one
        int myLevel = 1 + Math.max(lefetLevel, rightLevel);
        return myLevel;
    }
    public int diameterOfBinaryTree(TreeNode root) {
        int[] arr = new int[1];
        level(root, arr);
        return arr[0];
    }
}