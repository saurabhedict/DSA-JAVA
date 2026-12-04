// class Solution {
//     class Pair{
//         int num;
//         int colour;
//         Pair(int num, int colour){
//             this.num = num;
//             this.colour = colour;
//         }
//     }
//     public boolean BFS(int[][] graph, int[] visited, int i){
//         int n = visited.length;
//         Queue<Pair> q = new LinkedList<>();
//         q.add(new Pair(i, 0));
//         visited[i] = 0;

//         while(!q.isEmpty()){
//             Pair front = q.remove();
//             int parent = front.num;
//             int parentColour = front.colour;

//             for(int j = 0; j<graph[parent].length; j++){
//                 int ele = graph[parent][j];
//                if(visited[ele] == -1){
//                    if(parentColour == 0){
//                      q.add(new Pair(ele, 1));
//                      visited[ele] = 1;
//                    }
//                    else{
//                      q.add(new Pair(ele, 0));
//                      visited[ele] = 0;
//                    }
//                }

//                else{
//                  if(parentColour == visited[ele]) return false;
//                }
//             }
//         }
//         return true;
//     }
//     public boolean isBipartite(int[][] graph) {
//         int n = graph.length;
//         int[] visited = new int[n];
//         Arrays.fill(visited, -1);

//          for(int i = 0; i<n; i++){
//             if(visited[i] == -1){
//                 boolean result = BFS(graph, visited, i);
//                 if(result ==  false) return false;
//             }
//          }
//          return true;
//     }
// } //BFS




// class Solution {
//     public boolean DFS(int[][] graph, int[] visited, int i, int colour){
//         int n = visited.length;
//         visited[i] = colour;
         
//         for(int j = 0; j<graph[i].length; j++){
//             int ele = graph[i][j];
//            if(visited[ele] == -1){
//              boolean result = false;
//              if(visited[i] == 0) result =  DFS(graph, visited, ele, 1);
//              else result =  DFS(graph, visited, ele, 0);
//              if(result == false) return false;
//            }

//            else{
//             if(visited[i] == visited[ele]) return false;
//            }
//         }
//         return true;
//     }
//     public boolean isBipartite(int[][] graph) {
//         int n = graph.length;
//         int[] visited = new int[n];
//         Arrays.fill(visited, -1);

//          for(int i = 0; i<n; i++){
//             if(visited[i] == -1){
//                 boolean result = DFS(graph, visited, i, 0);
//                 if(result ==  false) return false;
//             }
//          }
//          return true;
//     }
// }





// class Solution {
//     public boolean DFS(int[][] graph, int[] visited, int i, int colour){
//         int n = visited.length;
//         visited[i] = colour;
//         int parentColour = colour;
//         for(int ele : graph[i]){
//             if(visited[ele] == -1){
//                 visited[ele] = 1-parentColour;
//                 boolean result =  DFS(graph, visited, ele, 1-parentColour);
//                 if(result ==  false) return false;
//             }
//             else{
//                 if(visited[ele] == parentColour) return false;
//             }
//         }
//         return true;
//     }
    
//     public boolean isBipartite(int[][] graph) {
//         int n = graph.length;
//         int[] visited = new int[n];
//         Arrays.fill(visited, -1);

//          for(int i = 0; i<n; i++){
//             if(visited[i] == -1){
//                 boolean result = DFS(graph, visited, i, 0);
//                 if(result ==  false) return false;
//             }
//          }
//          return true;
//     }
// }//DFS






class Solution {
    public int find(int a, int[] leader){
        if(leader[a] == a) return a;
        return leader[a] = find(leader[a], leader);
    }
    public void union(int u, int v, int[] leader, int[] size, boolean[] parity){
         int leaderU = find(u, leader);
         int leaderV = find(v, leader);
         if(size[leaderU] > size[leaderV]){
            leader[leaderV] = leaderU;
            size[leaderU] += size[leaderV];
            parity[v] = !parity[u];
         }
         else{
            leader[leaderU] = leaderV;
            size[leaderV] += size[leaderU];
            parity[u] = !parity[v];
         }
    }
    public boolean isBipartite(int[][] graph) {
    int n = graph.length;
    int[] leader = new int[n];
    for(int i = 0; i<n; i++) leader[i] = i;
    int[] size = new int[n];
    boolean[] parity = new boolean[n];
    Arrays.fill(size, 1);
    for(int i = 0; i<n; i++){
        for(int j = 0; j<graph[i].length; j++){
            int u = i, v = graph[i][j];
            if(find(u, leader) == find(v, leader)){
             // cycle detected
             if(parity[u] == parity[v]) return false;
            }
            else union(u, v, leader, size, parity);
        }
    }
    return true;

    }
}