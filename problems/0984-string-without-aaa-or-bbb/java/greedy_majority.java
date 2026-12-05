class Solution {
    public String strWithout3a3b(int a, int b) {
        StringBuilder sb = new StringBuilder();
        while (a > 0 || b > 0) {
            int n = sb.length();
            boolean twoSame = n >= 2 && sb.charAt(n - 1) == sb.charAt(n - 2);
            boolean writeA;
            if (twoSame) {
                writeA = sb.charAt(n - 1) == 'b'; // forced: a third equal letter is not allowed
            } else {
                writeA = a >= b; // otherwise reduce the larger pile
            }
            if (writeA) {
                sb.append('a');
                a--;
            } else {
                sb.append('b');
                b--;
            }
        }
        return sb.toString();
    }
}
