class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        int n = edges.length+1; // no. of nodes
        for(int i = 0; i<=n; i++) list.add(new ArrayList<>());

        for(int i = 0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            list.get(u).add(v);
            list.get(v).add(u);
            if(list.get(u).size() == n-1) return u;
            if(list.get(v).size() == n-1) return v;
        }
        return 0;
    }
}