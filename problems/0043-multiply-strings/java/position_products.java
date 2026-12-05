class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }
        int m = num1.length();
        int n = num2.length();
        int[] digits = new int[m + n]; // the product has at most m + n digits; index 0 is the highest
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                // digit i times digit j lands on positions i + j (tens) and i + j + 1 (ones)
                int sum = (num1.charAt(i) - '0') * (num2.charAt(j) - '0') + digits[i + j + 1];
                digits[i + j + 1] = sum % 10;
                digits[i + j] += sum / 10;
            }
        }
        StringBuilder res = new StringBuilder();
        for (int d : digits) {
            if (res.length() > 0 || d != 0) { // skip the leading zero, if any
                res.append(d);
            }
        }
        return res.toString();
    }
}
