class Solution {
    public int minOperations(int[] nums, int[] target) {
        int n = nums.length;

        Map<Integer, List<Integer>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {

        if (nums[i] != target[i]) {

            if (groups.containsKey(nums[i])) {
                groups.get(nums[i]).add(i);
            } else {
            groups.put(nums[i], new ArrayList<>());
            groups.get(nums[i]).add(i);
            }
        }

       }

       return groups.size();
    }
}