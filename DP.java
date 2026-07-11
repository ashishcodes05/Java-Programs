public class DP {
    //Recursion
    public static int fib(int n){
        if(n == 0 || n == 1){
            return n;
        }

        int fibN = fib(n-1) + fib(n - 2);
        return fibN;
    }

    //Dynamic Programming
    public static int Fib(int n, int dp[]){
        if(n == 0 || n == 1){
            return n;
        }

        if(dp[n] != 0){
            return dp[n];
        }

        dp[n] = Fib(n-1, dp) + Fib(n - 2, dp);
        return dp[n];
    }

    //Recursion
    public static int choose(int n, int r){
        if(n == r){
            return 1;
        }
        if(r == 1){
            return n;
        }

        return choose(n-1, r) + choose(n-1, r-1);
    }

    //Dynamic Programming
    public static int Choose(int n, int r, int dp[][]){
        for(int i = 0; i < n-r; i++){
            dp[i][0] = 1;
        }

        for(int i = 0; i <=r; i++){
            dp[i][i] = 1;
        }

        
    }
    
    public static void main(String[] args) {
        int n = 3;
        int dp[] = new int[n + 1];
        System.out.println(choose(6, 4));
    }
}
