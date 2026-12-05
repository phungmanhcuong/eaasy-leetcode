class Solution:
    def subdomainVisits(self, cpdomains: List[str]) -> List[str]:
        visits = Counter()
        for entry in cpdomains:
            count, domain = entry.split()
            parts = domain.split(".")
            for i in range(len(parts)):
                visits[".".join(parts[i:])] += int(count)  # the domain itself and every parent domain
        return [f"{count} {domain}" for domain, count in visits.items()]
