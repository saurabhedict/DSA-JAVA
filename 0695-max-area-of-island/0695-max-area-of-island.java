// class Solution {
//      int maxArea;
//      public void DFS(int[][] grid, boolean[][] visited, int i, int j){
//         int n = grid.length;
//         int m = grid[0].length;
//         visited[i][j] = true;
//         int row = i;
//         int col = j;

//         if(row-1 >= 0 && grid[row-1][col] == 1 && visited[row-1][col] == false){
//           DFS(grid, visited, row-1, col);
//           maxArea++;
//         }
//         if(col-1 >= 0 && grid[row][col-1] == 1 && visited[row][col-1] == false){
//           DFS(grid, visited, row, col-1);
//           maxArea++;
//         }
//         if(row+1 < n && grid[row+1][col] == 1 && visited[row+1][col] == false){
//           DFS(grid, visited, row+1, col);
//           maxArea++;
//         }
//         if(col+1 < m && grid[row][col+1] == 1 && visited[row][col+1] == false){
//           DFS(grid, visited, row, col+1);
//           maxArea++;
//         }
//     }
//     public int maxAreaOfIsland(int[][] grid) {
//         int n = grid.length;
//         int m = grid[0].length;
//         boolean[][] visited = new boolean[n][m];
//         int ans = 0;
//         for(int i = 0; i<n; i++){
//             for(int j = 0; j<m; j++){
//                 if(grid[i][j] == 1 && visited[i][j] == false){
//                     maxArea = 1;
//                     DFS(grid, visited, i, j);
//                     ans = Math.max(maxArea, ans);
//                 }
//             }
//         }
//         return ans;
        
//     }
// }



class Solution {
     int maxArea;
     public class Pair{
        int row;
        int col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
     public void BFS(int[][] grid, boolean[][] visited, Pair p){
        int n = grid.length;
        int m = grid[0].length;
        int row = p.row;
        int col = p.col;
        visited[row][col] = true;

        if(row-1 >= 0 && grid[row-1][col] == 1 && visited[row-1][col] == false){
          Pair cell = new Pair(row-1, col);
          BFS(grid, visited, cell);
          maxArea++;
        }
        if(col-1 >= 0 && grid[row][col-1] == 1 && visited[row][col-1] == false){
          Pair cell = new Pair(row, col-1);  
          BFS(grid, visited, cell);
          maxArea++;
        }
        if(row+1 < n && grid[row+1][col] == 1 && visited[row+1][col] == false){
          Pair cell = new Pair(row+1, col);   
          BFS(grid, visited, cell);
          maxArea++;
        }
        if(col+1 < m && grid[row][col+1] == 1 && visited[row][col+1] == false){
          Pair cell = new Pair(row, col+1);  
          BFS(grid, visited, cell);
          maxArea++;
        }
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int ans = 0;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(grid[i][j] == 1 && visited[i][j] == false){
                    maxArea = 1;
                    Pair p = new Pair(i, j);
                    BFS(grid, visited, p);
                    ans = Math.max(maxArea, ans);
                }
            }
        }
        return ans;
        
    }
}