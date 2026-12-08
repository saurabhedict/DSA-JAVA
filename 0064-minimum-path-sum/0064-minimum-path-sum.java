// class Solution {
//     public int minPathSum(int[][] grid) {
//         int m = grid.length;//row
//         int n = grid[0].length;//col
//         if(m == 1 && n == 1) return grid[0][0];
//         int[][] dp = new int[m][n];
        
//         for(int i = 0; i<m; i++) {
//             for(int j = 0; j < n; j++) {
//                 if(i == 0 || j == 0) {
//                     if(i == 0 && j == 0) dp[i][j] = grid[i][j];
//                     else if(i == 0) {
//                         dp[i][j] = grid[i][j] + dp[i][j-1];
//                     }
//                     else if(j == 0){
//                         dp[i][j] = grid[i][j] + dp[i-1][j];
//                     }
//                 }
//                 else dp[i][j] = grid[i][j] + Math.min(dp[i][j-1],dp[i-1][j]);
//             }
//         }
//         return dp[m-1][n-1];
//     }
// }

// //TC = (m*n);
// //SC = (m*n);



// class Solution {
//     public int minPathSum(int[][] grid) {
//         int m = grid.length;//row
//         int n = grid[0].length;//col
//         if(m == 1 && n == 1) return grid[0][0];
        
//         for(int i = 0; i<m; i++) {
//             for(int j = 0; j < n; j++) {
//                 if(i == 0 || j == 0) {
//                     if(i == 0 && j == 0) continue;
//                     else if(i == 0) {
//                         grid[i][j] = grid[i][j] + grid[i][j-1];
//                     }
//                     else if(j == 0){
//                         grid[i][j] = grid[i][j] + grid[i-1][j];
//                     }
//                 }
//                 else grid[i][j] = grid[i][j] + Math.min(grid[i][j-1],grid[i-1][j]);
//             }
//         }
//         return grid[m-1][n-1];
//     }
// }

// //TC = (m*n);
// //SC = (1);





// class Solution {
//     public int solve(int[][] grid, int m, int n){
//        if(m == 0 || n == 0) {
//          if(m == 0 && n == 0) return grid[m][n];
//           int sum = 0;
//           if(m == 0){
//             for(int i = 0; i<=n; i++){
//                sum += grid[0][i];
//             }
//           }
//           if(n == 0){
//             for(int i = 0; i<=m; i++){
//                sum += grid[i][0];
//             }
//           }
//           return sum;
//        }
//        int top = grid[m][n] + solve(grid, m-1, n);
//        int left = grid[m][n] + solve(grid, m, n-1);
//        return Math.min(top, left);
//     }
//     public int minPathSum(int[][] grid) {
//       int m = grid.length;
//       int n = grid[0].length;
//       return solve(grid, m-1, n-1);
//     }
// }





// class Solution {
//     public int solve(int[][] grid, int m, int n, int[][] dp){
//        if(m == 0 || n == 0) {
//          if(m == 0 && n == 0) return grid[m][n];
//           int sum = 0;
//           if(m == 0){
//             for(int i = 0; i<=n; i++){
//                sum += grid[0][i];
//             }
//           }
//           if(n == 0){
//             for(int i = 0; i<=m; i++){
//                sum += grid[i][0];
//             }
//           }
//           return sum;
//        }
//        if(dp[m][n] != -1) return dp[m][n];
//        int top = grid[m][n] + solve(grid, m-1, n, dp);
//        int left = grid[m][n] + solve(grid, m, n-1, dp);
//        return dp[m][n] = Math.min(top, left);
//     }
//     public int minPathSum(int[][] grid) {
//       int m = grid.length;
//       int n = grid[0].length;
//       int[][] dp = new int[m][n];
//       for(int i = 0; i<m; i++){
//         for(int j = 0; j<n; j++){
//             dp[i][j] = -1;
//         }
//       }
//       return solve(grid, m-1, n-1, dp);
//     }
// }







// class Solution {
//     public int solve(int[][] grid, int m, int n, int[][] dp){
//        if(m == 0 || n == 0) {
//          if(m == 0 && n == 0) return grid[m][n];
//           int sum = 0;
//           if(m == 0){
//             for(int i = 0; i<=n; i++){
//                sum += grid[0][i];
//             }
//           }
//           if(n == 0){
//             for(int i = 0; i<=m; i++){
//                sum += grid[i][0];
//             }
//           }
//           return sum;
//        }
//        if(dp[m][n] != -1) return dp[m][n];
//        int top = grid[m][n] + solve(grid, m-1, n, dp);
//        int left = grid[m][n] + solve(grid, m, n-1, dp);
//        return dp[m][n] = Math.min(top, left);
//     }
//     public int minPathSum(int[][] grid) {
//       int m = grid.length;
//       int n = grid[0].length;
//       int[][] dp = new int[m][n];
//       for(int i = 0; i<m; i++){
//         for(int j = 0; j<n; j++){
//             dp[i][j] = -1;
//         }
//       }
//       return solve(grid, m-1, n-1, dp);
//     }
// }




class Solution {
    public int minPathSum(int[][] grid) {
      int m = grid.length;
      int n = grid[0].length;
      for(int i = 1; i<n; i++) grid[0][i] += grid[0][i-1];
       for(int i = 1; i<m; i++) grid[i][0] += grid[i-1][0];
      for(int i = 1; i<m; i++){
        for(int j = 1; j<n; j++){
            grid[i][j] = grid[i][j] + Math.min(grid[i-1][j], grid[i][j-1]);
        }
      }
      return grid[m-1][n-1];
    }
}




