class Solution {
    public boolean checkRecord(String s) {
        int absences = 0;
        int lateRun = 0; // consecutive late days ending at the current day
        for (char c : s.toCharArray()) {
            if (c == 'L') {
                if (++lateRun >= 3) {
                    return false;
                }
            } else {
                lateRun = 0;
                if (c == 'A' && ++absences >= 2) {
                    return false;
                }
            }
        }
        return true;
    }
}
