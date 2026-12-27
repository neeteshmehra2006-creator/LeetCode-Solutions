class Solution {
    public void helper(List<List<Integer>>fl ,List<Integer> cl ,int []nums, boolean[]check){
        if(cl.size() == nums.length){
            fl.add(new ArrayList<>(cl));
            return;
        }
        for(int i =0; i<nums.length; i++){
            if(check[i] == false){
                cl.add(nums[i]);
                check[i] =true;
            
            helper(fl ,cl ,nums,check);
            cl.remove(cl.size()-1);
            check[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> fl = new ArrayList<>();
        boolean[] check = new boolean[nums.length];
       helper(fl , new ArrayList<>() , nums , check);
             return fl;
    }
}