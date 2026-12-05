class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        int len2 = s2.length();
        int[] seenAtCopy = new int[len2]; // seenAtCopy[j]: after which copy of s1 the position in s2 was j
        int[] countAtCopy = new int[len2]; // how many s2 had been completed at that time
        Arrays.fill(seenAtCopy, -1);
        int j = 0; // position in s2 waiting to be matched
        int count = 0; // completed copies of s2
        int copy = 0; // copies of s1 consumed
        while (copy < n1) {
            copy++;
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) == s2.charAt(j) && ++j == len2) {
                    j = 0;
                    count++;
                }
            }
            if (seenAtCopy[j] != -1) {
                // the same position in s2 after two different copies: everything in between repeats
                int cycleCopies = copy - seenAtCopy[j];
                int cycleCount = count - countAtCopy[j];
                int cycles = (n1 - copy) / cycleCopies;
                copy += cycles * cycleCopies; // skip whole cycles
                count += cycles * cycleCount;
                Arrays.fill(seenAtCopy, -1); // finish the remaining copies by plain simulation
            } else {
                seenAtCopy[j] = copy;
                countAtCopy[j] = count;
            }
        }
        return count / n2;
    }
}
