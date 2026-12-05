class Solution {
    public List<Long> maximumEvenSplit(long finalSum) {
        List<Long> res = new ArrayList<>();
        if (finalSum % 2 == 1) {
            return res; // even numbers can only add up to an even sum
        }
        long next = 2;
        long left = finalSum;
        while (left >= next) {
            res.add(next); // the smallest even number not used yet
            left -= next;
            next += 2;
        }
        int last = res.size() - 1;
        res.set(last, res.get(last) + left); // the leftover (smaller than next) joins the largest number
        return res;
    }
}
