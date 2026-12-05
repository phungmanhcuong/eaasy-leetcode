class Solution:
    def findDuplicate(self, paths: List[str]) -> List[List[str]]:
        by_content = defaultdict(list)  # content -> full paths of the files holding it
        for entry in paths:
            directory, *files = entry.split(" ")
            for f in files:
                name, _, rest = f.partition("(")
                by_content[rest[:-1]].append(f"{directory}/{name}")  # rest[:-1]: drop the closing bracket
        return [group for group in by_content.values() if len(group) > 1]
