package Leetcode;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    /*
     * store: leftMost[r] = smallest value l s.t. [l, r] exists in nums[0..i-1]
     * rightMost[l] = biggest value r s.t. [l, r] exists in nums[0..i-1]
     * => at i: nums[i] can contribute: leftMost[nums[i] - 1], nums[i],
     * rightMost[nums[i] + 1]
     * => update: leftMost[rightMost[nums[i] + 1]]
     * rightMost[leftMost[nums[i] - 1]]
     */
    public static int longestConsecutive(int[] nums) {
        int result = 0;
        Map<Integer, Integer> leftMost = new HashMap<>(), rightMost = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int l = nums[i], r = nums[i];
            if (leftMost.containsKey(nums[i] - 1)) {
                l = leftMost.get(nums[i] - 1);
            }
            if (rightMost.containsKey(nums[i] + 1)) {
                r = rightMost.get(nums[i] + 1);
            }

            result = Math.max(result, r - l + 1);

            leftMost.merge(r, l, Integer::min);
            rightMost.merge(l, r, Integer::max);
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        int[] nums = new int[] { 0, 3, 7, 2, 5, 8, 4, 6, 0, 1 };

        System.out.println(bestSolution(nums));
    }

    static int bestSolution(int[] nums) throws IOException {
        Set<Integer> set = new HashSet<>(), visited = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int longestConsecutiveSequence = 0;
        for (int num : nums) {
            // check if num is the start of the sequence
            if (!set.contains(num - 1) && !visited.contains(num)) {
                visited.add(num);

                // check num + 1, num + 2, ...
                int sequenceLength = 1;
                int currentValue = num;
                while (set.contains(currentValue + 1)) {
                    currentValue += 1;
                    sequenceLength += 1;
                }
                longestConsecutiveSequence = Math.max(longestConsecutiveSequence, sequenceLength);
            }
        }
        return longestConsecutiveSequence;
    }
}