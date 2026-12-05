class Solution:
    def minimumPerimeter(self, neededApples: int) -> int:
        k = 1  # the square goes from -k to k
        while 2 * k * (k + 1) * (2 * k + 1) < neededApples:
            k += 1
        return 8 * k
