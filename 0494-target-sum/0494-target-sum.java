// class Solution {
//     public int solve(int i, int[] nums, int target, int sum){
//         if(i == nums.length){
//             if(sum == target) return 1;
//             return 0;
//         }
//         int pick = solve(i+1, nums, target, sum+nums[i]);
//         int skip = solve(i+1, nums, target, sum-nums[i]);
//         return skip+pick;
//     }
//     public int findTargetSumWays(int[] nums, int target) {
//         int n = nums.length;
//         int ans = solve(0, nums, target, 0);
//         return ans;
//     }
// }




class Solution {
    public int solve(int i, int[] nums, int target, int sum, int[][] dp, int offset){
        if(i == nums.length){
            if(sum == target) return 1;
            return 0;
        }
        if(sum<0 && dp[i][offset+sum] != -1) return dp[i][offset+sum];
        if(sum>=0 && dp[i][offset+sum] != -1) return dp[i][offset+sum];
        int pick = solve(i+1, nums, target, sum+nums[i], dp, offset);
        int skip = solve(i+1, nums, target, sum-nums[i], dp, offset);
        if(sum<0) return dp[i][offset+sum] = skip + pick;
        return dp[i][offset+sum] = skip + pick;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int offset = 0;
        for(int i = 0; i<n; i++){
            offset += nums[i];
        }
        int[][] dp = new int[n][2*offset+1];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<2*offset+1; j++){
                dp[i][j] = -1;
            }
        }
        int ans = solve(0, nums, target, 0, dp, offset);
        return ans;
    }
}

