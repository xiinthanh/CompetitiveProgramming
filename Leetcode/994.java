package Leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {

    /*
     * Notice at every minute t, we only need to process "new" rotten oranges (rot
     * at minute t-1)
     * because the "old" rotten oranges (rot at minute t1 < t-1) had affected their
     * adjacent oranges already.
     * => Use 2 queues (or any O(1) insert/delete DS) & swap to keep this list of
     * "new" rotten oranges
     * Stop when there is "new" rotten oranges
     */
    static public int orangesRotting(int[][] grid) {
        if (grid.length <= 0)
            return 0;

        int n = grid.length, m = grid[0].length;
        int rottenCount = 0, emptyCount = 0;
        int time = 0;

        record Cell(int i, int j) {
        }
        Deque<Cell> newRotten = new ArrayDeque<>();
        Deque<Cell> nextRotten = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == ROTTEN) {
                    newRotten.add(new Cell(i, j));
                    rottenCount += 1;
                } else if (grid[i][j] == EMPTY) {
                    emptyCount += 1;
                }
            }
        }

        if (rottenCount == 0) {
            return emptyCount == n * m ? 0 : -1;
        }

        while (!newRotten.isEmpty()) {
            while (!newRotten.isEmpty()) {
                Cell cell = newRotten.getFirst();
                newRotten.pollFirst();
                int i = cell.i(), j = cell.j();
                System.out.printf("%d %d %n", i, j);

                for (int d = 0; d < FLOOD_SIZE; d++) {
                    int newI = i + FLOOD_X[d];
                    int newJ = j + FLOOD_Y[d];
                    if (0 <= newI && newI < n && 0 <= newJ && newJ < m && grid[newI][newJ] == FRESH) {
                        grid[newI][newJ] = ROTTEN;
                        nextRotten.add(new Cell(newI, newJ));
                        rottenCount += 1;
                    }
                }
            }
            time += 1;
            Deque<Cell> temp = newRotten;
            newRotten = nextRotten;
            nextRotten = temp;
        }

        if (rottenCount + emptyCount == n * m) {
            return time - 1;
        }
        return -1;
    }

    static final int EMPTY = 0;
    static final int FRESH = 1;
    static final int ROTTEN = 2;
    static final int FLOOD_SIZE = 4;
    static final int[] FLOOD_X = new int[] { 1, -1, 0, 0 };
    static final int[] FLOOD_Y = new int[] { 0, 0, 1, -1 };

    public static void main(String[] args) {
        int[][] grid = new int[][] {
                new int[] { 0, 2 }
        };
        System.out.println(orangesRotting(grid));
    }
}