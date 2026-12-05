class Solution {
    public boolean haveConflict(String[] event1, String[] event2) {
        // "HH:MM" strings compare in time order; touching end points count as a conflict
        return event1[0].compareTo(event2[1]) <= 0 && event2[0].compareTo(event1[1]) <= 0;
    }
}
