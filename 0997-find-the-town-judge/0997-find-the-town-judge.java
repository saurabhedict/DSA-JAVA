class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] arr = new int[n+1];
        int townJudge = -1;
        for(int i = 0 ; i<trust.length; i++){
           int b = trust[i][1];
           arr[b]++;
        }
        for(int i = 0; i<n+1; i++){
            if(arr[i] == n-1) townJudge = i;
        }
        for(int i = 0 ; i<trust.length; i++){
           int a = trust[i][0];
           if(a ==townJudge) return -1; 
        }
        return townJudge;
        
    }
}