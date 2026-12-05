class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {
        int litres = 0;
        while (mainTank >= 5) {
            mainTank -= 5;
            litres += 5;
            if (additionalTank > 0) {
                additionalTank--;
                mainTank++; // 1 litre is moved over after every 5 used
            }
        }
        return (litres + mainTank) * 10; // 10 km per litre
    }
}
