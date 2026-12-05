class Solution {
    public int[] avoidFlood(int[] rains) {
        int n = rains.length;
        int[] res = new int[n];
        Map<Integer, Integer> lastRain = new HashMap<>(); // full lake -> the day it last rained there
        TreeSet<Integer> dryDays = new TreeSet<>(); // dry days not used yet
        for (int i = 0; i < n; i++) {
            int lake = rains[i];
            if (lake == 0) {
                dryDays.add(i);
                res[i] = 1; // a placeholder: drying any lake is allowed, even an empty one
                continue;
            }
            res[i] = -1;
            Integer last = lastRain.get(lake);
            if (last != null) {
                Integer day = dryDays.higher(last); // the first unused dry day after the lake filled up
                if (day == null) {
                    return new int[0]; // nothing can save this lake
                }
                res[day] = lake;
                dryDays.remove(day);
            }
            lastRain.put(lake, i);
        }
        return res;
    }
}
