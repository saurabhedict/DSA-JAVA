class Solution {
    public void DFS(char[][] grid, boolean[][] visited, int i, int j){
        int n = grid.length;
        int m = grid[0].length;
        visited[i][j] = true;
        int row = i;
        int col = j;

        if(row-1 >= 0 && grid[row-1][col] == '1' && visited[row-1][col] == false){
          DFS(grid, visited, row-1, col);
        }
        if(col-1 >= 0 && grid[row][col-1] == '1' && visited[row][col-1] == false){
          DFS(grid, visited, row, col-1);
        }
        if(row+1 < n && grid[row+1][col] == '1' && visited[row+1][col] == false){
          DFS(grid, visited, row+1, col);
        }
        if(col+1 < m && grid[row][col+1] == '1' && visited[row][col+1] == false){
          DFS(grid, visited, row, col+1);
        }
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int count = 0;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(grid[i][j] == '1' && visited[i][j] == false){
                    DFS(grid, visited, i, j);
                    count++;
                }
            }
        }
        return count;
    }
}