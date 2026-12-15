// class Solution {
//     public int solve(int i, int[] coins, int amount, int sum){
//        if(i == coins.length){
//           if(sum == amount) return 0;
//           else return (int) 1e9; //not a valid combination
//        }
//        int skip = solve(i+1, coins, amount, sum);
//        if(sum + coins[i] > amount) return skip;
//        int pick = 1 + solve(i, coins, amount, sum+coins[i]);
//        return Math.min(pick, skip);
//     }
//     public int coinChange(int[] coins, int amount) {
//         int n = coins.length;
//         int ans = solve(0, coins, amount, 0);
//         if(ans >= 1e9) return -1;
//         return ans;
        
//     }
// }



class Solution {
    public long solve(int i, int[] coins, int amount, long[][] dp){
       if(i == coins.length){
          if(amount == 0) return 0;
          else return Integer.MAX_VALUE; //not a valid combination
        }
       if(dp[i][amount] != -1) return dp[i][amount];
       long skip = solve(i+1, coins, amount, dp);
       if(amount - coins[i] < 0) return dp[i][amount] = skip;
       long pick = 1 + solve(i, coins, amount-coins[i], dp);
       return dp[i][amount] = Math.min(pick, skip);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        long[][] dp = new long[n][amount+1];
        for(int i =0; i<n; i++){
            for(int j = 0; j<amount+1;j ++){
                dp[i][j] = -1;
            }
        }
        int ans = (int) solve(0, coins, amount, dp);
        if(ans >= Integer.MAX_VALUE) return -1;
        return ans;
    }
} 

//we can use target-sum(leetcode 494) offset concept here sldo, if we want to pass extra variable sum here.