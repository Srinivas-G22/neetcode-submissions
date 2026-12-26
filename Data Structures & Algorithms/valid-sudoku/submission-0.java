class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') continue;

                char val = board[i][j];
                int box = (i / 3) * 3 + (j / 3);

                if (!seen.add(val + " row " + i))     return false;
                if (!seen.add(val + " col " + j))     return false;
                if (!seen.add(val + " box " + box))   return false;
            }
        }
        return true;
    }
}   