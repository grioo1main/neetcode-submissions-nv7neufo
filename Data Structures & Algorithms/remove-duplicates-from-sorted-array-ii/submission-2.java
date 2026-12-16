class Solution {
    public int removeDuplicates(int[] nums) {
        int s = 0;
        int counter = 1;
        int num = nums[0];
        for(int i = 1; i < nums.length ; i++){
            if (nums[i] == num){
                counter++;
                continue;
            }
            if(counter >= 2){
                nums[s] = num;
                nums[s+1] = num;
                s+=2;
            }else{
                nums[s] = num;
                s++;
            }
            num = nums[i];
            counter = 1;
        }
        if (counter >= 2){
            nums[s] = num;
            nums[s+1] = num;
            return s+2;
        }else {
            nums[s] = num;
            return s+1;
        }

    }
}