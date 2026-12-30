class Solution {
    public void DFS(int i, int j, int[][] heights, boolean[][] visited){
        int n = heights.length;
        int m = heights[0].length;
        if(visited[i][j]) return;
         visited[i][j] = true;
        
        if(i>0 && !visited[i-1][j] && heights[i-1][j] >= heights[i][j]){
            visited[i][j] = true;
              DFS(i-1, j, heights, visited);
        }
        if(i<n-1 && !visited[i+1][j] && heights[i+1][j] >= heights[i][j]){
            visited[i][j] = true;
              DFS(i+1, j, heights, visited);
        }
        if(j>0 && !visited[i][j-1] && heights[i][j-1] >= heights[i][j]){
            visited[i][j] = true;
              DFS(i, j-1, heights, visited);
        }
        if(j<m-1 && !visited[i][j+1] && heights[i][j+1] >= heights[i][j]){
            visited[i][j] = true;
              DFS(i, j+1, heights, visited);
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m =  heights[0].length;
        List<List<Integer>> ans = new ArrayList<>();
        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];

        //top && bottom
        for(int j = 0; j<m; j++){
            DFS(0, j, heights, pacific);
            DFS(n-1, j, heights, atlantic);
        }
        
        //left and right
        for(int i = 0; i<n; i++){
            DFS(i, 0, heights, pacific);
            DFS(i, m-1, heights, atlantic);
        }
        
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(pacific[i][j] && atlantic[i][j]){
                    ans.add(Arrays.asList(i, j));
                }
            }
        }
        return ans;
     }
}