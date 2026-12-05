class Solution {
    public String getEncryptedString(String s, int k) {
        int n = s.length();
        int shift = k % n;
        return s.substring(shift) + s.substring(0, shift); // rotate left by k
    }
}
