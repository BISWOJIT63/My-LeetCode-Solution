class Solution {
    public int totalNQueens(int n) {
        if(n == 1 || n==0) return n;
        char[][]  board = new char[n][n];
        for (int i = 0; i < n; i++) {
             for (int j = 0; j <n; j++) {
                board[i][j] = '.';
            }
        }
        
        return findSol(0,n,board);
    }
     public static int findSol(int row,int n, char[][]  board){
        
        if (row == n) {
            return 1;
        }
        int c = 0;
        for(int i = 0; i < n; i++){
            if(isSafe(board,row,i)){
                board[row][i] = 'Q';
                c += findSol(row+1,n,board);
                board[row][i] = '.';
            }
        }
        return c;
     }
    public static boolean isSafe(char[][] board, int row,int col ){
        for(int i = row; i >= 0 ; i--){
            if(board[i][col] == 'Q'){
               return false;
            }
        }
        for(int i = row, j = col; i>= 0 && j >= 0; i--,j--){
            if(board[i][j] == 'Q'){
               return false;
            }
        }
        for(int i = row, j = col; i>= 0 && j < board.length; i--,j++){
            if(board[i][j] == 'Q'){
               return false;
            }
        }
        return true;
    }   
}