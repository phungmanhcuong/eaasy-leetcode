class CombinationIterator {
    private final String chars;
    private final int[] idx; // indices of the next combination to return
    private boolean has = true;

    public CombinationIterator(String characters, int combinationLength) {
        chars = characters;
        idx = new int[combinationLength];
        for (int i = 0; i < combinationLength; i++) {
            idx[i] = i; // the first combination: the first k letters
        }
    }

    public String next() {
        StringBuilder sb = new StringBuilder();
        for (int i : idx) {
            sb.append(chars.charAt(i));
        }
        int k = idx.length;
        int n = chars.length();
        int i = k - 1;
        while (i >= 0 && idx[i] == n - k + i) {
            i--; // this position is already as far right as it can go
        }
        if (i < 0) {
            has = false; // that was the last combination
        } else {
            idx[i]++;
            for (int j = i + 1; j < k; j++) {
                idx[j] = idx[j - 1] + 1; // the positions after it restart right behind it
            }
        }
        return sb.toString();
    }

    public boolean hasNext() {
        return has;
    }
}
