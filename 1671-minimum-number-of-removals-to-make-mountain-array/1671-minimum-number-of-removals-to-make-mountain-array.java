class Solution {
    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        right[n-1] = 1;
        for(int i = 1; i<n; i++){
            int Len = 0;
            for(int j = 0; j<i; j++){
                if(nums[j] < nums[i]){
                    Len = Math.max(Len, left[j]);
                }
            }
            left[i] = Len + 1;
        }//Lowest increasing Subsequence(LIS) from left
        for(int i = n-2; i>=0; i--){
            int Len = 0;
            for(int j = n-1; j>i; j--){
                if(nums[i] > nums[j]){
                    Len = Math.max(Len, right[j]);
                }
            }
            right[i] = Len + 1;
        } //Lowest decreasing Subsequesnce(LDS) from right
        int maxReq = -1;
        for(int i = 0; i<n; i++){
            left[i]--;
            right[i]--;
            if(left[i] != 0 && right[i] != 0){
              maxReq = Math.max(maxReq, (left[i]+right[i])+1);
            }
        }
        return n-maxReq;
    }
}