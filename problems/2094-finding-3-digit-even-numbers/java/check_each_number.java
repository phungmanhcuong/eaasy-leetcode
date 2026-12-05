class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int[] have = new int[10];
        for (int d : digits) {
            have[d]++;
        }
        List<Integer> res = new ArrayList<>();
        for (int x = 100; x < 1000; x += 2) { // only even 3-digit numbers
            int[] need = new int[10];
            need[x / 100]++;
            need[x / 10 % 10]++;
            need[x % 10]++;
            boolean ok = true;
            for (int d = 0; d < 10; d++) {
                if (need[d] > have[d]) {
                    ok = false;
                }
            }
            if (ok) {
                res.add(x);
            }
        }
        int[] out = new int[res.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = res.get(i);
        }
        return out;
    }
}
