class Solution:
    def oddEvenJumps(self, arr: List[int]) -> int:
        n = len(arr)

        def next_to_the_right(order: List[int]) -> List[int]:
            """For indices listed by preference: the first later-listed index that lies to the right."""
            res = [-1] * n
            stack = []  # indices still waiting, decreasing from bottom to top
            for i in order:
                while stack and stack[-1] < i:
                    res[stack.pop()] = i  # i is the next index in sorted order that is to the right
                stack.append(i)
            return res

        # odd jump: the smallest value >= arr[i] to the right, leftmost on ties
        higher = next_to_the_right(sorted(range(n), key=lambda i: (arr[i], i)))
        # even jump: the largest value <= arr[i] to the right, leftmost on ties
        lower = next_to_the_right(sorted(range(n), key=lambda i: (-arr[i], i)))

        odd = [False] * n  # can the end be reached from i if the next jump is odd-numbered
        even = [False] * n
        odd[-1] = even[-1] = True
        for i in range(n - 2, -1, -1):
            odd[i] = higher[i] >= 0 and even[higher[i]]
            even[i] = lower[i] >= 0 and odd[lower[i]]
        return sum(odd)  # a start makes its first jump as jump number 1
