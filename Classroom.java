import java.util.*;

//All Questions are based on the greedy approach...

public class Classroom {
    public static int activitySelection(int start[], int end[]){ 
        //for sorting
        int activities[][] = new int[start.length][3];

        for(int i = 0; i < start.length; i++){
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }
        //Lambda function
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        int maxAct = 0;  //Maximum activities done...
        int act = 0; //Selecting the 1st index activity..

        maxAct = 1;
        for(int i = 1; i < start.length; i++){
            if(activities[i][1] >= activities[act][2]){
                act = i;
                maxAct++;
            }
        }

        return maxAct;
    }

    //Similar as above
    public int maxMeetings(int n, int start[], int end[]) {
        int[][] meet = new int[n][2];
        
        for(int i = 0; i < n; i++){
            meet[i][0] = start[i];
            meet[i][1] = end[i];
        }
        
        // Sort meetings by end time, and in case of a tie, by start time
        Arrays.sort(meet, (a, b) -> {
            if (a[1] != b[1]) return a[1] - b[1];
            return a[0] - b[0];
        });

        int count = 1; // Start with the first meeting
        int lastEndTime = meet[0][1]; // End time of the last meeting considered
        
        for(int i = 1; i < n; i++){
            if(meet[i][0] > lastEndTime) {
                count++;
                lastEndTime = meet[i][1]; // Update lastEndTime to the current meeting's end time
            }
        }
        
        return count;
        
    }

    public static double fractionalKnapsack(int weight[], int value[], int W){

        double ratio[][] = new double[weight.length][2];
        
        for(int i = 0; i < weight.length; i++){
            ratio[i][0] = i;
            ratio[i][1] = value[i]/(double)weight[i]; //Converting into double
        }

        //Sorting in ascending
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int capacity = W;
        double maxVal = 0;
        for(int i = weight.length - 1; i >= 0; i--){ //Traversing the 2d Array - Ratio
            int idx = (int) ratio[i][0];
            if(weight[idx] <= capacity){
                maxVal += value[idx];
                capacity -= weight[idx];
            } else {
                maxVal += ratio[i][1] * capacity;
                capacity = 0;
                break;
            }
        }

        return maxVal;
    }

    public static int minimum_Absolute_Difference_Pairs(int A[], int B[]){ //Both the arrays are of same size
        //Sorting
        Arrays.sort(A);
        Arrays.sort(B);
        
        int minVal = 0;
        for(int i = 0; i < A.length; i++){
            minVal += Math.abs(A[i] - B[i]);
        }

        return minVal;
    }

    public static int maxChainOfPairs(int pairs[][]){

        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));
        
        int end = pairs[0][1];
        int count = 1;
        for(int i = 1; i < pairs.length; i++){
            if(pairs[i][0] > end){
                count++;
                end = pairs[i][1];
            }
        }

        return count;
    }

    public static int minimum_Notes(Integer notes[], int V){
        
        //Sort the array
        Arrays.sort(notes, Comparator.reverseOrder());
        
        int count = 0;
        for(int i = 0; i < notes.length; i++){
            if(notes[i] <= V){
                while(notes[i] <= V){
                    V -= notes[i];
                    count++;
                }
            } 
        }

        return count;
    }
    
    //Job Sequencing Problem
    class Job {
        int id, profit, deadline;
        Job(int x, int y, int z){
            this.id = x;
            this.deadline = y;
            this.profit = z; 
        }
    }

    int[] JobScheduling(Job arr[], int n){   
        int max = 0;
        for(int i = 0; i < n; i++){
            max = Math.max(arr[i].deadline, max);
        }
        
        int[] res = new int[max + 1];
        Arrays.sort(arr, (a,b) -> (b.profit - a.profit));
        
        for(int i = 1; i <= max; i++){
            res[i] = -1;
        }
        
        int count = 0;
        int profit = 0;
        
        for(int i = 0; i < n; i++){
            for(int j = arr[i].deadline; j > 0; j--){
                if(res[j] == -1){
                    res[j] = arr[i].id;
                    count++;
                    profit += arr[i].profit;
                    break;
                }
            }
        }
        
        int[] ans = new int[2];
        ans[0] = count;
        ans[1] = profit;
        
        return ans;
    }
    

    //Chocola Problem - Hard Level Problem..
    public static int minimum_cutting_cost(Integer ver[], Integer hor[]){

        //Sorting in reverse Order
        Arrays.sort(ver, Comparator.reverseOrder());
        Arrays.sort(hor, Comparator.reverseOrder());

        int h = 0, v = 0; //Iterators for both arrays..
        int hp = 1, vp = 1;
        int cost = 0;
        
        while(h < hor.length && v < ver.length){
            if(hor[h] >= ver[h]){
                cost += hor[h] * vp;
                hp++;
                h++;
            } else {
                cost += ver[v] * hp;
                vp++;
                v++;
            }
        }

        while(h < hor.length){
            cost += hor[h] * vp;
            hp++;
            h++;
        }

        while(v < ver.length){
            cost += ver[v] * hp;
            vp++;
            v++;
        }

        return cost;
    }

    public static void main(String[] args) {
        Integer hor[] = {4,1,2};
        Integer ver[] = {2,1,3,1,4};

        System.out.println(minimum_cutting_cost(ver, hor));
    }
}
