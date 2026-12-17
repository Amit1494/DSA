class Solution {
    /**
     * Finds the length of the longest arithmetic (equal-difference) subarray,
     * allowing at most one element to be modified to an arbitrary value.
     */
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // diff[i] holds the difference between nums[i] and its previous element.
        // diff[0] is unused (kept as 0).
        int[] diff = new int[n];
        for (int i = 1; i < n; i++) {
            diff[i] = nums[i] - nums[i - 1];
        }

        // prefixRun[i]: length of the longest arithmetic run ENDING at index i.
        // suffixRun[i]: length of the longest arithmetic run STARTING at index i.
        int[] prefixRun = new int[n];
        int[] suffixRun = new int[n];
        Arrays.fill(prefixRun, 2);
        Arrays.fill(suffixRun, 2);
        prefixRun[0] = 1;        // a single element forms a run of length 1
        suffixRun[n - 1] = 1;

        // Extend prefix runs from left to right: if the current difference
        // equals the previous difference, the run grows by one.
        for (int i = 2; i < n; i++) {
            if (diff[i] == diff[i - 1]) {
                prefixRun[i] = prefixRun[i - 1] + 1;
            }
        }

        // Extend suffix runs from right to left using the same idea.
        for (int i = n - 3; i >= 0; i--) {
            if (diff[i + 1] == diff[i + 2]) {
                suffixRun[i] = suffixRun[i + 1] + 1;
            }
        }

        // The answer is at least 3 (we can always make any 3 elements arithmetic
        // by changing one of them, assuming n >= 3).
        int ans = 3;

        for (int i = 0; i < n; i++) {
            // Case 1: pure runs that pass through / touch index i, no modification.
            ans = Math.max(ans, Math.max(prefixRun[i], suffixRun[i]));

            // Case 2: change the element just after a prefix run ending at i-1,
            // (or before a suffix run) to extend it by one slot.
            if (i > 0) {
                ans = Math.max(ans, prefixRun[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, suffixRun[i + 1] + 1);
            }

            // Case 3: change nums[i] itself so the left side and right side
            // can be merged into one arithmetic sequence. For that, the gap
            // (nums[i+1] - nums[i-1]) must be split evenly, i.e. be even.
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int half = gap / 2;          // the required common difference
                    int merged = 3;              // i-1, i (modified), i+1

                    // If the left run's difference matches half, attach it.
                    if (i > 1 && half == diff[i - 1]) {
                        merged += prefixRun[i - 1] - 1;
                    }
                    // If the right run's difference matches half, attach it.
                    if (i < n - 2 && half == diff[i + 2]) {
                        merged += suffixRun[i + 1] - 1;
                    }
                    ans = Math.max(ans, merged);
                }
            }
        }

        return ans;
    }
}
