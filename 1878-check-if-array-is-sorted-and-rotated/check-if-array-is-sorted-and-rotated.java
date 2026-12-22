// class Solution {

//     public boolean check(int[] nums) {
//         int size = nums.length;

//         // Create a sorted copy of the array
//         int[] sortedNums = nums.clone();
//         Arrays.sort(sortedNums);

//         // Compare the original array with the sorted array, considering all possible rotations
//         for (int rotationOffset = 0; rotationOffset < size; ++rotationOffset) {
//             boolean isMatch = true;
//             for (int index = 0; index < size; ++index) {
//                 if (
//                     nums[(rotationOffset + index) % size] != sortedNums[index]
//                 ) {
//                     isMatch = false;
//                     break;
//                 }
//             }
//             if (isMatch) {
//                 return true;
//             }
//         }

//         return false;
//     }
// }

class Solution {

    public boolean check(int[] nums) {
        int[] og=nums.clone();
        Arrays.sort(og);
        boolean isMatch=true;

        for(int x=0;x<nums.length;x++)
        {
            isMatch=true;
            int i=0;
                while(i<nums.length)
                {
                if(nums[i]!=og[(i+x)%nums.length])
                {
                    isMatch=false;
                    break;
                }
                i++;
                }
                if(i==nums.length) return true;
        }
        return isMatch;

    }
}