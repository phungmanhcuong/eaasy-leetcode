class Solution extends SolBase {
    public int rand10() {
        while (true) {
            int index = (rand7() - 1) * 7 + rand7(); // uniform in 1..49: a cell of a 7 x 7 table
            if (index <= 40) { // 40 is the largest multiple of 10 that fits
                return (index - 1) % 10 + 1; // each of 1..10 gets exactly four of the 40 cells
            }
            // 41..49: using them would favour some results; throw the pair away and draw again
        }
    }
}
