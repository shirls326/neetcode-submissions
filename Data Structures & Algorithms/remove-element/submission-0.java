class Solution {
    public int removeElement(int[] nums, int val) {
        int count = nums.length; // they should be the same at the start
        for(int i = 0; i < count; i++){
            // System.out.println("Number we are current on:" + nums[i]);
            if(nums[i] == val){ // if the current number is val
                // System.out.println("Found invalid number:" + nums[i]);
                nums[i] = -1; // nulling the number
                for(int j = i + 1; j < count; j++){
                    int temp = nums[j];
                    nums[j] = nums[j - 1];
                    nums[j - 1] = temp;
                }
                //System.out.println("Count before: "+ count);
                count--; // reduce the count of elements that aren't val
                //System.out.println("Count after: "+ count);
                i--;

            }
        }
        // for(int n : nums){
        //     System.out.println(n);
        // }
        return count;
    }
}