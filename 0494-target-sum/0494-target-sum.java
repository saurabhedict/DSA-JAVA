class Solution {
    public int solve(int i, int[] nums, int target, int sum){
        if(i == nums.length){
            if(sum == target) return 1;
            return 0;
        }
        int pick = solve(i+1, nums, target, sum+nums[i]);
        int skip = solve(i+1, nums, target, sum-nums[i]);
        return skip+pick;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int ans = solve(0, nums, target, 0);
        return ans;
    }
}