package Leetcode;

class Solution {
    /*
     * Let lis[j] be the length of the LIS that ends at position j.
     * In a position i: need to find j < i s.t. nums[j] < nums[i] and lis[j] is
     * maximum.
     *** Idea 1: update lis[nums[j]] by value, at position i: use ST to find max
     * lis[-inf ... nums[j]-1] in O(logn)
     * Pros: O(nlogn)
     * Cons: Depends on the value range of nums => sort an calibrate values => cost
     * memory
     *
     *** Idea 2: let endValue[l] be the minimum value of the IS of length l,
     * we can have: endValue[1] < endValue[2] < ...
     * At position i: find the maximum l s.t. endValue[l] < nums[i]
     * then we have a new IS of length l+1 => update endValue[l+1]
     * still O(nlogn)
     * only O(n) memory usage
     * maintain LIS => binary search [0..LIS]
     */
    public static int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] endValue = new int[n + 1];
        int LIS = 0;

        endValue[0] = -Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            endValue[i] = Integer.MAX_VALUE;
        }
        for (int i = 0; i < n; i++) {
            int low = 0, high = LIS;
            while (low < high) {
                int mid = low + (high - low + 1) / 2;
                if (endValue[mid] < nums[i]) {
                    low = mid;
                } else {
                    high = mid - 1;
                }
            }
            // System.out.println(low);
            LIS = Math.max(LIS, low + 1);
            endValue[low + 1] = Math.min(endValue[low + 1], nums[i]);
        }
        return LIS;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 7, 7, 7, 7, 7, 7, 7 };
        System.out.println(lengthOfLIS(nums));
    }
}
