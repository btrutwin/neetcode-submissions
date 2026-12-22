class Solution {
    public void solve(char[][] board) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        // traverse the edges of the board and dfs on all of the Os, marking every O that I can
        // reach from the edge of the board as visited. Then traverse through the rest of the board
        // and mark each O as an X since I won't ever be able to make it safe
        borders(board, visited);
        // we now have gone through and only marked the safe Os as true in visited. Can now loop through everything to replace all of the unsafe Os with Xs 
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(visited[i][j] == true || board[i][j] == 'X'){
                    continue; // safe O or already an X
                }
                else{
                    board[i][j] = 'X';
                }
            }
        }
    }

    private void borders(char[][] board, boolean[][] visited){
        for (int i = 0; i < board.length; i++) { // search top
            if (visited[i][0] == true) {
                continue; // already been here
            }
            if (board[i][0] == 'O') {
                dfs(board, visited, i, 0);
            }
            
        }
        for (int j = 0; j < board[0].length; j++) { // search left edge
            if (visited[0][j] == true) {
                continue;
            }
            if (board[0][j] == 'O') {
                dfs(board, visited, 0, j);
            }
        }
        for (int i = 0; i < board.length; i++) { // search bottom
            if (visited[i][board[0].length - 1] == true) {
                continue; // already been here
            }
            if (board[i][board[0].length - 1] == 'O') {
                dfs(board, visited, i, board[0].length - 1);
            }
        }
        for (int j = 0; j < board[0].length; j++) { // search right edge
            if (visited[board.length - 1][j] == true) {
                continue;
            }
            if (board[board.length - 1][j] == 'O') {
                dfs(board, visited, board.length - 1, j);
            }
        }
    }

    private void dfs(char[][] board, boolean[][] visited, int i, int j){
        if(i < 0 || i > board.length - 1 || j < 0 || j > board[0].length - 1 || visited[i][j] == true){
            return; // handles invalid searches 
        }
        // now have valid coordinates and unvisited space 
        // check if this space is a X or O. If it's an X, stop dfs searching. If O, and we haven't been in contact with an edge yet, check if this space is, then mark and continue 
        if(board[i][j] == 'X'){
            return; // don't need to search this anymore 
        }
        else{
            visited[i][j] = true; 
            dfs(board, visited, i + 1, j);
            dfs(board, visited, i - 1, j);
            dfs(board, visited, i, j + 1);
            dfs(board, visited, i, j - 1);
        }
    }
}
