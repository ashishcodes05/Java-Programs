public class BitB {
    //Check if a number is even or odd
    public static void checkEvenOrOdd(int n){
        if((n & 1) == 0){
            System.out.println("It is even");
        } else {
            System.out.println("It is odd");
        }
    }

    public static int getithBit(int n, int i){
        int bitMask = 1 << i;
        int res = n & bitMask;
        if(res == 0){
            return 0;
        } else {
            return 1;
        }
    }

    public static int setithBit(int n, int i){
        int bitMask = 1 << i;
        int res = n | bitMask;
        return res;
    }

    public static int clearithBit(int n, int i){
        int bitMask = ~(1 << i);
        int res = n & bitMask;
        return res;
    }

    public static int clearibits(int n, int i){
        int bitMask = ((~0) << i);
        int res = n & bitMask;
        return res;
    }

    public static int clearRange(int n, int i, int j){
        int a = (~0) << j + 1;
        int b = (1 << i) - 1;
        int bitMask = a | b;
        return n & bitMask;
    }

    //Check if a number is a power of 2 or not..
    public static boolean checkPowerOf2(int n){
        return (n & n-1) == 0;
    }

    public static int countSetBits(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0){
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    public static int fastExponentiation(int a, int n){
        int ans = 1;
        while(n > 0){
            if((n & 1) != 0){
                ans = ans * a;
            }
            a = a * a;
            n = n >> 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(fastExponentiation(2, 3));
    }
}
