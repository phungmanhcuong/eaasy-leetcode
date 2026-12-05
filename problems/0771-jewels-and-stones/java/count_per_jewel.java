class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int count = 0;
        for (char j : jewels.toCharArray()) { // jewel types are distinct: nothing is counted twice
            for (char s : stones.toCharArray()) {
                if (s == j) {
                    count++;
                }
            }
        }
        return count;
    }
}
