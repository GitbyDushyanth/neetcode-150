class Solution {
    public void solve(int ind, List<List<Integer>> ans, List<Integer> subset, int[] nums) {
        if(ind >= nums.length){
            ans.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[ind]);
        solve(ind+1, ans, subset, nums);
        subset.remove(subset.size() - 1);
        solve(ind+1, ans, subset, nums);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        solve(0, ans, new ArrayList<>(), nums);
        return ans;
    }
}
