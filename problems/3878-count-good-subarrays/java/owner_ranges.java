class Solution {
    public long countGoodSubarrays(int[] nums) {
        int n = nums.length;
        int[] leftStop = new int[n]; // nearest index to the left that i cannot cover
        int[] rightStop = new int[n]; // nearest index to the right that i cannot cover
        int[] lastBit = new int[31];
        Arrays.fill(lastBit, -1);
        Map<Integer, Integer> lastSame = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int stop = lastSame.getOrDefault(nums[i], -1); // an equal number to the left owns those subarrays
            for (int b = 0; b < 31; b++) {
                if ((nums[i] >> b & 1) == 0) {
                    stop = Math.max(stop, lastBit[b]); // has a bit nums[i] lacks
                }
            }
            leftStop[i] = stop;
            for (int b = 0; b < 31; b++) {
                if ((nums[i] >> b & 1) == 1) {
                    lastBit[b] = i;
                }
            }
            lastSame.put(nums[i], i);
        }
        int[] nextBit = new int[31];
        Arrays.fill(nextBit, n);
        for (int i = n - 1; i >= 0; i--) {
            int stop = n;
            for (int b = 0; b < 31; b++) {
                if ((nums[i] >> b & 1) == 0) {
                    stop = Math.min(stop, nextBit[b]);
                }
            }
            rightStop[i] = stop;
            for (int b = 0; b < 31; b++) {
                if ((nums[i] >> b & 1) == 1) {
                    nextBit[b] = i;
                }
            }
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (long) (i - leftStop[i]) * (rightStop[i] - i); // choices of left end times right end
        }
        return total;
    }
}
