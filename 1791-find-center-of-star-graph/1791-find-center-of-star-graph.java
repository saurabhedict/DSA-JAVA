// class Solution {
//     public int findCenter(int[][] edges) {
//         ArrayList<ArrayList<Integer>> list = new ArrayList<>();
//         int n = edges.length+1; // no. of nodes
//         for(int i = 0; i<=n; i++) list.add(new ArrayList<>());

//         for(int i = 0; i<edges.length; i++){
//             int u = edges[i][0];
//             int v = edges[i][1];
//             list.get(u).add(v);
//             list.get(v).add(u);
//             if(list.get(u).size() == n-1) return u;
//             if(list.get(v).size() == n-1) return v;
//         }
//         return 0;
//     }
// }



// class Solution {
//     public int findCenter(int[][] edges) {
//        int a = edges[0][0];
//        int b = edges[0][1];
//        int c = edges[1][0];
//        int d = edges[1][1];
//        if(a == c || a == d) return a;
//        if(b == c || b == d) return b;
//        return 0;
//     }
// }



class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length+1; // no. of nodes
        int[] indegree = new int[n+1];

        for(int i = 0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            indegree[u]++;
            indegree[v]++;
            if(indegree[u] == n-1) return u;
            if(indegree[v] == n-1) return v;
        }
        return 0;
    }
}