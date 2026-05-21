class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        boolean r = false;
        // int arr[] = new int[10000];
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums)
        {
           if(set.contains(i))
             return true;
           else
            set.add(i);   
        }

        return r;
    }
}