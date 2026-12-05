class Solution {
    public String smallestString(String s) {
        char[] a = s.toCharArray();
        int i = 0;
        while (i < a.length && a[i] == 'a') {
            i++; // lowering an 'a' would make it 'z': skip them
        }
        if (i == a.length) {
            a[a.length - 1] = 'z'; // all 'a': the change must happen, so make it as late as possible
            return new String(a);
        }
        while (i < a.length && a[i] != 'a') {
            a[i]--; // lower the whole run until the next 'a'
            i++;
        }
        return new String(a);
    }
}
