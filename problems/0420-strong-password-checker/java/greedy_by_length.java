class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();
        boolean lower = false;
        boolean upper = false;
        boolean digit = false;
        for (char c : password.toCharArray()) {
            lower |= Character.isLowerCase(c);
            upper |= Character.isUpperCase(c);
            digit |= Character.isDigit(c);
        }
        int missing = (lower ? 0 : 1) + (upper ? 0 : 1) + (digit ? 0 : 1); // character types to add

        List<Integer> runs = new ArrayList<>(); // lengths of the runs of 3 or more equal characters
        for (int i = 0; i < n; ) {
            int j = i;
            while (j < n && password.charAt(j) == password.charAt(i)) {
                j++;
            }
            if (j - i >= 3) {
                runs.add(j - i);
            }
            i = j;
        }

        if (n < 6) {
            // insertions fix the length; each can also add a missing type and break a run (n < 6: one run at most)
            return Math.max(6 - n, missing);
        }
        if (n <= 20) {
            int replace = 0;
            for (int len : runs) {
                replace += len / 3; // one replacement breaks three equal characters
            }
            return Math.max(replace, missing); // a replacement can supply a missing type at the same time
        }

        int delete = n - 20; // deletions that must happen anyway: use them to shorten runs where it pays most
        int left = delete;
        int[] len = new int[runs.size()];
        for (int i = 0; i < len.length; i++) {
            len[i] = runs.get(i);
        }
        // a run of length L needs L / 3 replacements; deleting (L mod 3) + 1 characters saves one of them.
        // Cheapest first: runs with L mod 3 == 0 (1 deletion), then L mod 3 == 1 (2 deletions), then 3 per saving.
        for (int mod = 0; mod < 2; mod++) {
            for (int i = 0; i < len.length && left > mod; i++) {
                if (len[i] >= 3 && len[i] % 3 == mod) {
                    len[i] -= mod + 1;
                    left -= mod + 1;
                }
            }
        }
        int replace = 0;
        for (int i = 0; i < len.length; i++) {
            if (len[i] >= 3 && left >= 3) {
                int cut = Math.min(left / 3, (len[i] - 2) / 3) * 3; // whole groups of three
                len[i] -= cut;
                left -= cut;
            }
            if (len[i] >= 3) {
                replace += len[i] / 3;
            }
        }
        return delete + Math.max(replace, missing);
    }
}
