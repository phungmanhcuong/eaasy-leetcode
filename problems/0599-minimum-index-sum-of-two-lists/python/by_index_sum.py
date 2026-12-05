class Solution:
    def findRestaurant(self, list1: List[str], list2: List[str]) -> List[str]:
        for total in range(len(list1) + len(list2) - 1):
            res = [
                list1[i]
                for i in range(total + 1)  # all index pairs (i, total - i)
                if i < len(list1) and total - i < len(list2) and list1[i] == list2[total - i]
            ]
            if res:
                return res  # the smallest sum with a match
        return []
