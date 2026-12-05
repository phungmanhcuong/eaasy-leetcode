class Solution:
    def asteroidCollision(self, asteroids: List[int]) -> List[int]:
        stack = []  # survivors so far, in order
        for a in asteroids:
            alive = True
            # a collision needs a right-mover on top and a left-mover arriving
            while alive and a < 0 and stack and stack[-1] > 0:
                top = stack[-1]
                if top < -a:
                    stack.pop()  # the top is smaller: it explodes, the newcomer goes on
                else:
                    if top == -a:
                        stack.pop()  # equal: both explode
                    alive = False
            if alive:
                stack.append(a)
        return stack
