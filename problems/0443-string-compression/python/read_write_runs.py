class Solution:
    def compress(self, chars: List[str]) -> int:
        write = 0
        read = 0
        while read < len(chars):
            c = chars[read]
            start = read
            while read < len(chars) and chars[read] == c:
                read += 1  # skip to the end of the run
            chars[write] = c
            write += 1
            length = read - start
            if length > 1:
                for digit in str(length):
                    chars[write] = digit  # the count, one digit per cell
                    write += 1
        return write
