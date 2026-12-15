class Solution:
    def largestRectangleArea(self, heights: List[int]) -> int:
        # Append a sentinel 0 to force all remaining bars in the stack to pop at the end
        heights.append(0)
        stack = [-1]  # Sentinel index -1 acts as the left boundary for the first bar
        max_area = 0
        
        for i, h in enumerate(heights):
            # When we see a bar shorter than the bar at the top of the stack,
            # we have found the Next Smaller Element (index i) for the stack's top.
            while heights[stack[-1]] > h:
                height = heights[stack.pop()]
                # The new stack[-1] is guaranteed to be the Previous Smaller Element
                width = i - stack[-1] - 1
                max_area = max(max_area, height * width)
            stack.append(i)
            
        heights.pop()  # Restore the input array to avoid mutating caller data
        return max_area
