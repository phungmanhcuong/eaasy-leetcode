import java.util.ArrayList;
import java.util.List;

final class Kmp {
    /** pi[i] = length of the longest proper prefix of s[0..i] that is also its suffix. */
    static int[] prefixFunction(String s) {
        int[] pi = new int[s.length()];
        for (int i = 1; i < s.length(); i++) {
            int k = pi[i - 1];
            while (k > 0 && s.charAt(i) != s.charAt(k)) {
                k = pi[k - 1]; // fall back to the next shorter border
            }
            if (s.charAt(i) == s.charAt(k)) {
                k++;
            }
            pi[i] = k;
        }
        return pi;
    }

    /** Start indexes of every match of a non-empty pattern in text. */
    static List<Integer> findAll(String text, String pattern) {
        int m = pattern.length();
        int[] pi = prefixFunction(pattern + '\0' + text); // '\0' never matches, so borders stay inside the pattern
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < pi.length; i++) {
            if (pi[i] == m) {
                res.add(i - 2 * m);
            }
        }
        return res;
    }

    /** z[i] = length of the longest common prefix of s and s.substring(i); z[0] = s.length(). */
    static int[] zFunction(String s) {
        int n = s.length();
        int[] z = new int[n];
        if (n > 0) {
            z[0] = n;
        }
        for (int i = 1, l = 0, r = 0; i < n; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]); // reuse what the box [l, r) already matched
            }
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
        }
        return z;
    }
}
