class Solution:
    def categorizeBox(self, length: int, width: int, height: int, mass: int) -> str:
        bulky = max(length, width, height) >= 10**4 or length * width * height >= 10**9
        heavy = mass >= 100
        return {(True, True): "Both", (True, False): "Bulky", (False, True): "Heavy"}.get((bulky, heavy), "Neither")
