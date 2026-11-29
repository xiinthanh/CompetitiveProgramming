package Leetcode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class Solution {
    /*
     * Return all permutation of nums (n <= 6)
     * n * (n-1) * ... * 1 => n! ways
     * => recursive: O(n^n * n)
     * -10 <= nums[i] <= 10 --> shift 10 --> [0, 20];
     * unique values --> [0, 20] selected flag array
     */
    static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> permutations = new ArrayList<>();
        List<Integer> temp = new LinkedList<>();
        boolean[] selected = new boolean[MAX_VALUE + SHIFT_VALUE + 1];
        recursivePermute(0, nums, selected, temp, permutations);

        return permutations;
    }

    static int SHIFT_VALUE = 10;
    static int MAX_VALUE = 10;

    static int getKey(int value) {
        return (value + SHIFT_VALUE);
    }

    static int getValue(int key) {
        return (key - SHIFT_VALUE);
    }

    static void recursivePermute(int currentLength, int[] nums, boolean[] selected, List<Integer> temp,
            List<List<Integer>> permutations) {
        if (currentLength >= nums.length) {
            permutations.add(new ArrayList<>(temp));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!selected[getKey(nums[i])]) {
                selected[getKey(nums[i])] = true;
                temp.add(nums[i]);

                recursivePermute(currentLength + 1, nums, selected, temp, permutations);

                selected[getKey(nums[i])] = false;
                temp.removeLast();
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 1 };
        List<List<Integer>> permutations = permute(nums);
        for (List<Integer> l : permutations) {
            System.out.println(l);
        }
    }
}
