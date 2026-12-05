class Solution {
    public int repeatedStringMatch(String a, String b) {
        int count = (b.length() + a.length() - 1) / a.length(); // fewest copies with total length >= |b|
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(a);
        }
        if (sb.indexOf(b) >= 0) {
            return count;
        }
        sb.append(a); // b may start late in the first copy and need one more
        return sb.indexOf(b) >= 0 ? count + 1 : -1;
    }
}
