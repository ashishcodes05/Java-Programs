import java.util.*;

public class Practice {

    public static int activitySelection(int[] start, int[] end){
        int activities[][] = new int[start.length][3];
        
        for(int i = 0; i < activities.length; i++){
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        int endtime = activities[0][2];
        int count = 1;

        for(int i = 1; i < activities.length; i++){
            if(endtime <= activities[i][1]){
                System.out.print(activities[i][0] + " ");
                count++;
                endtime = activities[i][2];
            }
        }

        return count;
    }

    public static int fractionalKnapsack(int[] weight, int[] value, int capacity){
        int n = weight.length;
        double[][] ratio = new double[n][2];

        for(int i = 0; i < n; i++){
            ratio[i][0] = i;
            ratio[i][1] = value[i]/weight[i];
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));
        int j = n - 1;
        int total = 0;
        while(capacity > 0  && j >= 0){
            int idx = (int)ratio[j][0];
            if(weight[idx] <= capacity){
                total += value[idx];
                capacity -= weight[idx];
                j--;
            } else {
                total += (int) (ratio[j][1] * capacity);
                capacity = 0;
            }
        }

        return total;
    }

    public static int minimum_Absolute_Difference_Pairs(int[] A, int[] B){
        Arrays.sort(A);
        Arrays.sort(B);

        int total = 0;

        for(int i = 0 ; i < A.length; i++){
            total += Math.abs(A[i] - B[i]);
        }

        return total;
    }

    public static int longestChain(int[][] pairs){
        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));

        int b = pairs[0][1];
        int count = 1;
        for(int i = 1; i < pairs.length; i++){
            if(pairs[i][0] > b){
                b = pairs[i][1];
                count++;
            }
        }

        return count;
    }

    public static int countNotes(Integer[] notes, int v){
        Arrays.sort(notes, Comparator.reverseOrder());
        int count = 0;
        for(int i = 0; i < notes.length; i++){
            if(notes[i] <= v){
                while(notes[i] <= v){
                    v -= notes[i];
                    count++;
                }
            }
        }

        return count;
    }
    public static void main(String[] args) {
        Integer[] notes = {1,2,5,10,20,50,100,500,2000};

        System.out.println(countNotes(notes, 590));
    }
}
