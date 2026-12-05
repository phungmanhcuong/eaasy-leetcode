class Solution {
    public String maximumBinaryString(String binary) {
        int first = binary.indexOf('0');
        if (first == -1) {
            return binary; // no zeros: nothing to improve
        }
        int zeros = 0;
        for (char c : binary.toCharArray()) {
            if (c == '0') {
                zeros++;
            }
        }
        char[] res = new char[binary.length()];
        Arrays.fill(res, '1');
        res[first + zeros - 1] = '0'; // the only zero that cannot be removed
        return new String(res);
    }
}
