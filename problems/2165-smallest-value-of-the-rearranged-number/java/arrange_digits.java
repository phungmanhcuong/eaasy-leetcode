class Solution {
    public long smallestNumber(long num) {
        if (num == 0) {
            return 0;
        }
        char[] d = Long.toString(Math.abs(num)).toCharArray();
        Arrays.sort(d);
        if (num < 0) { // the biggest absolute value is the smallest negative number
            return -Long.parseLong(new StringBuilder(new String(d)).reverse().toString());
        }
        int first = 0;
        while (d[first] == '0') {
            first++;
        }
        char t = d[0];
        d[0] = d[first]; // no leading zero: the smallest non-zero digit goes first
        d[first] = t;
        return Long.parseLong(new String(d));
    }
}
