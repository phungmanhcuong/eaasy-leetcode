class Solution {
    public String lexSmallestAfterDeletion(String s) {
        int[] left = new int[26]; // copies not looked at yet
        for (char c : s.toCharArray()) {
            left[c - 'a']++;
        }
        int[] kept = new int[26]; // copies on the stack
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            left[c - 'a']--;
            while (st.length() > 0) {
                char top = st.charAt(st.length() - 1);
                if (top > c && kept[top - 'a'] + left[top - 'a'] > 1) { // a bigger letter with a spare copy
                    st.deleteCharAt(st.length() - 1);
                    kept[top - 'a']--;
                } else {
                    break;
                }
            }
            st.append(c);
            kept[c - 'a']++;
        }
        while (st.length() > 0 && kept[st.charAt(st.length() - 1) - 'a'] > 1) { // a shorter prefix is smaller
            kept[st.charAt(st.length() - 1) - 'a']--;
            st.deleteCharAt(st.length() - 1);
        }
        return st.toString();
    }
}
