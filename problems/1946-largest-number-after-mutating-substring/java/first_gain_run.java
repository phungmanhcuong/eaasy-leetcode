class Solution {
    public String maximumNumber(String num, int[] change) {
        char[] d = num.toCharArray();
        int i = 0;
        while (i < d.length && change[d[i] - '0'] <= d[i] - '0') {
            i++; // no gain yet: leave these digits alone
        }
        while (i < d.length && change[d[i] - '0'] >= d[i] - '0') {
            d[i] = (char) ('0' + change[d[i] - '0']); // gain or no loss: keep the run going
            i++;
        }
        return new String(d);
    }
}
