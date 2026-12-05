class Solution {
    public int[] threeEqualParts(int[] arr) {
        int n = arr.length;
        int ones = 0;
        for (int b : arr) {
            ones += b;
        }
        if (ones % 3 != 0) {
            return new int[] {-1, -1};
        }
        if (ones == 0) {
            return new int[] {0, n - 1}; // every part is zero
        }
        int k = ones / 3;
        // the positions of the first 1 of each part: the 1st, (k+1)-th and (2k+1)-th one
        int first = -1;
        int second = -1;
        int third = -1;
        int seen = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                seen++;
                if (seen == 1) {
                    first = i;
                } else if (seen == k + 1) {
                    second = i;
                } else if (seen == 2 * k + 1) {
                    third = i;
                }
            }
        }
        // the third part runs to the end of the array: the other two must repeat it bit by bit
        while (third < n && arr[first] == arr[second] && arr[second] == arr[third]) {
            first++;
            second++;
            third++;
        }
        if (third < n) {
            return new int[] {-1, -1};
        }
        return new int[] {first - 1, second}; // the first part ends before `first`, the third starts at `second`
    }
}
