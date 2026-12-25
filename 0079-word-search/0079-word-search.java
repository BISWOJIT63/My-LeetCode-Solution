class Solution {
    public boolean exist(char[][] board, String word) {
        int[][] check = new int[board.length][board[0].length];
        for(int i = 0; i < board.length; i++ ){
            for(int j = 0; j < board[i].length; j++ ){
                char cur = word.charAt(0);
                if(board[i][j] == cur){
                   if (dfs(board, i, j, word, 0, check)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean dfs(char[][] board,int row, int col, String word,int i,int[][] check){
        if(i == word.length()){
            return true;
        }
        if(row < 0 || row >= board.length || col < 0 || col >= board[0].length || check[row][col] == 1 || board[row][col] != word.charAt(i)) return false;
            check[row][col] = 1;
            if(dfs(board,row-1,col,word,i+1,check) || dfs(board,row+1,col,word,i+1,check) || dfs(board,row,col-1,word,i+1,check) || dfs(board,row,col+1,word,i+1,check)){
                return true;
            }
                check[row][col] = 0;
        return false;
    }
}