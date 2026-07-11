public class PracticeB {
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int src, int dest){
            this.src = src;
            this.dest = dest;
            this.wt = 0;
        }
        public Edge(int src, int dest, int wt){
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }
}
