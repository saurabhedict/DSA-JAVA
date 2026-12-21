class Solution {
    public int numTrees(int n) {
        if(n <= 1) return 1;
        int[] dp = new int[n+1];
        dp[0] = 1; dp[1] = 1; dp[2] = 2;
        for(int i = 3; i<=n; i++){
            for(int j = 1; j<=i; j++){
                dp[i] += dp[j-1] * dp[i-j];
            }
        }
        return dp[n];
    }
}//code is short but concept is very Deep
//ith position in dp is storing : if number of nodes are i then how many possible unique BST are possible : in which parents can be 1,2, 3, 4.....i : trees forming from all of them are the total number of tree(uniqe BST) through i;