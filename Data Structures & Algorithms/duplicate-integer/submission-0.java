public class Solution {

    public boolean hasDuplicate(int[] nums) {
        HashMap hashMap = new HashMap();
        for(int i = 0;i< nums.length; i++){
            if(hashMap.containsKey(nums[i])){
                return true;
            } else{
                hashMap.put(nums[i], nums[i]);
            }
            }
                 return false;
        }
   
    public void main(String[] args){
        int[] numbers = {1,2,3,5};
        hasDuplicate(numbers);
    }
}