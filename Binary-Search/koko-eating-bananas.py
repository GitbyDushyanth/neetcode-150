class Solution:
    def isValid(self, piles: List[int], h: int, mid: int) -> bool:
        hours = 0
        for i in piles:
            hours += math.ceil(i/mid)
        return hours <= h



    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        n = len(piles)
        l = 1
        r = max(piles)
        ans = r
        while l <= r:
            mid = l + (r - l) // 2
            if self.isValid(piles, h, mid):
                ans = mid
                r = mid - 1
            else:
                l = mid + 1
        return ans
