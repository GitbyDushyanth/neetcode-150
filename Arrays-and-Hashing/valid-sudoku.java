class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            HashSet<Character> row = new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[i][j] == '.'){
                    continue;
                }else if(row.contains(board[i][j])){
                    return false;
                }else{
                    row.add(board[i][j]);
                }
            }
        }
        for(int i=0;i<9;i++){
            HashSet<Character> col = new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[j][i] == '.'){
                    continue;
                }else if(col.contains(board[j][i])){
                    return false;
                }else{
                    col.add(board[j][i]);
                }
            }
        }
        for(int rb=0;rb<3;rb++){
            for(int cb=0;cb<3;cb++){
                Set<Character> box = new HashSet<>();
                for(int i=0;i<3;i++){
                    for(int j=0;j<3;j++){
                        char val = board[rb*3+i][cb*3 +j];
                        if(val == '.'){
                            continue;
                        }else if(box.contains(val)){
                            return false;
                        }else{
                            box.add(val);
                        }
                    }
                }
            }
        }
        return true;
    }
}
