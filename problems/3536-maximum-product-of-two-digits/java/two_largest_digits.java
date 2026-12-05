class Solution {
    public int maxProduct(int n) {
        char[] d = String.valueOf(n).toCharArray();
        Arrays.sort(d);
        int len = d.length;
        return (d[len - 1] - '0') * (d[len - 2] - '0'); // the two largest digits
    }
}
