class Solution:
    def reorderLogFiles(self, logs: List[str]) -> List[str]:
        letters, digits = [], []
        for log in logs:
            identifier, content = log.split(" ", 1)
            if content[0].isdigit():
                digits.append(log)
            else:
                letters.append((content, identifier, log))  # sort key: content first, then identifier
        return [log for _, _, log in sorted(letters)] + digits  # digit-logs keep their original order
