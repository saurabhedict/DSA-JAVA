// class Solution {
//     public boolean solve(int i, int[] nums, int sum, int partition){
//         if(i == nums.length){
//             if(sum == partition) return true;
//             else return false;
//         }
//         boolean skip = solve(i+1, nums, sum, partition);
//         if(partition > sum) return skip;
//         boolean take = solve(i+1, nums, sum-nums[i], partition+nums[i]);
//         return skip || take;
//     }
//     public boolean canPartition(int[] nums) {
//         int n = nums.length;
//         int sum = 0;
//         for(int i = 0; i<n; i++){
//             sum += nums[i];
//         }
//         return solve(0,nums, sum, 0);
//     }
// }



// class Solution {
//     public boolean solve(int i, int[] nums, int sum, int partition, int[][] dp){
//         if(i == nums.length){
//             if(sum == partition) return true;
//             else return false;
//         }
//         boolean ans = false;
//         if(dp[i][partition] != -1) return (dp[i][partition] == 1);
//         boolean skip = solve(i+1, nums, sum, partition, dp);
//         if(partition > sum) ans = skip;
//         else{
//             boolean take = solve(i+1, nums, sum-nums[i], partition+nums[i], dp);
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
//         int[][] dp = new int[n][sum+1];
//         for(int i = 0; i<n; i++){
//             for(int j = 0; j<sum+1; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         return solve(0,nums, sum, 0, dp);
//     }
// }




class Solution {
    public boolean solve(int i, int[] nums, int sum, int partition, int[][] dp){
        if(i == nums.length){
            if(sum == partition) return true;
            else return false;
        }
        boolean ans = false;
        if(dp[i][partition] != -1) return (dp[i][partition] == 1);
        boolean skip = solve(i+1, nums, sum, partition, dp);
        if(partition+nums[i] > sum-nums[i]) ans = skip;
        else{
            boolean take = solve(i+1, nums, sum-nums[i], partition+nums[i], dp);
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
        int[][] dp = new int[n][(sum/2)+1];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<(sum/2)+1; j++){
                dp[i][j] = -1;
            }
        }
        return solve(0,nums, sum, 0, dp);
    }
}