class Solution:
    def maximumBinaryString(self, binary: str) -> str:
        first = binary.find("0")
        if first == -1:
            return binary  # no zeros: nothing to improve
        zeros = binary.count("0")
        pos = first + zeros - 1  # the only zero that cannot be removed
        return "1" * pos + "0" + "1" * (len(binary) - pos - 1)
