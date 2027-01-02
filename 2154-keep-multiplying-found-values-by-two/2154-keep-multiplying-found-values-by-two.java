class Solution {
    public int findFinalValue(int[] nums, int original) {
      Set<Integer>set = new HashSet<>();
      for(int x : nums){
        set.add(x);
      }
      if(!set.contains(original)){
        return original;
      }
      else{
         int ele = original * 2;
         return findFinalValue(nums,ele);
      }  
    }
}