class Solution {
    public int makeStringGood(String s) {
        int[] count = new int[26];
        int top = 0;
        for (char c : s.toCharArray()) {
            top = Math.max(top, ++count[c - 'a']);
        }
        int best = Integer.MAX_VALUE;
        for (int t = 1; t <= top; t++) { // every letter ends with 0 or t copies
            // costZero / costT: best cost so far if the previous letter ended with 0 / t copies
            // spareZero / spareT: how many copies that previous letter can pass on to this one
            int costZero = 0;
            int costT = Integer.MAX_VALUE / 2;
            int spareZero = 0;
            int spareT = 0;
            for (int i = 0; i < 26; i++) {
                int c = count[i];
                // this letter ends with 0: all c copies go (deleted or passed on), cost c
                int newZero = Math.min(costZero, costT) + c;
                // this letter ends with t
                int newT;
                if (c >= t) {
                    newT = Math.min(costZero, costT) + (c - t); // the extras go
                } else {
                    int fromZero = costZero + Math.max(0, t - c - spareZero); // passed-on copies fill the gap
                    int fromT = costT + Math.max(0, t - c - spareT);
                    newT = Math.min(fromZero, fromT);
                }
                spareZero = c; // a letter that ends with 0 can pass on all its copies
                spareT = Math.max(0, c - t); // a letter that ends with t can pass on its extras
                costZero = newZero;
                costT = newT;
            }
            best = Math.min(best, Math.min(costZero, costT));
        }
        return best;
    }
}
