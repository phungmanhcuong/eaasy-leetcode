class Solution {
    public int minNumberOfHours(int initialEnergy, int initialExperience, int[] energy, int[] experience) {
        int total = 0;
        for (int e : energy) {
            total += e;
        }
        int hours = Math.max(0, total + 1 - initialEnergy); // energy only goes down, so need the total + 1
        int exp = initialExperience;
        for (int x : experience) {
            if (exp <= x) {
                hours += x + 1 - exp; // train just enough to be strictly above this opponent
                exp = x + 1;
            }
            exp += x; // winning adds their experience
        }
        return hours;
    }
}
