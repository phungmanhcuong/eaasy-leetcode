class Solution:
    def asteroidCollision(self, asteroids: List[int]) -> List[int]:
        a = asteroids[:]
        size = 0  # a[:size] is the stack of survivors
        for x in asteroids:
            alive = True
            while alive and x < 0 and size and a[size - 1] > 0:
                if a[size - 1] < -x:
                    size -= 1
                else:
                    if a[size - 1] == -x:
                        size -= 1
                    alive = False
            if alive:
                a[size] = x  # the write position never passes the read position
                size += 1
        return a[:size]
