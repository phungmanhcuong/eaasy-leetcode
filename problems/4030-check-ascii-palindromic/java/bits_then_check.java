class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder bits = new StringBuilder();
        for (char c : s.toCharArray()) {
            String b = Integer.toBinaryString(c);
            bits.append("0".repeat(8 - b.length())).append(b); // 8 bits with leading zeros
        }
        String t = bits.toString();
        return t.equals(bits.reverse().toString());
    }
}
