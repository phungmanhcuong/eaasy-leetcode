class Solution {
    public int numberOfWeakCharacters(int[][] properties) {
        int[][] p = properties.clone();
        // strongest attack first; for equal attack the lower defense first, so equals never count as stronger
        Arrays.sort(p, (a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]);
        int weak = 0;
        int bestDefense = 0; // the highest defense among characters with a higher attack
        for (int[] c : p) {
            if (c[1] < bestDefense) {
                weak++;
            }
            bestDefense = Math.max(bestDefense, c[1]);
        }
        return weak;
    }
}
