class Solution {
    public String complexNumberMultiply(String num1, String num2) {
        int[] x = parse(num1);
        int[] y = parse(num2);
        int real = x[0] * y[0] - x[1] * y[1]; // ac - bd (because i * i = -1)
        int imag = x[0] * y[1] + x[1] * y[0]; // ad + bc
        return real + "+" + imag + "i";
    }

    /** "a+bi" -> {a, b}; a and b may be negative. */
    private int[] parse(String s) {
        int plus = s.indexOf('+'); // the separator: the only '+' in the string
        int real = Integer.parseInt(s.substring(0, plus));
        int imag = Integer.parseInt(s.substring(plus + 1, s.length() - 1)); // drop the trailing 'i'
        return new int[] {real, imag};
    }
}
