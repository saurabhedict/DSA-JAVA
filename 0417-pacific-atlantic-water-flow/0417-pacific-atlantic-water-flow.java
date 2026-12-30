// class Solution {
//     boolean pacific;
//     boolean atlantic;
//     public void DFS(int i, int j, int[][] heights, boolean[][] visited){
//         int n = heights.length;
//         int m = heights[0].length;
//         if(i == 0 || j == 0) pacific = true;
//         if(i == n-1 || j == m-1) atlantic = true;
//         if(pacific && atlantic) return;
//         visited[i][j] = true;
//         if(i>0 && !visited[i-1][j] && heights[i-1][j] <= heights[i][j]){
//                 DFS(i-1, j, heights, visited);
//         }
//         if(i<n-1 && !visited[i+1][j] && heights[i+1][j] <= heights[i][j]){
//                 DFS(i+1, j, heights, visited);
//         }
//         if(j>0 && !visited[i][j-1] && heights[i][j-1] <= heights[i][j]){
//                 DFS(i, j-1, heights, visited);
//         }
//         if(j<m-1 && !visited[i][j+1] && heights[i][j+1] <= heights[i][j]){
//                 DFS(i, j+1, heights, visited);
//         }
//     }
//     public List<List<Integer>> pacificAtlantic(int[][] heights) {
//         int n = heights.length;
//         int m = heights[0].length;
//         List<List<Integer>> ans = new ArrayList<>();
//         for(int i = 0; i<n; i++){
//             for(int j  = 0; j<m; j++){
//                 pacific = false;
//                 atlantic = false;
//                 boolean[][] visited = new boolean[n][m];
//                 DFS(i, j, heights, visited);
//                 if(pacific && atlantic){
//                     ans.add(Arrays.asList(i, j));
//                 }
//             }

//         }
//         return ans;
        
//     }
// } //DFS : BRUTE FORCE




class Solution {
    public class Pair{
        int i;
        int j ;
        Pair(int i, int j){
            this.i = i;
            this.j = j;
        }
    }
    boolean pacific;
    boolean atlantic;
    public void BFS(int i, int j, int[][] heights, boolean[][] visited){
        int n = heights.length;
        int m = heights[0].length;
        if(i == 0 || j == 0) pacific = true;
        if(i == n-1 || j == m-1) atlantic = true;
        if(pacific && atlantic) return;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(i, j));
        visited[i][j] = true;
        while(!q.isEmpty()){
            Pair front = q.remove();
            int row = front.i;
            int col = front.j;
            if(row ==0 || col == 0) pacific = true;
            if(row == n-1 || col == m-1) atlantic = true;
            if(pacific && atlantic) return;

             if(row>0 && !visited[row-1][col] && heights[row-1][col] <= heights[row][col]){
               q.add(new Pair(row-1, col));
               visited[row-1][col] = true;
              }
             if(row<n-1 && !visited[row+1][col] && heights[row+1][col] <= heights[row][col]){
               q.add(new Pair(row+1, col));
               visited[row+1][col] = true;
              }
             if(col>0 && !visited[row][col-1] && heights[row][col-1] <= heights[row][col]){
                q.add(new Pair(row, col-1));
                visited[row][col-1] = true;
             }
             if(col<m-1 && !visited[row][col+1] && heights[row][col+1] <= heights[row][col]){
                q.add(new Pair(row, col+1));
                visited[row][col+1] = true;
             }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i<n; i++){
            for(int j  = 0; j<m; j++){
                pacific = false;
                atlantic = false;
                boolean[][] visited = new boolean[n][m];
                BFS(i, j, heights, visited);
                if(pacific && atlantic){
                    ans.add(Arrays.asList(i, j));
                }
            }

        }
        return ans;
        
    }
} //BFS : BRUTE FORCE