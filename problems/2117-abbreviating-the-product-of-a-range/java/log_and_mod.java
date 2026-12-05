class Solution {
    public String abbreviateProduct(int left, int right) {
        int twos = 0;
        int fives = 0;
        for (int i = left; i <= right; i++) {
            for (int x = i; x % 2 == 0; x /= 2) {
                twos++;
            }
            for (int x = i; x % 5 == 0; x /= 5) {
                fives++;
            }
        }
        int zeros = Math.min(twos, fives); // each 2 with a 5 makes one trailing zero
        int drop2 = zeros;
        int drop5 = zeros;
        long exact = 1; // the product without its trailing zeros, while it is small
        boolean big = false;
        long last = 1; // the same product mod 100000
        double logSum = 0; // log10 of the full product
        for (int i = left; i <= right; i++) {
            logSum += Math.log10(i);
            long x = i;
            while (drop2 > 0 && x % 2 == 0) {
                x /= 2;
                drop2--;
            }
            while (drop5 > 0 && x % 5 == 0) {
                x /= 5;
                drop5--;
            }
            last = last * x % 100_000;
            if (!big) {
                exact *= x;
                if (exact >= 10_000_000_000L) {
                    big = true; // more than 10 digits: switch to the short form
                }
            }
        }
        if (!big) {
            return exact + "e" + zeros;
        }
        double frac = logSum - Math.floor(logSum); // the leading digits only depend on this part
        long first = (long) Math.floor(Math.pow(10, frac + 4));
        return first + "..." + String.format("%05d", last) + "e" + zeros;
    }
}
