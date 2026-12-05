class Solution {
    public String reformatNumber(String number) {
        String digits = number.replaceAll("[^0-9]", "");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (digits.length() - i > 4) { // blocks of 3 while more than 4 digits are left
            sb.append(digits, i, i + 3).append('-');
            i += 3;
        }
        int left = digits.length() - i;
        if (left == 4) {
            sb.append(digits, i, i + 2).append('-').append(digits, i + 2, i + 4); // 4 digits: 2 + 2
        } else {
            sb.append(digits.substring(i)); // 2 or 3 digits: one block
        }
        return sb.toString();
    }
}
