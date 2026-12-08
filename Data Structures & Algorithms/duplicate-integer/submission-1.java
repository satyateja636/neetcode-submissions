class Solution {
    public boolean hasDuplicate(int[] nums) {
        // //Approach 1
        // Map<Integer, Integer> map = new HashMap<>();
        // for(int n : nums){
        //     map.put(n, map.getOrDefault(n,0)+1);
        // }
        // for(Integer key : map.keySet()){
        //     if(map.get(key) > 1){
        //         return true;
        //     }
        // }
        // return false;

        //approach 2
        Arrays.sort(nums);
        for(int i =1; i < nums.length; i++){
            if(nums[i] == nums[i-1]){
                return true;
            }
        }
        return false;

        // //approach 3
        // Set<Integer> seen = new HashSet<>();
        // for(int n : nums){
        //     if(seen.contains(n)){
        //         return true;
        //     }
        //     seen.add(n);
        // }
        // return false;

        // //approach 4
        // return Arrays.stream(nums).distinct().count() < nums.length;
    }
}