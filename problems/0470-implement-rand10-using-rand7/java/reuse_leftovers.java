class Solution extends SolBase {
    public int rand10() {
        while (true) {
            int index = (rand7() - 1) * 7 + rand7(); // uniform in 1..49
            if (index <= 40) {
                return (index - 1) % 10 + 1;
            }
            int left = index - 40; // rejected, but still uniform in 1..9: use it as the "row" of the next table
            index = (left - 1) * 7 + rand7(); // uniform in 1..63
            if (index <= 60) {
                return (index - 1) % 10 + 1;
            }
            left = index - 60; // uniform in 1..3
            index = (left - 1) * 7 + rand7(); // uniform in 1..21
            if (index <= 20) {
                return (index - 1) % 10 + 1;
            }
            // 21: one value left, nothing to reuse; start over
        }
    }
}
