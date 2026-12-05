class Solution:
    def distanceTraveled(self, mainTank: int, additionalTank: int) -> int:
        litres = 0
        while mainTank >= 5:
            mainTank -= 5
            litres += 5
            if additionalTank:
                additionalTank -= 1
                mainTank += 1  # 1 litre is moved over after every 5 used
        return (litres + mainTank) * 10  # 10 km per litre
