// class Solution {
//     public int cost(int i, int j, int[] cuts){
//         int minCost = Integer.MAX_VALUE;
//         int n = j - i;
//         for(int k : cuts){
//             if(k >= j || k <= i) continue;
//             int sum = cost(i, k, cuts) + cost(k, j, cuts) + n;
//             minCost = Math.min(minCost, sum);
//         }
//         if(minCost == Integer.MAX_VALUE) return 0;
//         return minCost;
//     }
//     public int minCost(int n, int[] cuts) {
//         int ans = cost(0, n, cuts);
//         return ans;
//     }
// }





// class Solution {
//     public int cost(int i, int j, int[] cuts, int[][] dp){
//         int minCost = Integer.MAX_VALUE;
//         int n = j - i;
//         if(dp[i][j] != -1) return dp[i][j];
//         for(int k : cuts){
//             if(k >= j || k <= i) continue;
//             int sum = cost(i, k, cuts, dp) + cost(k, j, cuts, dp) + n;
//             minCost = Math.min(minCost, sum);
//         }
//         if(minCost == Integer.MAX_VALUE) return dp[i][j] = 0;
//         return dp[i][j] = minCost;
//     }
//     public int minCost(int n, int[] cuts) {
//         int[][] dp = new int[n+1][n+1];
//         for(int i = 0; i<n+1; i++){
//             for(int j = 0; j<n+1; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         int ans = cost(0, n, cuts, dp);
//         return ans;
//     }
// }



// class Solution {
//     public int cost(int i, int j, int[] arr, int[][] dp){
//         int minCost = Integer.MAX_VALUE;
//         int n = arr[j] - arr[i];
//         if(dp[i][j] != -1) return dp[i][j];
//         for(int k= 0; k<arr.length; k++){
//             if(arr[k] >= arr[j] || arr[k] <= arr[i]) continue;
//             int sum = cost(i, k, arr, dp) + cost(k, j, arr, dp) + n;
//             minCost = Math.min(minCost, sum);
//         }
//         if(minCost == Integer.MAX_VALUE) return dp[i][j] = 0;
//         return dp[i][j] = minCost;
//     }
//     public int minCost(int n, int[] cuts) {
//         int[] arr = new int[cuts.length+2];
//         arr[0] = 0; arr[arr.length-1] = n;
//         for(int i = 1; i<arr.length-1; i++){
//             arr[i] = cuts[i-1];
//         }
//         int[][] dp = new int[arr.length][arr.length];
//         for(int i = 0; i<arr.length; i++){
//             for(int j = 0; j<arr.length; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         int ans = cost(0, arr.length-1, arr, dp);
//         return ans;
//     }
// }




class Solution {
    public int cost(int i, int j, int[] arr, int[][] dp){
        if(j-i == 1) return 0;
        int minCost = Integer.MAX_VALUE;
        int n = arr[j] - arr[i];
        if(dp[i][j] != -1) return dp[i][j];
        for(int k= 0; k<arr.length; k++){
            if(arr[k] >= arr[j] || arr[k] <= arr[i]) continue;
            int sum = cost(i, k, arr, dp) + cost(k, j, arr, dp) + n;
            minCost = Math.min(minCost, sum);
        }
        return dp[i][j] = minCost;
    }
    public int minCost(int n, int[] cuts) {
        int m = cuts.length;
        int[] arr = new int[m+2];
        arr[0] = 0; arr[m+1] = n;
        for(int i = 1; i<m+1; i++){
            arr[i] = cuts[i-1];
        }
        Arrays.sort(arr); // gives the validation for j-i == 1 : iska mtlb hai unn dono ke index ke bich me 1 kq diff. hai means dusra koi index for cut exist nhi krta that's why cost function me j-i == 0
        int[][] dp = new int[m+2][m+2];
        for(int i = 0; i<m+2; i++){
            for(int j = 0; j<m+2; j++){
                dp[i][j] = -1;
            }
        }
        int ans = cost(0, m+1, arr, dp);
        return ans;
    }
}