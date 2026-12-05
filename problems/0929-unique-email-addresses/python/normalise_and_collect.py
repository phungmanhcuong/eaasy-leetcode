class Solution:
    def numUniqueEmails(self, emails: List[str]) -> int:
        seen = set()
        for email in emails:
            local, domain = email.split("@")
            local = local.split("+")[0].replace(".", "")  # cut at the first plus, drop the dots
            seen.add((local, domain))  # the domain is kept as it is
        return len(seen)
