class Solution:
    def getCollisionTimes(self, cars: List[List[int]]) -> List[float]:
        n = len(cars)
        res = [-1.0] * n
        ahead = []  # cars in front that we might still hit, nearest last
        for i in range(n - 1, -1, -1):
            pos, speed = cars[i]
            while ahead:
                j = ahead[-1]
                if speed <= cars[j][1]:
                    ahead.pop()  # not faster than j: we only reach j after j slows down, i.e. after j merges
                    continue
                t = (cars[j][0] - pos) / (speed - cars[j][1])
                if res[j] > 0 and t > res[j]:
                    ahead.pop()  # j merges into the car ahead of it before we arrive
                    continue
                res[i] = t  # we hit j while j still drives at its own speed
                break
            ahead.append(i)
        return res
