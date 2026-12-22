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

// class Solution {

//     public boolean check(int[] nums) {
//         int[] og=nums.clone();
//         Arrays.sort(og);
//         boolean isMatch=true;

//         for(int x=0;x<nums.length;x++)
//         {
//             isMatch=true;
//             int i=0;
//                 while(i<nums.length)
//                 {
//                 if(nums[i]!=og[(i+x)%nums.length])
//                 {
//                     isMatch=false;
//                     break;
//                 }
//                 i++;
//                 }
//                 if(i==nums.length) return true;
//         }
//         return isMatch;

//     }
// }
//TC-n^2 while and for
//SC-n as array

// class Solution {

//     public boolean check(int[] nums) {

//         int drops=0;

//         for(int i=0;i<nums.length;i++)
//         {
//             if(nums[i]>nums[(i+1)%nums.length])//nums.length module so that it checks last and first elements as well when i=nums.length-1
//             {
//                 drops++;
//             }
//         }
//         return drops<=1?true:false;// in a sorted rotated array there is only one drop for a full cyclic rotation so checking last item with first as well

//     }
// }
//TC-O(n)
//SC-o(1)

//functionalrecursion
// class Solution {
//     public int countDrops(int i, int[] nums)
//     {
//         if(i==nums.length) return 0;// because it will start checking same pairs and we donot want to do repetetive checking and mess with drops so take 0 to ignore that result as we already checked the pair and changed drop accordingly
//         int drop=nums[i]>nums[(i+1)%nums.length]?1:0;
//         return drop+countDrops(i+1,nums);
//     }

//     public boolean check(int[] nums) {
//         return countDrops(0,nums)<=1;
//     }
// }
//SC-O(n)
//TC-O(n)

//paramatrized recursion
class Solution {
    private boolean helper(int[] nums, int i, int drops) {
        if (drops > 1) return false;                    // too many drops, stop early
        if (i == nums.length) return true;              // checked every pair
        if (nums[i] > nums[(i + 1) % nums.length]) drops++;
        return helper(nums, i + 1, drops);
    }

    public boolean check(int[] nums) {
        return helper(nums, 0, 0);
    }
}
//SC-O(n)
//TC-O(n)