class Solution {
    public boolean checkRecord(String s) {
        boolean fewAbsences = s.indexOf('A') == s.lastIndexOf('A'); // at most one 'A'
        return fewAbsences && !s.contains("LLL");
    }
}
