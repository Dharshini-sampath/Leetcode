class Solution {
    public boolean isValidSudoku(char[][] board) {
 
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                char num = board[i][j];

                // Empty cell - skip
                if (num == '.') {
                    continue;
                }

                // Convert character into index
                int digit = num - '1';

                // Find the 3x3 box index
                int boxIndex = (i / 3) * 3 + (j / 3);

                // Check duplicates
                if (rows[i][digit] ||
                    cols[j][digit] ||
                    boxes[boxIndex][digit]) {

                    return false;
                }

                // Mark the number as seen
                rows[i][digit] = true;
                cols[j][digit] = true;
                boxes[boxIndex][digit] = true;
            }
        }

        return true;
    }
}

  