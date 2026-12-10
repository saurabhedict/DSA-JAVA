// class Solution {
//     public boolean isPerfect(int n) {
//         int sqrt = (int)Math.sqrt(n);
//         if(sqrt*sqrt == n) return true;
//         else return false;
//     }
//     public int numSquares(int n) {
//         if(isPerfect(n)) return 1;
        
//         // int min = n;
//         int min = Integer.MAX_VALUE;
//         int x = n/2;

//         for(int i = 1; i<=x; i++) {
//             int count = numSquares(i) + numSquares(n-i);
//             min = Math.min(min, count);
//         }
//         return min;
//     }
// } //TLE : TC : 2 power n (see genric tree)




//Memoization :

// class Solution {
//     public boolean isPerfect(int n) {
//         int sqrt = (int)Math.sqrt(n);
//         if(sqrt*sqrt == n) return true;
//         else return false;
//     }
//     public int minSquares(int n, int[] dp) {
//         if(dp[n] != -1) return dp[n];
//         if(isPerfect(n)) return 1;
        
//         // int min = n;
//         int min = Integer.MAX_VALUE;
//         int x = n/2;

//         for(int i = 1; i<=x; i++) {
//             int count = minSquares(i, dp) + minSquares(n-i, dp);
//             min = Math.min(min, count);
//         }
//         return dp[n] = min;
//     }
//     public int numSquares(int n) {
//        int[] dp = new int[n+1];
//        Arrays.fill(dp, -1);
//        return minSquares(n, dp);
//     }
// } //TLE : TC : n/2*n






// class Solution {
//     public boolean isPerfect(int n) {
//         int sqrt = (int)Math.sqrt(n);
//         if(sqrt*sqrt == n) return true;
//         else return false;
//     }
//     public int minSquares(int n, int[] dp) {
//         if(dp[n] != -1) return dp[n];
//         if(isPerfect(n)) return 1;
        
//         // int min = n;
//         int min = Integer.MAX_VALUE;
//         int x = n/2;

//         for(int i = 1; i*i<=x; i++) {
//             int count = minSquares(i*i, dp) + minSquares(n-i*i, dp);
//             min = Math.min(min, count);
//         }
//         return dp[n] = min;
//     }
//     public int numSquares(int n) {
//        int[] dp = new int[n+1];
//        Arrays.fill(dp, -1);
//        return minSquares(n, dp);
//     }
// } //TLE : TC : n*root(n)







//Tabulation : 


// class Solution {
//     public boolean isPerfect(int n) {
//         int sqrt = (int)Math.sqrt(n);
//         if(sqrt*sqrt == n) return true;
//         else return false;
//     }

//     public int numSquares(int n) {
//        int[] dp = new int[n+1];
//        for(int i = 1; i<=n; i++) {
//           if(isPerfect(i)) dp[i] = 1;
//           else {
//             int min = Integer.MAX_VALUE;
//             for(int j = 1; j <= i/2; j++) {
//                int count  = dp[j] + dp[i-j];
//                min = Math.min(count, min);
//             }
//             dp[i] = min;
//           }
//        }
//        return dp[n];
//     }
// } //TLE : TC : n*n






// class Solution {
//     public boolean isPerfect(int n) {
//         int sqrt = (int)Math.sqrt(n);
//         if(sqrt*sqrt == n) return true;
//         else return false;
//     }

//     public int numSquares(int n) {
//        int[] dp = new int[n+1];
//        for(int i = 1; i<=n; i++) {
//           if(isPerfect(i)) dp[i] = 1;
//           else {
//             int min = Integer.MAX_VALUE;
//             for(int j = 1; j*j <= i; j++) {
//                int count  = dp[j*j] + dp[i-j*j];
//                min = Math.min(count, min);
//             }
//             dp[i] = min;
//           }
//        }
//        return dp[n];
//     }
// } //TLE : TC : n*root(n)


// //Always note Tabulation is better than Memoization




// class Solution {
//     public boolean isPerfectSquare(int n){
//         int sqrt = (int)Math.sqrt(n);
//         return (sqrt*sqrt == n);
//     }
//     public int numSquares(int n) {
//        if(isPerfectSquare(n)) return 1;
       
//        int min = n;
//        for(int i = 1; i<=n/2; i++){
//            int onePossibleResult =  numSquares(i) + numSquares(n-i);
//            min = Math.min(min, onePossibleResult);
//        }
//        return min;
//     } 
// }



// class Solution {
//     public boolean isPerfectSquare(int n){
//         int sqrt = (int)Math.sqrt(n);
//         return (sqrt*sqrt == n);
//     }
//     public int solve(int n, int[] dp){
//         if(dp[n] != -1) return dp[n];
//         if(isPerfectSquare(n)) return 1;
//         int min = n;
//         for(int i = 1; i<=n/2; i++){
//            int onePossibleResult =  solve(i, dp) + solve(n-i, dp);
//            min = Math.min(min, onePossibleResult);
//         }
//         return dp[n] = min;
//     }
//     public int numSquares(int n) {
//        int[] dp = new int[n+1];
//        Arrays.fill(dp, -1);
//        return solve(n, dp);
//     } 
// }





// class Solution {
//     public boolean isPerfectSquare(int n){
//         int sqrt = (int)Math.sqrt(n);
//         return (sqrt*sqrt == n);
//     }
//     public int solve(int n, int[] dp){
//         if(dp[n] != -1) return dp[n];
//         if(isPerfectSquare(n)) return 1;
//         int min = n;
//         for(int i = 1; i*i<=n; i++){
//            int onePossibleResult =  solve(i*i, dp) + solve(n-i*i, dp);
//            min = Math.min(min, onePossibleResult);
//         }
//         return dp[n] = min;
//     }
//     public int numSquares(int n) {
//        int[] dp = new int[n+1];
//        Arrays.fill(dp, -1);
//        return solve(n, dp);
//     } 
// }






// class Solution {
//     public boolean isPerfectSquare(int n){
//         int sqrt = (int)Math.sqrt(n);
//         return (sqrt*sqrt == n);
//     }
//     public int numSquares(int n) {
//        int[] dp = new int[n+1];
//        Arrays.fill(dp, -1);

//        for(int i = 1; i<=n; i++){
//          if(isPerfectSquare(i)) dp[i] = 1;
//          else{
//             int min = i;
//             for(int j = 1; j<=i/2; j++){
//               int onePossibleResult = dp[j] + dp[i-j];
//               min = Math.min(min, onePossibleResult);
//             }
//             dp[i] = min;
//          }
//        }
//        return dp[n];
//     } 
// }




class Solution {
    public boolean isPerfectSquare(int n){
        int sqrt = (int)Math.sqrt(n);
        return (sqrt*sqrt == n);
    }
    public int numSquares(int n) {
       int[] dp = new int[n+1];
       Arrays.fill(dp, -1);

       for(int i = 1; i<=n; i++){
         if(isPerfectSquare(i)) dp[i] = 1;
         else{
            int min = i;
            for(int j = 1; j*j<=i; j++){
              int onePossibleResult = dp[j*j] + dp[i-j*j];
              min = Math.min(min, onePossibleResult);
            }
            dp[i] = min;
         }
       }
       return dp[n];
    } 
}