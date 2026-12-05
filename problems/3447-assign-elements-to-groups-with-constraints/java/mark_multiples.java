class Solution {
    public int[] assignElements(int[] groups, int[] elements) {
        int maxG = 0;
        for (int g : groups) {
            maxG = Math.max(maxG, g);
        }
        int[] owner = new int[maxG + 1]; // owner[v]: smallest element index that divides v
        Arrays.fill(owner, -1);
        boolean[] done = new boolean[100_001];
        for (int j = 0; j < elements.length; j++) {
            int e = elements[j];
            if (e > maxG || done[e]) {
                continue; // a repeated value: its first index already marked everything
            }
            done[e] = true;
            for (int v = e; v <= maxG; v += e) {
                if (owner[v] == -1) {
                    owner[v] = j;
                }
            }
        }
        int[] res = new int[groups.length];
        for (int i = 0; i < groups.length; i++) {
            res[i] = owner[groups[i]];
        }
        return res;
    }
}
