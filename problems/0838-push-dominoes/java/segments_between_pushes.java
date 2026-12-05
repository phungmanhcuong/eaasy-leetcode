class Solution {
    public String pushDominoes(String dominoes) {
        // sentinels: an L on the far left and an R on the far right never change anything inside
        char[] d = ("L" + dominoes + "R").toCharArray();
        int prev = 0; // index of the last pushed domino (or the left sentinel)
        for (int i = 1; i < d.length; i++) {
            if (d[i] == '.') {
                continue;
            }
            if (d[prev] == d[i]) {
                Arrays.fill(d, prev + 1, i, d[i]); // L...L or R...R: everything between follows
            } else if (d[prev] == 'R') { // R...L: they fall towards each other
                for (int lo = prev + 1, hi = i - 1; lo < hi; lo++, hi--) {
                    d[lo] = 'R';
                    d[hi] = 'L'; // if the gap is odd, the middle domino stays upright
                }
            } // L...R: nothing between them moves
            prev = i;
        }
        return new String(d, 1, d.length - 2);
    }
}
