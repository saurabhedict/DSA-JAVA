// class Solution {
//     public boolean solve(int i, int[] nums, int target, int partition){
//         if(i == nums.length){
//             if(partition == target) return true;
//             else return false;
//         }
//         boolean skip = solve(i+1, nums, target, partition);
//         if(partition + nums[i]> target) return skip;
//         boolean take = solve(i+1, nums, target, partition+nums[i]);
//         return skip || take;
//     }
//     public boolean canPartition(int[] nums) {
//         int n = nums.length;
//         int sum = 0;
//         for(int i = 0; i<n; i++){
//             sum += nums[i];
//         }
//         if(sum%2 != 0) return false;
//         return solve(0,nums, sum/2, 0);
//     }
// }



class Solution {
    public boolean solve(int i, int[] nums, int target, int partition, int[][] dp){
        if(i == nums.length){
            if(partition == target) return true;
            else return false;
        }
        boolean ans = false;
        if(dp[i][partition] != -1) return (dp[i][partition] == 1);
        boolean skip = solve(i+1, nums, target, partition, dp);
        if(partition + nums[i] > target) ans = skip;
        else{
            boolean take = solve(i+1, nums, target, partition+nums[i], dp);
            ans = skip || take;
        }
        dp[i][partition] = (ans) ? 1 : 0;
        return ans;
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i = 0; i<n; i++){
            sum += nums[i];
        }
        if(sum%2 != 0) return false;
        int[][] dp = new int[n][sum+1];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<sum+1; j++){
                dp[i][j] = -1;
            }
        }
        return solve(0,nums, sum/2, 0, dp);
    }
}




// class Solution {
//     public boolean solve(int i, int[] nums, int target, int partition, int[][] dp){
//         if(i == nums.length){
//             if(target == partition) return true;
//             else return false;
//         }
//         boolean ans = false;
//         if(dp[i][partition] != -1) return (dp[i][partition] == 1);
//         boolean skip = solve(i+1, nums, target, partition, dp);
//         if(partition + nums[i] > target) ans = skip;
//         else{
//             boolean take = solve(i+1, nums, target, partition+nums[i], dp);
//             ans = skip || take;
//         }
//         dp[i][partition] = (ans) ? 1 : 0;
//         return ans;
//     }
//     public boolean canPartition(int[] nums) {
//         int n = nums.length;
//         int sum = 0;
//         for(int i = 0; i<n; i++){
//             sum += nums[i];
//         }
//         if(sum%2 != 0) return false;
//         int[][] dp = new int[n][(sum/2)+1];
//         for(int i = 0; i<n; i++){
//             for(int j = 0; j<(sum/2)+1; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         return solve(0,nums, sum/2, 0, dp);
//     }
// }