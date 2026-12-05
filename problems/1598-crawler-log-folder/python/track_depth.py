class Solution:
    def minOperations(self, logs: List[str]) -> int:
        depth = 0
        for log in logs:
            if log == "../":
                depth = max(0, depth - 1)  # cannot go above the main folder
            elif log != "./":
                depth += 1  # into a child folder
        return depth  # one "../" per level brings us back
