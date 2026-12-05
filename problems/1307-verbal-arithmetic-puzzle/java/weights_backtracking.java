class Solution {
    private int[] weight;
    private boolean[] noZero;
    private int[] order; // letters, largest |weight| first
    private long[] restAbs; // restAbs[i]: sum of |weight| of the letters from position i on
    private boolean[] usedDigit = new boolean[10];

    public boolean isSolvable(String[] words, String result) {
        weight = new int[26];
        noZero = new boolean[26];
        boolean[] present = new boolean[26];
        for (String w : words) {
            add(w, 1, present);
        }
        add(result, -1, present);
        List<Integer> letters = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            if (present[c]) {
                letters.add(c);
            }
        }
        letters.sort((a, b) -> Math.abs(weight[b]) - Math.abs(weight[a]));
        order = new int[letters.size()];
        for (int i = 0; i < order.length; i++) {
            order[i] = letters.get(i);
        }
        restAbs = new long[order.length + 1];
        for (int i = order.length - 1; i >= 0; i--) {
            restAbs[i] = restAbs[i + 1] + Math.abs(weight[order[i]]);
        }
        return search(0, 0);
    }

    /** Add the place values of a word (sign +1 for summands, -1 for the result) to its letters' weights. */
    private void add(String w, int sign, boolean[] present) {
        int place = 1;
        for (int i = w.length() - 1; i >= 0; i--) {
            int c = w.charAt(i) - 'A';
            weight[c] += sign * place;
            present[c] = true;
            place *= 10;
        }
        if (w.length() > 1) {
            noZero[w.charAt(0) - 'A'] = true; // a number has no leading zero
        }
    }

    private boolean search(int i, long sum) {
        if (Math.abs(sum) > 9 * restAbs[i]) {
            return false; // the remaining letters cannot bring the sum back to zero
        }
        if (i == order.length) {
            return sum == 0;
        }
        int c = order[i];
        for (int d = noZero[c] ? 1 : 0; d <= 9; d++) {
            if (!usedDigit[d]) {
                usedDigit[d] = true;
                boolean ok = search(i + 1, sum + (long) weight[c] * d);
                usedDigit[d] = false;
                if (ok) {
                    return true;
                }
            }
        }
        return false;
    }
}
