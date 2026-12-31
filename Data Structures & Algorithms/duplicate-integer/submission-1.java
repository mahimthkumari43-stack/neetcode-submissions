class Solution {
    public boolean hasDuplicate(int[] nums) {
       HashSet<Integer> map = new HashSet<>();
       for(int i=0;i<nums.length;i++){
            if(map.add(nums[i]) == false){
                return true;
            }
        map.add(nums[i]);
       }
       return false;
    }

  /*  public boolean hasDuplicate(int[] nums) {
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;
    }*/
}