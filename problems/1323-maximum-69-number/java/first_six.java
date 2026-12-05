class Solution {
    public int maximum69Number(int num) {
        char[] d = Integer.toString(num).toCharArray();
        for (int i = 0; i < d.length; i++) {
            if (d[i] == '6') {
                d[i] = '9'; // the leftmost change adds the most value
                break;
            }
        }
        return Integer.parseInt(new String(d));
    }
}
