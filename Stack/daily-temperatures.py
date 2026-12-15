class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        n = len(temperatures)
        res = [0]*n
        st = []
        for i in range(n-1, -1, -1):
            cnt = 1
            while st and st[-1][0] <= temperatures[i]:
                cnt += st.pop()[1]
            res[i] = 0 if not st else cnt
            st.append((temperatures[i], cnt))
        return res
