class Solution {
    public void DFS(int i, int j, char[][] board, boolean[][] visited, boolean[] safe,  ArrayList<ArrayList<Integer>> list){
        int n = board.length;
        int m = board[0].length;
        if(i == 0 || i == n-1){
            safe[0] = false;
        }
        if(j == 0 || j == m-1){
            safe[0] = false;
        }
        if(visited[i][j] == true) return;
        visited[i][j] = true;
        ArrayList<Integer> al = new ArrayList<>();
        al.add(i); al.add(j);
        list.add(al);
        if(i > 0 && !visited[i-1][j] && board[i-1][j] != 'X'){
            DFS(i-1, j, board, visited, safe, list);
        }
        if(i < n-1 && !visited[i+1][j] && board[i+1][j] != 'X'){
            DFS(i+1, j, board, visited, safe, list);
        }
        if(j > 0 && !visited[i][j-1] && board[i][j-1] != 'X'){
            DFS(i, j-1, board, visited, safe, list);
        }
        if(j < m-1 && !visited[i][j+1] && board[i][j+1] != 'X'){
            DFS(i, j+1, board, visited, safe, list);
        }
        
    }
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        boolean[][] visited = new boolean[n][m];

        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(board[i][j] == 'X' || visited[i][j] == true) continue;
                boolean[] safe = new boolean[1];
                safe[0] = true;
                ArrayList<ArrayList<Integer>> list = new ArrayList<>();
                DFS(i, j, board, visited, safe, list);
                if(safe[0]){
                    for(int k = 0; k<list.size(); k++){
                        int x = list.get(k).get(0);
                        int y = list.get(k).get(1);
                        board[x][y] = 'X';
                    }
                }
            }
        }
    }
}