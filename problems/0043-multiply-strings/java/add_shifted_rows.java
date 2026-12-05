class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }
        String total = "0";
        for (int j = num2.length() - 1; j >= 0; j--) {
            int d = num2.charAt(j) - '0';
            // one row of the school method: num1 * d, followed by as many zeros as the digit's position
            StringBuilder row = new StringBuilder();
            row.append("0".repeat(num2.length() - 1 - j));
            int carry = 0;
            for (int i = num1.length() - 1; i >= 0; i--) {
                int prod = (num1.charAt(i) - '0') * d + carry;
                row.append(prod % 10);
                carry = prod / 10;
            }
            if (carry > 0) {
                row.append(carry);
            }
            total = add(total, row.reverse().toString());
        }
        return total;
    }

    /** Adds two non-negative decimal strings (problem 415). */
    private String add(String a, String b) {
        StringBuilder res = new StringBuilder();
        int carry = 0;
        for (int i = a.length() - 1, j = b.length() - 1; i >= 0 || j >= 0 || carry > 0; i--, j--) {
            int sum = carry + (i >= 0 ? a.charAt(i) - '0' : 0) + (j >= 0 ? b.charAt(j) - '0' : 0);
            res.append(sum % 10);
            carry = sum / 10;
        }
        return res.reverse().toString();
    }
}
