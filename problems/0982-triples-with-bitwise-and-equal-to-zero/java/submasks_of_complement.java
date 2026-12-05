class Solution {
    public int countTriplets(int[] nums) {
        int[] pairs = new int[1 << 16]; // pairs[v]: ordered pairs with nums[i] & nums[j] == v
        for (int a : nums) {
            for (int b : nums) {
                pairs[a & b]++;
            }
        }
        int total = 0;
        for (int c : nums) {
            int free = ~c & 0xFFFF; // a pair value works iff all its bits lie where c has zeros
            for (int sub = free; ; sub = (sub - 1) & free) { // every submask of `free`, down to 0
                total += pairs[sub];
                if (sub == 0) {
                    break;
                }
            }
        }
        return total;
    }
}
