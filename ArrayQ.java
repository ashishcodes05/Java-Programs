import java.util.*;

public class ArrayQ {
    public static boolean linearSearch(int arr[], int key){ //o(n)
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == key){
                return true;
            }
        }

        return false;
    }

    public static boolean binarySearch(int arr[], int key){
        int si = 0;
        int ei = arr.length-1;
        while(si < ei){
            int mid = si + (ei - si)/2;
            if(arr[mid] == key){
                return true;
            } else if(arr[mid] < key){
                si = mid + 1;
            } else if(arr[mid] > key){
                ei = mid - 1;
            }
        }

        return false;
    }

    public static void reverse(int arr[]){
        int n = arr.length;
        for(int i = 0; i < n/2; i++){
            int temp = arr[i];
            arr[i] = arr[n-i-1];
            arr[n-i-1] = temp;
        }
    }

    public static void traversalArr(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void printPairs(int arr[]){
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                System.out.print("(" + arr[i] + "," + arr[j] + ")");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void printSubArrays(int arr[]){
        for(int i = 0; i < arr.length; i++){
            int start = i;
            for(int j = i; j < arr.length; j++){
                int end = j;
                for(int k = start; k <= end; k++){
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }

    public static int maxSubarraySumByBruteForce(int arr[]){
        int max = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                int sum = 0;
                for(int k = i; k <= j; k++){
                    sum += arr[k];
                    max = Math.max(sum, max);
                }
            }
        }

        return max;
    }

    public static int maxSubarraySumByPrefixSum(int arr[]){
        int prefix[] = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            prefix[i] = i == 0 ? arr[i] : prefix[i-1] + arr[i];
        }

        traversalArr(prefix);
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            int start = i;
            for(int j = i; j < arr.length; j++){
                int end = j;

                int currSum = i == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                max = Math.max(currSum, max);

            }
        }

        return max;
    }

    public static int maxSubarraySumByKadane(int arr[]){ //Limitation:- Doesn't work for negative arrays
        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for(int i = 0; i < arr.length; i++){
            cs += arr[i];

            if(cs < 0){
                cs = 0;
            }

            ms = Math.max(ms, cs);
        }

        return ms;
    }

    public static int trappedWater(int heights[]){

        int leftMax[] = new int[heights.length];
        leftMax[0] = heights[0];

        for(int i = 1; i < heights.length; i++){
            leftMax[i] = Math.max(leftMax[i-1], heights[i]);
        }

        traversalArr(leftMax);

        int rightMax[] = new int[heights.length];
        rightMax[heights.length-1] = heights[heights.length - 1];

        for(int i = heights.length - 2; i >= 0; i--){
            rightMax[i] = Math.max(rightMax[i+1], heights[i]);
        }
        
        traversalArr(rightMax);
        
        int trappedWater = 0;
        int width = 1;
        for(int i = 0; i < heights.length; i++){
            int maxHeight = Math.min(leftMax[i], rightMax[i]);
            trappedWater  += (maxHeight - heights[i]) * width;
        }

        return trappedWater;

    }

    public static int maxProfit(int prices[]){
        int max = 0;
        int bp = prices[0];

        for(int i = 0; i < prices.length; i++){
            if(bp < prices[i]){
                int profit = prices[i] - bp;
                max = Math.max(profit, max);
            } else {
                bp = prices[i];
            }
        }

        return max;
    }

    //Search in rotated Array
    public static int rotatedSearch(int arr[], int key, int si, int ei){
        int mid = si + (ei - si)/2;

        if(arr[mid] == key){
            return mid;
        }
        if(arr[si] <= arr[mid]){ //Mid-point lies in upper line
            if(arr[si] <= key && key < arr[mid]){
                return rotatedSearch(arr, key, si, mid - 1);
            } else {
                return rotatedSearch(arr, key, mid + 1, ei);
            }
        } else {
            if(arr[mid] < key && key <= arr[ei]){
                return rotatedSearch(arr, key, mid + 1, ei);
            } else {
                return rotatedSearch(arr, key, si, mid - 1);
            }
        }
    }

    public static List<List<Integer>> triplets(int arr[]){
        List<List<Integer>> list = new ArrayList<List<Integer>>();
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                for(int k = j + 1; k < arr.length; k++){
                    if(arr[i] + arr[j] + arr[k] == 0){
                        List<Integer> li = new ArrayList<Integer>();
                        li.add(arr[i]);
                        li.add(arr[j]);
                        li.add(arr[k]);
                        Collections.sort(li);
                        list.add(li);
                    }
                }
            }
        }

        list = new ArrayList<List<Integer>>(new LinkedHashSet<List<Integer>> (list));

        return list;
    }

    public static void traversalList2D(List<List<Integer>> list){
        for(int i = 0; i < list.size(); i++){
            for(int j = 0; j < list.get(i).size(); j++){
                System.out.print(list.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }

    public static void bubbleSort(int arr[]){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length - 1 - i; j++){
                if(arr[j + 1] < arr[j]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    public static void selectionSort(int arr[]){
        for(int i = 0; i < arr.length; i++){
            int minidx = i;
            for(int j = i + 1; j < arr.length; j++){
                if(arr[minidx] > arr[j]){
                    minidx = j;
                }
            }

            int temp = arr[minidx];
            arr[minidx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void insertionSort(int arr[]){
        for(int i = 1; i < arr.length; i++){
            int prev = i - 1;
            int curr = arr[i];
            while(prev >= 0 && arr[prev] > curr){
                arr[prev + 1] = arr[prev];
                prev--;
            }

            arr[prev + 1] = curr;
        }
    }

    public static void countSort(int arr[]){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            max = Math.max(max, arr[i]);
        }

        int count[] = new int[max + 1];

        for(int i = 0; i < arr.length; i++){
            count[arr[i]]++;
        }
        
        int k = 0;
        for(int i = 0; i < count.length; i++){
            while(count[i] > 0){
                arr[k++] = i;
                count[i]--;
            }
        }
    }

    public static void traversalArr2D(int arr[][]){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void spiralMatrix(int arr[][]){
        int CL = 0;
        int CR = arr[0].length - 1;
        int RT = 0;
        int RD = arr.length - 1;

        while(CL <= CR && RT <= RD){

            for(int i = CL ; i < CR; i++){
                System.out.print(arr[RT][i] + " ");
            }

            for(int i = RT; i < RD; i++){
                System.out.print(arr[i][CR] + " ");
            }

            

            for(int i = CR; i > CL; i--){
                System.out.print(arr[RD][i] + " ");
            }

            

            for(int i = RD; i > RT; i--){
                System.out.print(arr[i][CL] + " ");
            }

            CL++;
            RT++;
            CR--;
            RD--;
        }
    }

    public static void main(String[] args) {
        
    }
}
