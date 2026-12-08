class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<board.length;i++){
            HashSet<Character>row=new HashSet();
            for(int j=0;j<board.length;j++){
                if(board[i][j]=='.') continue;
                if(!row.add(board[i][j])){
                    return false;
                }
            }
        }
         for(int i=0;i<board.length;i++){
            HashSet<Character>col=new HashSet();
            for(int j=0;j<board.length;j++){
                if(board[j][i]=='.') continue;
                if(!col.add(board[j][i])){
                    return false;
                }
            }
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                HashSet<Character>box=new HashSet();
                for(int k=i*3;k<i*3+3;k++){
                    for(int l=j*3;l<j*3+3;l++){
                        if(board[k][l]=='.'){
                            continue;
                        }
                        if(!box.add(board[k][l])){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}