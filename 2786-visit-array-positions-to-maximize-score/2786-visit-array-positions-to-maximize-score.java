// class Solution {
//     public int solve(int i, int[] nums, int x, boolean parity){
//         if(i == nums.length) return 0;
//         boolean currentEleParity = true;
//         if(nums[i]%2 != 0) currentEleParity = false;
//         int pick = nums[i] + solve(i+1, nums, x, currentEleParity);
//         if(parity != currentEleParity) pick -= x;
//         int skip = solve(i+1, nums, x, parity);
//         return Math.max(pick, skip);
//     }
//     public long maxScore(int[] nums, int x) {
//         int n = nums.length;
//         boolean parity = true; //true means number is even
//         if(nums[0]%2 != 0) parity = false;
//         int ans = solve(0, nums, x, parity);
//         return ans;
//     }
// }



class Solution {
    public long solve(int i, int[] nums, int x, int parity, long[][] dp){
        if(i == nums.length) return 0;
        if(dp[i][parity] != -1) return dp[i][parity];
        int currentEleParity = 0;
        if(nums[i]%2 != 0) currentEleParity = 1;
        long pick = nums[i] + solve(i+1, nums, x, currentEleParity, dp);
        if(parity != currentEleParity) pick -= x;
        long skip = solve(i+1, nums, x, parity, dp);
        return dp[i][parity] = Math.max(pick, skip);
    }
    public long maxScore(int[] nums, int x) {
        int n = nums.length;
        int parity = 0; //true means number is even
        if(nums[0]%2 != 0) parity = 1;
        long[][] dp = new long[n][2];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<2; j++){
                dp[i][j] = -1;
            }
        }
        long ans = solve(0, nums, x, parity, dp);
        return ans;
    }
}