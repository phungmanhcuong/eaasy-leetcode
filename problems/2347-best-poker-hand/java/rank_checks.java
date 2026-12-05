class Solution {
    public String bestHand(int[] ranks, char[] suits) {
        boolean flush = true;
        for (char s : suits) {
            flush &= s == suits[0];
        }
        if (flush) {
            return "Flush";
        }
        int[] count = new int[14];
        int most = 0;
        for (int r : ranks) {
            most = Math.max(most, ++count[r]);
        }
        if (most >= 3) {
            return "Three of a Kind"; // four of a kind also counts as three
        }
        return most == 2 ? "Pair" : "High Card";
    }
}
