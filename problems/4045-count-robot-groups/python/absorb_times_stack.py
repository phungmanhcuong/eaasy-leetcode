from fractions import Fraction


class Solution:
    def countGroups(self, position: List[int], speed: List[int], distance: int) -> int:
        gone = {}  # robot -> time it merges into the group ahead (as a Fraction); missing = never
        stack = []  # robots ahead that may still be fronts, nearest on top
        groups = 0
        for i in range(len(position) - 1, -1, -1):
            while stack:
                j = stack[-1]
                gap = position[j] - position[i]
                if gap <= distance:
                    catch = Fraction(0)
                elif speed[i] > speed[j]:
                    catch = Fraction(gap - distance, speed[i] - speed[j])
                else:
                    catch = None  # never
                if catch is not None and (j not in gone or catch <= gone[j]):  # before j vanishes
                    gone[i] = catch
                    break
                stack.pop()  # j vanishes first: from then on the front ahead is the robot below it
            if i not in gone:
                groups += 1  # never merges: it leads a final group
            stack.append(i)
        return groups
