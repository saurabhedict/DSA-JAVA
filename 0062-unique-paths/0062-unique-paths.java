// class Solution {
//     public int uniquePaths(int m, int n) {
//         if(m == 1 || n == 1) return 1;
//         return uniquePaths(m-1, n) + uniquePaths(m, n-1);
//     }
// } //TC = 2^(m+n), Call stack space : O(m+n)



// class Solution { //fast

    // public int Paths(int m, int n, int[][] dp) {
    //     if(m == 0 || n == 0) return 1;
    //     if(dp[m][n] != -1) return dp[m][n];
    //     return dp[m][n] = Paths(m-1, n, dp) + Paths(m, n-1, dp);
    // }

//     public int uniquePaths(int m, int n) {
//         if(m == 1 || n == 1) return 1;
//         int[][] dp = new int[m][n];
//         for(int i = 0; i<m; i++) {
//             Arrays.fill(dp[i], -1);
//         }
//          n--;
//          m--;
//         return Paths(m,n, dp);
//     }
// } //TC = (m*n), Auxilary Space = (m*n); Call stack space : O(m+n)



// class Solution { //slow

//     public int Paths(int m, int n, int[][] dp) {
//         if(m == 0 || n == 0) return 1;
//         if(dp[m][n] != -1) return dp[m][n];
//         return dp[m][n] = Paths(m-1, n, dp) + Paths(m, n-1, dp);
//     } 

//     public int uniquePaths(int m, int n) {
//         if(m == 1 && n == 1) return 1;
//         int[][] dp = new int[m][n];
//         for(int i = 0; i<m; i++) {
//             Arrays.fill(dp[i], -1);
//         }
//          n--;
//          m--;
//         return Paths(m,n, dp);
//     }
// } //TC = (m*n), Auxilary Space = (m*n); Call stack space : O(m+n)






// class Solution {
//     public int uniquePaths(int m, int n) {
//         if(m == 1 && n == 1) return 1;
//         int[][] dp = new int[m][n];
        
//         for(int i = 0; i<m; i++) {
//             for(int j = 0; j < n; j++) {
//                 if(i == 0 || j == 0) dp[i][j] = 1;
//                 else dp[i][j] = dp[i][j-1] + dp[i-1][j];
//             }
//         }
//         return dp[m-1][n-1];
//     }
// } //TC = (m*n), Auxilary Space = (m*n); Call stack space : O(m+n)
// //Pascal's Triangle
// //Tc = (m*n) && SC =(m*n) 








// class Solution {
//     public int uniquePaths(int m, int n) {
//         if(m == 1 && n == 1) return 1;
//         int[][] dp = new int[2][n]; //space Optimization

//         for(int j = 0; j<n; j++) {
//             dp[0][j] = 1;
//             dp[1][j] = 1;
//         }
        
//         for(int i = 1; i<m; i++) {
//             for(int j = 1; j<n; j++) {
//                 dp[1][j] = dp[1][j-1] + dp[0][j];
//             }
//             for(int j = 1; j<n; j++) {
//                 dp[0][j] = dp[1][j];
//             }
//         }
//         return dp[1][n-1];
//     }
// } //TC = (m*n), Auxilary Space = (2*n)








// //no copy paste
// class Solution {
//     public int uniquePaths(int m, int n) {
//         if(m == 1 && n == 1) return 1;
//         int[][] dp = new int[2][n]; //space Optimization

//         for(int j = 0; j<n; j++) {
//             dp[0][j] = 1;
//             dp[1][j] = 1;
//         }
        
//         for(int i = 1; i<m; i++) {
//             if(i%2 != 0) { 
//             for(int j = 1; j<n; j++) {
//                 dp[1][j] = dp[1][j-1] + dp[0][j];
//             }
//             }

//             else {  
//                 for(int j = 1; j<n; j++) {
//                dp[0][j] = dp[0][j-1] + dp[1][j];
//             }
//             }
//         }
//        return Math.max(dp[0][n-1], dp[1][n-1]);
//     }
// } //TC = (m*n), Auxilary Space = (2*n)



// //we can't do this in 2*n







// //no copy paste
// class Solution {
//     public int uniquePaths(int m, int n) {
//         if(m == 1 || n == 1) return  1;
//         return uniquePaths(m-1, n) + uniquePaths(m, n-1);
//     }
// } 




// //no copy paste
// class Solution {
//     public int solve(int m, int n, int[][] dp){
//         if(m == 1 || n == 1) return  1;
//         if(dp[m][n] != -1) return dp[m][n];
//         return dp[m][n] = solve(m-1, n, dp) + solve(m, n-1, dp);
//     }
//     public int uniquePaths(int m, int n) {
//         int[][] dp = new int[m+1][n+1];
//         for(int i = 0; i<=m; i++){
//             for(int j = 0; j<=n; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         return solve(m, n, dp);
//     }
// } 



//no copy paste
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m+1][n+1];
        for(int i = 1; i<=m; i++){
            for(int j = 1; j<=n; j++){
                if(i == 1 || j == 1) dp[i][j] = 1;
            }
        }
        for(int i = 2; i<=m; i++){
            for(int j = 2; j<=n; j++){
                   dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
        return dp[m][n];
    }
} 


