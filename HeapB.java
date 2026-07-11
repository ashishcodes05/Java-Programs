import java.util.*;

public class HeapB {
    static class Heap{
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data){
            //Add at the last idx
            arr.add(data);

            int x = arr.size() - 1; //Child idx
            int par = (x - 1)/2; //Parent idx

            while(arr.get(x) < arr.get(par)){
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x-1)/2;
            }
        }

        public int peek(){
            return arr.get(0);
        }

        public boolean isEmpty(){
            return arr.size() == 0;
        }

        private void heapify(int i){ //Min Heap
            int left = 2*i + 1;
            int right = 2*i + 2;
            int minidx = i;

            if(left < arr.size() && arr.get(left) < arr.get(minidx)){
                minidx = left;
            }

            if(right < arr.size() && arr.get(right) < arr.get(minidx)){
                minidx = right;
            }

            if(minidx != i){
                int temp = arr.get(i);
                arr.set(i, arr.get(minidx));
                arr.set(minidx, temp);

                heapify(minidx);
            }
        }

        public int delete(){
            int data = arr.get(0);
            
            //Swap the first and last
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size() - 1));
            arr.set(arr.size() - 1, temp);
            
            //remove the last element
            arr.remove(arr.size() - 1);

            //Heapify
            heapify(0);

            return data;
        }
    }

    private static void heapify(int arr[], int i, int size){ //Max heap
        int left = 2*i + 1;
        int right = 2*i + 2;
        int maxidx = i;

        if(left < size && arr[left] > arr[maxidx]){
            maxidx = left;
        }

        if(right < size && arr[right] > arr[maxidx]){
            maxidx = right;
        }

        if(maxidx != i){
            int temp = arr[i];
            arr[i] = arr[maxidx];
            arr[maxidx] = temp;

            heapify(arr, maxidx, size);
        }
    }

    public static void heapSort(int arr[]){
        int n = arr.length;

        for(int i = n/2; i >= 0; i--){ //Building max Heap
            heapify(arr, i, n);
        }

        for(int i = n - 1; i > 0; i--){
            int temp = arr[i];
            arr[i] = arr[0];
            arr[0] = temp;

            heapify(arr, 0, i);
        }
    }

    static class Point implements Comparable<Point>{
        int x;
        int y;
        int dist;
        public Point(int x, int y, int dist){
            this.x = x;
            this.y = y;
            this.dist = dist;
        }

        @Override
        public int compareTo(Point p2){
            return this.dist - p2.dist;
        }
    }

    static class People implements Comparable<People>{
        String name;
        int height;
        public People(String name, int height){
            this.name = name;
            this.height = height;
        }
        
        @Override
        public int compareTo(People p2){
            return this.height - p2.height;
        }
    }    

    public static void main(String[] args) {
        PriorityQueue<People> pq = new PriorityQueue<>();
        
        for(int i = 0; i < heights.length; i++){
            pq.add(new People(names[i], heights[i]));
        }
        String res[] = new String[heights.length];
        int idx = 0;
        while (!pq.isEmpty()) {
            res[idx++] = pq.remove().name;
        }
    }
}
