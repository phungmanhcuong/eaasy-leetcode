class Solution {
    public List<Integer> splitIntoFibonacci(String num) {
        int n = num.length();
        for (int i = 1; i <= Math.min(10, n); i++) { // the first number is num[0..i)
            if (i > 1 && num.charAt(0) == '0') {
                break; // a leading zero is allowed only for the number 0
            }
            long first = Long.parseLong(num.substring(0, i));
            if (first > Integer.MAX_VALUE) {
                break;
            }
            for (int j = i + 1; j <= Math.min(i + 10, n); j++) { // the second number is num[i..j)
                if (j - i > 1 && num.charAt(i) == '0') {
                    break;
                }
                long second = Long.parseLong(num.substring(i, j));
                if (second > Integer.MAX_VALUE) {
                    break;
                }
                List<Integer> seq = extend(num, j, first, second);
                if (seq != null) {
                    return seq;
                }
            }
        }
        return new ArrayList<>();
    }

    /** With the first two numbers fixed, every further number is forced: it only has to appear next. */
    private List<Integer> extend(String num, int pos, long a, long b) {
        List<Integer> seq = new ArrayList<>();
        seq.add((int) a);
        seq.add((int) b);
        while (pos < num.length()) {
            long c = a + b;
            if (c > Integer.MAX_VALUE) {
                return null;
            }
            String s = Long.toString(c);
            if (!num.startsWith(s, pos)) {
                return null;
            }
            seq.add((int) c);
            pos += s.length();
            a = b;
            b = c;
        }
        return seq.size() >= 3 ? seq : null;
    }
}
