class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int ones = 0;
        List<Integer> zeroBlocks = new ArrayList<>(); // sizes of the 0 blocks, left to right
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            if (s.charAt(i) == '1') {
                ones += j - i;
            } else {
                zeroBlocks.add(j - i);
            }
            i = j;
        }
        int gain = 0;
        for (int t = 0; t + 1 < zeroBlocks.size(); t++) {
            gain = Math.max(gain, zeroBlocks.get(t) + zeroBlocks.get(t + 1)); // two neighbouring 0 blocks
        }
        return ones + gain;
    }
}
