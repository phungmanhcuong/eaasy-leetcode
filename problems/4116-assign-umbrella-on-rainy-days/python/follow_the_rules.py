class Solution:
    def assignUmbrella(self, rain: List[int]) -> List[str]:
        n = len(rain)
        res, alice, bob = [], 0, 0
        for i in range(n):
            alice_needs = i + 1 < n and rain[i] == 1 and rain[i + 1] == 1
            bob_needs = rain[i] == 1
            if alice_needs and (not bob_needs or alice <= bob):  # both: fewer so far, Alice on a tie
                res.append("Alice")
                alice += 1
            elif bob_needs:
                res.append("Bob")
                bob += 1
            else:
                res.append("None")
        return res
