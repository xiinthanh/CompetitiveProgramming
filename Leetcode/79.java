package Leetcode;

class Solution {
    /*
     * m x n board
     * Small constraints (1 <= m, n <= 6; 1 <= word.length <= 15)
     * ==> Brute force every starting position x, y
     * ==> O(n * m * n * m)
     * output: true / false
     */
    static boolean exist(char[][] board, String word) {
        if (board.length <= 0) {
            return false;
        }

        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                if (canCreateWord(x, y, 0, visited, board, word)) {
                    return true;
                }
            }
        }
        return false;
    }

    static final int DIR_N = 4;
    static final int[] DIR_X = new int[] { 1, -1, 0, 0 };
    static final int[] DIR_Y = new int[] { 0, 0, 1, -1 };

    /*
     * x, y: current position in board
     * iWord: current position in word
     * visited[][]: flag used board positions
     * board
     * word
     */
    static boolean canCreateWord(int x, int y, int iWord, boolean[][] visited, char[][] board, String word) {
        if (iWord == word.length()) {
            return true;
        }
        if (x < 0 || board.length <= x || y < 0 || board[0].length <= y) { // out of board bound
            return false;
        }
        if (visited[x][y]) { // used already
            return false;
        }
        if (Character.compare(board[x][y], word.charAt(iWord)) != 0) { // letter does not match
            return false;
        }

        visited[x][y] = true;
        for (int i = 0; i < DIR_N; i++) {
            int newX = x + DIR_X[i];
            int newY = y + DIR_Y[i];
            if (canCreateWord(newX, newY, iWord + 1, visited, board, word)) {
                visited[x][y] = false; // reset visited before return
                return true;
            }
        }
        visited[x][y] = false;
        return false;
    }

    public static void main(String[] args) {
        char[][] board = new char[][] {
                new char[] { 'A', 'B', 'C', 'E' },
                new char[] { 'S', 'F', 'C', 'S' },
                new char[] { 'A', 'D', 'E', 'E' }
        };
        String word = "ABCB";

        System.out.println(exist(board, word));
    }
}