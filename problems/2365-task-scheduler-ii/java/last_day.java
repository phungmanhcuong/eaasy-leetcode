class Solution {
    public long taskSchedulerII(int[] tasks, int space) {
        Map<Integer, Long> last = new HashMap<>(); // task type -> the day it last ran
        long day = 0;
        for (int t : tasks) {
            day++; // the next day...
            Long prev = last.get(t);
            if (prev != null) {
                day = Math.max(day, prev + space + 1); // ...unless this type needs more rest
            }
            last.put(t, day);
        }
        return day;
    }
}
