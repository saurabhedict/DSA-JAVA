// class Solution {
//     public int solve(String text1, String text2){
//         int n1 = text1.length(); int n2 = text2.length();
//         if(n1 == 0 || n2 == 0) return 0;
//         int same = solve(text1.substring(0, n1-1), text2.substring(0, n2-1));
//         if(text1.charAt(n1-1) ==  text2.charAt(n2-1)) same += 1;
//         else same = Math.max(solve(text1, text2.substring(0, n2-1)), solve(text1.substring(0, n1-1), text2));
//         return same;
//     }
//     public int longestCommonSubsequence(String text1, String text2) {
//         int ans = solve(text1, text2);
//         return ans;
//     }
// }


// class Solution {
//     public int solve(String text1, String text2, int[][] dp){
//         int n1 = text1.length(); int n2 = text2.length();
//         if(n1 == 0 || n2 == 0) return 0;
//         if(dp[n1-1][n2-1] != -1) return dp[n1-1][n2-1];
//         int same = solve(text1.substring(0, n1-1), text2.substring(0, n2-1), dp);
//         if(text1.charAt(n1-1) ==  text2.charAt(n2-1)) same += 1;
//         else same = Math.max(solve(text1, text2.substring(0, n2-1), dp), solve(text1.substring(0, n1-1), text2, dp));
//         return dp[n1-1][n2-1] = same;
//     }
//     public int longestCommonSubsequence(String text1, String text2) {
//         int n1 = text1.length();
//         int n2 = text2.length();
//         int[][] dp = new int[n1][n2];
//         for(int i = 0; i<n1; i++){
//             for(int j = 0; j<n2; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         int ans = solve(text1, text2, dp);
//         return ans;
//     }
// }


//optmize this code : instead of passing new string every time you can pass the index, and in first call u can pas the StrinBuilder





// class Solution {
//     public int solve(int i, int j, StringBuilder a, StringBuilder b, int[][] dp){
//         if(i<0 || j<0) return 0;
//         if(dp[i][j] != -1) return dp[i][j];
//         int same = solve(i-1, j-1, a, b, dp);
//         if(a.charAt(i) ==  b.charAt(j)) same += 1;
//         else same = Math.max(solve(i-1, j, a, b, dp), solve(i, j-1, a, b, dp));
//         return dp[i][j] = same;
//     }
//     public int longestCommonSubsequence(String text1, String text2) {
//         StringBuilder a = new StringBuilder(text1);
//         StringBuilder b = new StringBuilder(text2);
//         int n1 = a.length();
//         int n2 = b.length();
//         int[][] dp = new int[n1][n2];
//         for(int i = 0; i<n1; i++){
//             for(int j = 0; j<n2; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         int ans = solve(n1-1, n2-1, a, b, dp); // i--> index of a && j--> index of b
//         return ans;
//     }
// }



// class Solution {
//     public int solve(int i, int j, StringBuilder a, StringBuilder b, int[][] dp){
//         if(i<0 || j<0) return 0;
//         if(dp[i][j] != -1) return dp[i][j];
//         if(a.charAt(i) ==  b.charAt(j)) return dp[i][j] = 1 + solve(i-1, j-1, a, b, dp);
//         else return dp[i][j] = Math.max(solve(i-1, j, a, b, dp), solve(i, j-1, a, b, dp));
//     }
//     public int longestCommonSubsequence(String text1, String text2) {
//         StringBuilder a = new StringBuilder(text1);
//         StringBuilder b = new StringBuilder(text2);
//         int n1 = a.length(), n2 = b.length();
//         int[][] dp = new int[n1][n2];
//         for(int i = 0; i<n1; i++){
//             for(int j = 0; j<n2; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         int ans = solve(n1-1, n2-1, a, b, dp); // i--> index of a && j--> index of b
//         return ans;
//     }
// }




// //Tabulation : M1
// class Solution {
//     public int longestCommonSubsequence(String a, String b) {
//         int n = a.length(), m = b.length();
//         int[][] dp = new int[n][m];
//         for(int i = 0; i<n; i++){
//            for(int j = 0; j<m; j++){
//                 int p = (i>0 && j>0) ? dp[i-1][j-1] : 0;
//                 int q = (i>0) ? dp[i-1][j] : 0;
//                 int r = (j>0) ? dp[i][j-1] : 0;
//                 if(a.charAt(i) == b.charAt(j)) dp[i][j] = 1 + p;
//                 else dp[i][j] = Math.max(q,r);
//             }
//         }
//         return dp[n-1][m-1];
//     }
// }




// //Tabulation : M2 : Without using Tenary Operators
// class Solution {
//     public int longestCommonSubsequence(String a, String b) {
//         int n = a.length(), m = b.length();
//         int[][] dp = new int[n+1][m+1];
//         for(int i = 1; i<n+1; i++){
//             for(int j = 1; j<m+1; j++){
//                 if(a.charAt(i-1) == b.charAt(j-1)) dp[i][j] = 1 +  dp[i-1][j-1];
//                 else dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
//             }
//         }
//         return dp[n][m];
//     }
// }





// //Tabulation : M2 : Space Optmization
// class Solution {
//     public int longestCommonSubsequence(String a, String b) {
//         int n = a.length(), m = b.length();
//         int[][] dp = new int[2][m+1];
//         for(int i = 1; i<n+1; i++){
//             for(int j = 1; j<m+1; j++){
//                 if(a.charAt(i-1) == b.charAt(j-1)) dp[1][j] = 1 +  dp[0][j-1];
//                 else dp[1][j] = Math.max(dp[0][j],dp[1][j-1]);
//             }
//             for(int j = 1; j<=m; j++){
//                dp[0][j] = dp[1][j];
//             }
//         }
//         return dp[1][m];
//     }
// }




//Tabulation : M2 : Without using Tenary Operators :print the LCS
class Solution {
    public int longestCommonSubsequence(String a, String b) {
        int n = a.length(), m = b.length();
        int[][] dp = new int[n+1][m+1];
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=m; j++){
                if(a.charAt(i-1) == b.charAt(j-1)) dp[i][j] = 1 +  dp[i-1][j-1];
                else dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
            }
        }

        StringBuilder sb = new StringBuilder("");
        int i = n;
        int j = m;
        while(i>0 && j>0){
            if(a.charAt(i-1) == b.charAt(j-1)) sb.append(a.charAt(i-1));
            int left = dp[i][j-1];
            int top = dp[i-1][j];
            if(left > top) j--;
            else i--;
            
        }     
        System.out.print(sb.reverse().toString());     
        return dp[n][m];
    }
}
