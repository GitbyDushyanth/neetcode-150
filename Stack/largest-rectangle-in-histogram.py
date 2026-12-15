class Solution:
    def largestRectangleArea(self, heights: List[int]) -> int:
        n = len(heights)
        nse = self.fnse(heights)
        pse = self.fpse(heights)
        maxArea = 0
        for i in range(0, n):
            maxArea = max(maxArea, heights[i]*(nse[i]-pse[i]-1))

        return maxArea

    def fnse(self, heights: List[int]) -> List[int]:
        n = len(heights)
        st = []
        res = [n] * n
        for i in range(n - 1, -1, -1):
            while st and heights[st[-1]] >= heights[i]:
                st.pop()
            res[i] = n if not st else st[-1]
            st.append(i)
        return res

    def fpse(self, heights: List[int]) -> List[int]:
        n = len(heights)
        st = []
        res = [-1] * n
        for i in range(n):
            while st and heights[st[-1]] >= heights[i]:
                st.pop()
            res[i] = -1 if not st else st[-1]
            st.append(i)
        return res
