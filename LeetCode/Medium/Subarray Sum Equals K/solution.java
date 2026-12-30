class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int prefixsum=0;
        int count =0;

        for(int i =0;i<n;i++){
            prefixsum += nums[i];
            int remain = prefixsum - k;
            if (map.containsKey(remain)) {
                count += map.get(remain);
            }
            if (map.containsKey(prefixsum)) {
                map.put(prefixsum, map.get(prefixsum) + 1);
            } else {
                map.put(prefixsum, 1);
            }
        }
        return count;
        
    }
}