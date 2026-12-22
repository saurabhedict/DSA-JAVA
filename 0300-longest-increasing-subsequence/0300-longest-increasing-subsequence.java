// class Solution {
//     public int solve(int n, int[] nums, int i, int prev){
//         if(i == n) return 0;
//         int skip = solve(n, nums, i+1, prev);
//         if(prev >= nums[i]) return skip;
//         int pick = 1 + solve(n, nums, i+1, nums[i]);
//         return Math.max(pick, skip);
//     }
//     public int lengthOfLIS(int[] nums) {
//         int n = nums.length;
//         return solve(n, nums, 0, Integer.MIN_VALUE);
//     }
// }


// class Solution {
//     public int solve(int n, int[] arr, int i, int prev, int[][] dp){
//         if(i == n) return 0;
//         if(dp[i][prev] != -1) return dp[i][prev];
//         int skip = solve(n, arr, i+1, prev, dp);
//         if(arr[prev] >= arr[i]) return dp[i][prev] = skip;
//         int pick = 1 + solve(n, arr, i+1, i, dp);
//         return dp[i][prev] = Math.max(pick, skip);
//     }
//     public int lengthOfLIS(int[] nums) {
//         int n = nums.length;
//         int[] arr = new int[n+1];
//         arr[0] = Integer.MIN_VALUE;
//         for(int i = 1; i<n+1; i++){
//             arr[i] = nums[i-1];
//         }
//         int[][] dp = new int[n+1][n+1];
//         for(int i = 0; i<n+1; i++){
//             for(int j = 0; j<n+1; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         return solve(n+1, arr, 1, 0, dp);
//     }
// }




// class Solution {
//     public int solve(int n, int[] nums, int i, int prev, int[][] dp){
//         if(i == n) return 0;
//         if(dp[i][prev+1] != -1) return dp[i][prev+1];
//         int skip = solve(n, nums, i+1, prev, dp);
//         if(prev != -1 && nums[prev] >= nums[i])  return dp[i][prev+1] = skip;
//         int pick = 1 + solve(n, nums, i+1, i, dp);
//         return dp[i][prev+1] = Math.max(pick, skip);
//     }
//     public int lengthOfLIS(int[] nums) {
//         int n = nums.length;
//         int[][] dp = new int[n+1][n+1];
//         for(int i = 0; i<n+1; i++){
//             for(int j = 0; j<n+1; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         int prev = -1;
//         return solve(n, nums, 0, prev, dp);
//     }
// }




class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = 1;
        int ans  = 1;
        for(int i = 1; i<n; i++){
            int Len = 0;
            for(int j = 0; j<i; j++){
                if(nums[j] < nums[i]){
                    Len = Math.max(Len, dp[j]);
                }
            }
            dp[i] = Len + 1;
            ans = Math.max(ans, dp[i]);
        }
       
        return ans;
    }
}