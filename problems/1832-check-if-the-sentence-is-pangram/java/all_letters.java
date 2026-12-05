class Solution {
    public boolean checkIfPangram(String sentence) {
        int seen = 0; // one bit per letter
        for (char c : sentence.toCharArray()) {
            seen |= 1 << (c - 'a');
        }
        return seen == (1 << 26) - 1; // all 26 bits set
    }
}
