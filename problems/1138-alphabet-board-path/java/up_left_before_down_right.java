class Solution {
    public String alphabetBoardPath(String target) {
        StringBuilder sb = new StringBuilder();
        int r = 0;
        int c = 0;
        for (char ch : target.toCharArray()) {
            int nr = (ch - 'a') / 5;
            int nc = (ch - 'a') % 5;
            // leaving z: go up first; reaching z: go left first. The order U, L, D, R satisfies both.
            for (int i = nr; i < r; i++) {
                sb.append('U');
            }
            for (int i = nc; i < c; i++) {
                sb.append('L');
            }
            for (int i = r; i < nr; i++) {
                sb.append('D');
            }
            for (int i = c; i < nc; i++) {
                sb.append('R');
            }
            sb.append('!');
            r = nr;
            c = nc;
        }
        return sb.toString();
    }
}
