class Solution {
    public String largestEven(String s) {
        int last = s.lastIndexOf('2'); // the number must end with a 2
        return last == -1 ? "" : s.substring(0, last + 1);
    }
}
