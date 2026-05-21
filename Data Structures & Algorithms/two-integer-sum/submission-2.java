class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer,Integer> h = new HashMap<>();

        for(int i=0; i<nums.length; i++)
        {
            h.put(nums[i],i);
        }

        for(int i=0; i<nums.length; i++){
            
            int dif = target - nums[i];

            if(h.containsKey(dif) && h.get(dif)!=i){

                return new int[] {i,h.get(dif)};
            }
        }

        return new int[] {};
    }
}
