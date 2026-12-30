class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> dq = new ArrayDeque<>();
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.removeLast();
            }
            dq.offerLast(i); // Changed from dq.push(i)
            
            if (i >= k - 1) {
                ans.add(nums[dq.peekFirst()]); // Changed from dq.peekFirst()
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();

    }
}
