class Solution {
    public int lenLongestFibSubseq(int[] arr) {
        Set<Integer> values = new HashSet<>();
        for (int x : arr) {
            values.add(x);
        }
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int a = arr[i];
                int b = arr[j];
                int length = 2;
                while (values.contains(a + b)) { // the first two terms determine all the others
                    int c = a + b;
                    a = b;
                    b = c;
                    length++;
                }
                if (length >= 3) {
                    best = Math.max(best, length);
                }
            }
        }
        return best;
    }
}
