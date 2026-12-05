class Solution:
    def validateStackSequences(self, pushed: List[int], popped: List[int]) -> bool:
        stack = pushed[:]  # cells [0, size) hold the stack; in an interview: pushed itself
        size = nxt = 0
        for value in pushed:
            stack[size] = value  # writes never overtake the read position
            size += 1
            while size and stack[size - 1] == popped[nxt]:
                size -= 1
                nxt += 1
        return size == 0
