import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class DSA {
    //Q1. merge two soted arrays without using extra space
    private static void swapIfGreater(int arr1[], int arr2[], int i, int j){
        if(arr1[i] > arr2[j]){
            int temp = arr1[i];
            arr1[i] = arr2[j];
            arr2[j] = temp;
        }
    }

    public static void Merge(int[] arr1, int[] arr2, int m, int n) {
        int len = m + n;
        int gap = (len / 2) + (len % 2);

        while (gap > 0) {
            int left = 0;
            int right = left + gap;

            while (right < len) {
                if (left < m && right >= m) { // if left is in arr1 & right is in arr2
                    swapIfGreater(arr1, arr2, left, right - m);
                } else if (left >= m) { // If both are in arr2
                    swapIfGreater(arr2, arr2, left - m, right - m);
                } else { // If both are in arr1
                    swapIfGreater(arr1, arr1, left, right);
                }
                left++;
                right++;
            }

            if (gap == 1) break;

            gap = (gap / 2) + (gap % 2);
        }

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }

    //Q2. Return the majority element whose frequency is more than n/2 times.

    public int majorityElement(int[] nums) {
        //Moore's Voting Algorithm
        int count = 0;
        int ele = nums[0];

        for(int i = 0; i < nums.length; i++){
            if(count == 0){
                ele = nums[i];
                count = 1;
            } else if(nums[i] == ele){
                count++;
            } else {
                count--;
            }
        }

        int count1 = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == ele){
                count1++;
            }
        }

        if(count1 > nums.length/2){
            return ele;
        }

        return -1;
    }

    //Q3. Return the majority element whose frequency is more than n/3 times.

    public List<Integer> twoMajorityElement(int[] nums) {
        //Moor's Voting Algorithm
        int count1 = 0;
        int count2 = 0;
        int el1 = Integer.MIN_VALUE;
        int el2 = Integer.MIN_VALUE;
        List<Integer> list = new ArrayList<>();

        for(int i = 0; i < nums.length; i++){
            if(count1 == 0 && nums[i] != el2){
                el1 = nums[i];
                count1 = 1;
            } else if(count2 == 0 && nums[i] != el1){
                el2 = nums[i];
                count2 = 1;
            } else if(nums[i] == el1) count1++;
            else if(nums[i] == el2) count2++;
            else {
                count1--;
                count2--;
            }
        }
        
        int c1 = 0, c2 = 0;
        for(int i = 0; i < nums.length; i++){
            if(el1 == nums[i]){
                c1++;
            }

            if(el2 == nums[i]){
                c2++;
            }
        }

        if(c1 > nums.length/3){
            list.add(el1);
        }

        if(c2 > nums.length/3){
            list.add(el2);
        }

        return list;
    }

    //Sort the array of 0s, 1s, 2s.
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public void sortColors(int[] nums){
        //Dutch National Flag Algorithm

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while(mid <= high){
            if(nums[mid] == 0){
                swap(nums, mid, low);
                low++;
                mid++;
            } else if(nums[mid] == 1){
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    //Q-> Two sum

    public static String twoSum(int[] arr, int target){
        //Two Pointer Approach
        int left = 0;
        int right = arr.length - 1;
        Arrays.sort(arr);

        while(left < right){
            int sum = arr[left] + arr[right];

            if(sum == target){
                return "Yes";
            } else if(sum < target){
                left++;
            } else {
                right--;
            }
        }

        return "No";
    }

    public List<List<Integer>> threeSum(int[] nums) {
        //Two pointer Approach
        List<List<Integer>> list = new LinkedList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            if(i > 0 && nums[i] == nums[i - 1]) continue;
            int j = i + 1;
            int k = nums.length - 1;

            while(j < k){
                int sum = nums[i] + nums[j] + nums[k];

                if(sum < 0){
                    j++;
                } else if(sum > 0){
                    k--;
                } else {
                    List<Integer> temp = new LinkedList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    list.add(temp);
                    j++;
                    k--;

                    while(j < k && nums[j] == nums[j - 1]) j++;
                    while(j < k && nums[k] == nums[k + 1]) k--;
                }
            }
        }

        return list;
    }

    //Jump Game - 2
    public int jump(int[] nums) {
        int left = 0;
        int right = 0;
        int jumps = 0;

        while(right < nums.length - 1){
            int farthest = 0;
            for(int i = left; i <= right; i++){
                farthest = Math.max(farthest, i + nums[i]);
            }

            left = right + 1;
            right = farthest;
            jumps++;
        }

        return jumps;
    }

    public int candy(int[] ratings) {
        //Slope Approach
        int n = ratings.length;
        int sum = 1;
        int i = 1;
        while(i < n){ //o(n) - TC
            int peak = 1;

            if(ratings[i] == ratings[i - 1]){
                sum += 1;
                i++;
                continue;
            }

            while(i < n && ratings[i] > ratings[i - 1]){
                peak++;
                sum += peak;
                i++;
            }

            int down = 1;

            while(i < n && ratings[i] < ratings[i-1]){
                sum += down;
                i++;
                down++;
            }

            if(down > peak){
                sum += (down - peak);
            }
        }

        return sum;
    }

    void helper(ArrayList<Integer> arr, ArrayList<Integer> list, int n, int sum, int idx){
        if(idx == n){
            list.add(sum);
            return;
        }
        
        //Selecting element
        helper(arr, list, n, sum + arr.get(idx), idx + 1);
        
        //not selecting 
        helper(arr, list, n, sum, idx + 1);
    }

    public static void main(String[] args) {
        int nums1[] = {1,3,5,7};
        int nums2[] = {0,2,6,8,9};
        System.out.println(twoSum(nums2, 0));
    }
}
