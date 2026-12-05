class Solution {
    public long maxPoints(int[] technique1, int[] technique2, int k) {
        int n = technique1.length;
        long total = 0;
        int usingOne = 0;
        List<Integer> losses = new ArrayList<>(); // cost of switching a technique-2 task to technique 1
        for (int i = 0; i < n; i++) {
            if (technique1[i] >= technique2[i]) {
                total += technique1[i];
                usingOne++;
            } else {
                total += technique2[i];
                losses.add(technique2[i] - technique1[i]);
            }
        }
        Collections.sort(losses);
        for (int t = 0; usingOne < k; t++, usingOne++) {
            total -= losses.get(t); // switch the cheapest ones
        }
        return total;
    }
}
