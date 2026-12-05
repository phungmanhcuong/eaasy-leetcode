class Solution:
    def removeSubfolders(self, folder: List[str]) -> List[str]:
        res = []
        for f in sorted(folder):  # a parent sorts directly before all of its sub-folders
            if not res or not f.startswith(res[-1] + "/"):
                res.append(f)
        return res
