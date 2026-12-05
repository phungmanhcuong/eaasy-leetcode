class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diff = new int[n + 1]; // a change starts here and is undone after the end
        for (int[] sh : shifts) {
            int d = sh[2] == 1 ? 1 : -1;
            diff[sh[0]] += d;
            diff[sh[1] + 1] -= d;
        }
        StringBuilder sb = new StringBuilder();
        int shift = 0;
        for (int i = 0; i < n; i++) {
            shift += diff[i]; // the total shift for letter i
            int c = ((s.charAt(i) - 'a' + shift) % 26 + 26) % 26;
            sb.append((char) ('a' + c));
        }
        return sb.toString();
    }
}
