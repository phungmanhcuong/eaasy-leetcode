class Solution {
    public int score(String[] cards, char x) {
        int[] firstX = new int[26]; // "x?" cards by their other letter
        int[] secondX = new int[26]; // "?x" cards by their other letter
        int doubles = 0; // "xx" cards
        for (String c : cards) {
            boolean a = c.charAt(0) == x;
            boolean b = c.charAt(1) == x;
            if (a && b) {
                doubles++;
            } else if (a) {
                firstX[c.charAt(1) - 'a']++;
            } else if (b) {
                secondX[c.charAt(0) - 'a']++;
            }
        }
        int[] left = withDoubles(firstX); // left[s]: pairs on that side when s doubles join it
        int[] right = withDoubles(secondX);
        int best = 0;
        for (int t = 0; t <= doubles; t++) { // t doubles to the "x?" side, the rest to the other
            int a = left[Math.min(t, left.length - 1)];
            int b = right[Math.min(doubles - t, right.length - 1)];
            best = Math.max(best, a + b);
        }
        return best;
    }

    /** For s = 0 .. (cards on this side): pairs when s doubles each take one card (from the most common letter). */
    private int[] withDoubles(int[] counts) {
        int total = 0;
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int c : counts) {
            if (c > 0) {
                heap.add(c);
                total += c;
            }
        }
        int[] res = new int[total + 1];
        int left = total;
        for (int s = 0; s <= total; s++) {
            int top = heap.isEmpty() ? 0 : heap.peek();
            int inside = Math.min(left / 2, left - top); // pairs among the remaining cards
            res[s] = s + inside;
            if (s < total) { // a double takes one card of the most common letter
                int c = heap.poll();
                if (c > 1) {
                    heap.add(c - 1);
                }
                left--;
            }
        }
        return res;
    }
}
