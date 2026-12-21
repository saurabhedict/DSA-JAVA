// class Solution {
//     public int level(TreeNode root){
//         if(root == null) return 0;
//         int leftLevel = level(root.left);
//         int rightLevel = level(root.right);
//         return 1 + Math.max(leftLevel, rightLevel);
//     }
//     public boolean Balanced(TreeNode root){
//         if(root == null) return true;
//         int lefetLevel = level(root.left);
//         int rightLevel = level(root.right);
//         if(Math.abs(lefetLevel - rightLevel) <= 1) return true;
//         else return false;
//     }
//     public boolean isBalanced(TreeNode root) {
//         if(root == null) return true;
//         return Balanced(root) && isBalanced(root.left) && isBalanced(root.right);
//     }
// }




// class Solution {
//     public int level(TreeNode root, HashMap<TreeNode, Integer> map){
//         if(root == null) return 0;
//         if(map.containsKey(root)) return map.get(root);
//         int leftLevel = level(root.left, map);
//         int rightLevel = level(root.right, map);
//         int myLevel =  1 + Math.max(leftLevel, rightLevel);
//         map.put(root, myLevel);
//         return map.get(root);
//     }
//     public boolean solve(TreeNode root,HashMap<TreeNode, Integer> map) {
//         if(root == null) return true;
//         if(Math.abs(level(root.left, map)-level(root.right, map))>1) return false;
//         return solve(root.left, map) && solve(root.right, map);
//     }
//      public boolean isBalanced(TreeNode root) {
//         if(root == null) return true;
//         HashMap<TreeNode, Integer> map = new HashMap<>();
//         return solve(root, map);
//     }
// }



class Solution {
    public int level(TreeNode root, boolean[] arr){
        if(root == null) return 0;
        int leftLevel = level(root.left, arr);
        int rightLevel = level(root.right, arr);
        if(Math.abs(leftLevel-rightLevel)>1) arr[0] = false;
        int myLevel =  1 + Math.max(leftLevel, rightLevel);
        return myLevel;
    }
     public boolean isBalanced(TreeNode root) {
        if(root == null) return true;
        boolean[] arr = new boolean[1];
        arr[0] = true;
        level(root, arr);
        return arr[0];
    }
}