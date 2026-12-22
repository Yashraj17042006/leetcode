class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        generateSubsets(0, nums, new ArrayList<>(), result);
        return result;
    }

    private void generateSubsets( int i,int[] nums, List<Integer> temp, List<List<Integer>> result) {
        if (i == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        generateSubsets(i+ 1, nums, temp, result);
        temp.remove(temp.size() - 1);
        generateSubsets(i + 1, nums, temp, result);
    }
}
