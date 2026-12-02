package Leetcode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class Solution {
    /*
     * Constraints:
     * - candidates.length <= 30
     * - 2 <= candidates[i] <= 40
     * - 1 <= target <= 40
     * - number of combinations <= 150
     * => Brute force, recursive
     * keep track of sum, combinations, results
     * problems:
     * - counting a combination twice
     * => fix order: non-decreasing i
     */
    static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> results = new ArrayList<>();
        combinationSumRecursive(candidates, target, 0, 0, new LinkedList<>(), results);

        return results;
    }

    static void combinationSumRecursive(int[] candidates, int target, int start, int sum, List<Integer> combinations,
            List<List<Integer>> results) {
        if (sum > target) {
            return;
        }
        if (sum == target) {
            results.add(new ArrayList<>(combinations));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (sum + candidates[i] <= target) {
                combinations.add(candidates[i]);
                combinationSumRecursive(candidates, target, i, sum + candidates[i], combinations, results);
                combinations.removeLast();
            }
        }
    }

    public static void main(String[] args) {
        int[] candidates = new int[] { 2 };
        int target = 1;
        List<List<Integer>> results = combinationSum(candidates, target);
        for (List<Integer> l : results) {
            System.out.println(l);
        }
    }
}
