class Solution {
    public int numberOfBeams(String[] bank) {
        int beams = 0;
        int prev = 0; // devices in the last non-empty row
        for (String row : bank) {
            int count = 0;
            for (char c : row.toCharArray()) {
                if (c == '1') {
                    count++;
                }
            }
            if (count > 0) {
                beams += prev * count; // every device here links to every device there
                prev = count;
            }
        }
        return beams;
    }
}
