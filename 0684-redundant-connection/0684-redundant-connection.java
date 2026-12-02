class Solution {
    public int find(int a, int[] leader){
        if(leader[a] == a) return a;
        return leader[a] = find(leader[a], leader);
    }
    public void union(int u, int v, int[] leader, int[] size){
        int leaderU = find(u, leader);
        int leaderV = find(v, leader);
        if(size[leaderU] > size[leaderV]){
            leader[leaderV] = leaderU;
            size[leaderU] += size[leaderV];
        }
        else{
            leader[leaderU] = leaderV;
            size[leaderV] += size[leaderU];
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] leader = new int[n+1];
        for(int i = 0; i<leader.length; i++) leader[i] = i;
        int[] size = new int[n+1];
        Arrays.fill(size, 1);
        int[] ans = new int[2];
        for(int[] arr : edges){
            int u = arr[0];
            int v = arr[1];
            find(u, leader);
            find(v, leader);
            if(leader[u] == leader[v]){
                ans[0] = u;
                ans[1] = v;
                break;
            }
            else union(u, v, leader, size);
        }
        return ans;
    }
}