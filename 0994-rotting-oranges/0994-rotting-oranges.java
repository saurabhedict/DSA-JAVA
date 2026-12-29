class Solution {
    public int ans;
    public class Pair{
        int i;
        int j;
        int min;
        Pair(int i, int j, int min){
            this.i = i;
            this.j = j;
            this.min = min;
        }
    }
    public void BFS(int n, int m, int[][] grid, boolean[][] visited, Queue<Pair> q){
        while(!q.isEmpty()){
            Pair front = q.remove();
            int row = front.i;
            int col = front.j;
            int min = front.min;
            ans = Math.max(ans, min);
            if(row>0 && !visited[row-1][col] && grid[row-1][col] != 0){
                q.add(new Pair(row-1, col, min+1));
                visited[row-1][col] = true;
            }
            if(row<n && !visited[row+1][col] && grid[row+1][col] != 0){
                q.add(new Pair(row+1, col, min+1));
                visited[row+1][col] = true;
            }
            if(col>0 && !visited[row][col-1] && grid[row][col-1] != 0){
                q.add(new Pair(row, col-1, min+1));
                visited[row][col-1] = true;
            }
            if(col<m && !visited[row][col+1] && grid[row][col+1] != 0){
                q.add(new Pair(row, col+1, min+1));
                visited[row][col+1] = true;
            }
        }
    }
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        boolean[][] visited = new boolean[n][m];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i, j, 0));
                    visited[i][j] = true;
                }
                if(grid[i][j] == 0) visited[i][j] = true;
            }
        }
        ans = 0;
        BFS(n-1, m-1, grid, visited, q);
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(!visited[i][j]) return -1;
            }
        }
        return ans;
    }
}