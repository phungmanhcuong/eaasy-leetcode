class Solution {
    public int countVowelStrings(int n) {
        // C(n + 4, 4): split n letters into counts of a, e, i, o, u
        return (n + 4) * (n + 3) * (n + 2) * (n + 1) / 24;
    }
}
