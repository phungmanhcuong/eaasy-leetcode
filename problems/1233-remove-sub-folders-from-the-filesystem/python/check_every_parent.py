class Solution:
    def removeSubfolders(self, folder: List[str]) -> List[str]:
        all_folders = set(folder)
        res = []
        for f in folder:
            parts = f.split("/")  # the first part is empty: the path starts with a slash
            # every proper prefix made of whole components is a parent path
            parents = ("/".join(parts[:k]) for k in range(2, len(parts)))
            if not any(p in all_folders for p in parents):
                res.append(f)
        return res
