class Solution {
    public boolean isValidSudoku(char[][] board) {
            boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.')
                    continue;

                int d = ch - '1';
                int b = (r / 3) * 3 + (c / 3); // imp formula

                if (rows[r][d] || cols[c][d] || boxes [b][d]) {
                    return false;
                }

                rows[r][d] = true;
                cols[c][d] = true;
                boxes[b][d] = true; //because each cell has relation with all three
                // the row, the col and the box

            }
        }

        return true;
    }
}
