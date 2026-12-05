class Solution:
    def validateStackSequences(self, pushed: List[int], popped: List[int]) -> bool:
        stack = []
        nxt = 0  # index of the next value that has to be popped
        for value in pushed:
            stack.append(value)
            while stack and stack[-1] == popped[nxt]:
                stack.pop()  # it has to leave now: later pushes would bury it
                nxt += 1
        return not stack
