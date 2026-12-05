class Solution {
    public int numDifferentIntegers(String word) {
        Set<String> seen = new HashSet<>();
        int i = 0;
        while (i < word.length()) {
            if (!Character.isDigit(word.charAt(i))) {
                i++;
                continue;
            }
            int j = i;
            while (j < word.length() && Character.isDigit(word.charAt(j))) {
                j++;
            }
            int start = i;
            while (start < j - 1 && word.charAt(start) == '0') {
                start++; // "001" and "1" are the same number
            }
            seen.add(word.substring(start, j)); // kept as text: the number can be too long for a long
            i = j;
        }
        return seen.size();
    }
}
