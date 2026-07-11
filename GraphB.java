import java.util.*;

public class GraphB {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 10));
        graph[0].add(new Edge(0, 2, 15));
        graph[0].add(new Edge(0, 3, 30));

        graph[1].add(new Edge(1, 3, 40));
        graph[1].add(new Edge(1, 0, 10));

        graph[2].add(new Edge(2, 0, 15));
        graph[2].add(new Edge(2, 3, 50));

        graph[3].add(new Edge(3, 1, 40));
        graph[3].add(new Edge(3, 2, 50));
        graph[3].add(new Edge(3, 0, 30));

    }

    private static void bfsUtil(ArrayList<Edge> graph[], boolean vis[]) { // O(V+E)
        Queue<Integer> q = new LinkedList<>();
        q.add(0); // SRC - 0
        while (!q.isEmpty()) {
            int curr = q.remove();

            if (!vis[curr]) {
                System.out.print(curr + " ");
                vis[curr] = true;
                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }

        while (!q.isEmpty()) {
            System.out.print(q.peek() + " ");
            q.remove();
        }
    }

    public static void bfs(ArrayList<Edge> graph[]) { // O(V+E)
        boolean vis[] = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                bfsUtil(graph, vis);
            }
        }
    }

    private static void dfsUtil(ArrayList<Edge> graph[], boolean vis[], int src) {
        System.out.print(src + " ");
        vis[src] = true;

        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            if (!vis[e.dest]) {
                dfsUtil(graph, vis, e.dest);
            }
        }
    }

    public static void dfs(ArrayList<Edge> graph[]) { // O(V+E)
        boolean vis[] = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                dfsUtil(graph, vis, i);
            }
        }
    }

    public static boolean hasPath(ArrayList<Edge>[] graph, int src, int dest, boolean vis[]) { // O(V+E)
        if (src == dest) {
            return true;
        }
        vis[src] = true;
        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);

            if (!vis[e.dest] && hasPath(graph, e.dest, dest, vis)) {
                return true;
            }
        }

        return false;
    }

    // Detection of cycle for non-weighted Graph...

    private static boolean detectCycleUtil(ArrayList<Edge>[] graph, int src, int par, boolean[] vis) {
        vis[src] = true;

        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            // Case - 3
            if (!vis[e.dest]) {
                if (detectCycleUtil(graph, e.dest, src, vis)) {
                    return true;
                }
            } else if (vis[e.dest] && e.dest != par) { // Case - 1
                return true;
            }
            // Case-02 -> continue...
        }

        return false;
    }

    public static boolean detectCycle(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                return detectCycleUtil(graph, i, -1, vis);
            }
        }

        return false;
    }

    // Bipartite Graph
    private static boolean isBipartiteUtil(ArrayList<Edge>[] graph, int[] color) {
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        color[0] = 0; // Yellow
        while (!q.isEmpty()) {
            int curr = q.remove();

            for (int i = 0; i < graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);

                if (color[e.dest] == -1) {
                    color[e.dest] = color[curr] == 0 ? 1 : 0;
                    q.add(e.dest);
                } else if (color[e.dest] == color[curr]) {
                    return false; // Not Bipartite
                }
            }
        }

        return true;
    }

    public static boolean isBipartite(ArrayList<Edge>[] graph) {
        int[] color = new int[graph.length];

        for (int i = 0; i < color.length; i++) {
            color[i] = -1;
        }

        for (int i = 0; i < color.length; i++) {
            if (color[i] == -1) {
                return isBipartiteUtil(graph, color);
            }
        }

        return false;
    }

  
    private static boolean isCyclicUtil(ArrayList<Edge>[] graph, boolean[] vis, int src, boolean[] stack) {
        vis[src] = true;
        stack[src] = true;

        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            if (stack[e.dest]) {
                return true;
            }

            if (!vis[e.dest]) {
                if (isCyclicUtil(graph, vis, e.dest, stack)) {
                    return true;
                }
            }
        }

        stack[src] = false;
        return false;
    }

    public static boolean isCyclic(ArrayList<Edge>[] graph) {
        boolean[] vis = new boolean[graph.length];
        boolean[] stack = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                if (isCyclicUtil(graph, vis, i, stack)) {
                    return true;
                }
            }
        }

        return false;
    }

    // Topological Sorting
    private static void topSortUtil(ArrayList<Edge> graph[], boolean vis[], int src, Stack<Integer> s) {
        vis[src] = true;

        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            if (!vis[e.dest]) {
                topSortUtil(graph, vis, e.dest, s);
            }
        }

        s.add(src);
    }

    public static void topSort(ArrayList<Edge>[] graph) { // Using DFS //O(V+E)
        boolean vis[] = new boolean[graph.length];
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                topSortUtil(graph, vis, i, s);
            }
        }

        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }

    private static void calcIndeg(ArrayList<Edge>[] graph, int[] indeg) {
        for (int i = 0; i < graph.length; i++) {
            for (Edge e : graph[i]) {
                indeg[e.dest]++;
            }
        }
    }

    public static void topologicalSort(ArrayList<Edge>[] graph) { // BFS
        int[] indeg = new int[graph.length];
        calcIndeg(graph, indeg);
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int curr = q.remove();
            System.out.print(curr + " ");
            for (int i = 0; i < graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);
                indeg[e.dest]--;

                if (indeg[e.dest] == 0) {
                    q.add(e.dest);
                }
            }
        }
    }

    public static void printAllPath(ArrayList<Edge>[] graph, int src, int dest, String path) {
        if (src == dest) {
            System.out.println(path + src);
            return;
        }

        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            printAllPath(graph, e.dest, dest, path + src);
        }
    }

    static class Pair implements Comparable<Pair> {
        int n;
        int path; // shortest Path

        public Pair(int n, int path) {
            this.n = n;
            this.path = path;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.path - p2.path;
        }
    }

    public static void dijkstra(ArrayList<Edge>[] graph, int src) { // O ( V + E*log V )
        int dist[] = new int[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();
            if (!vis[curr.n]) {
                for (int i = 0; i < graph[curr.n].size(); i++) {
                    Edge e = graph[curr.n].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    if (dist[u] + wt < dist[v]) {
                        dist[v] = dist[u] + wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }

        // Print all the shortest distances from src
        for (int i = 0; i < dist.length; i++) {
            System.out.print(dist[i] + " ");
        }

        System.out.println();
    }

    public static void bellmanFord(ArrayList<Edge>[] graph, int src, int V) { // O(V*E) ... we can make optimised code
                                                                              // but TC remains same
        int[] dist = new int[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }
        // O(V*E)
        for (int i = 0; i < V - 1; i++) {
            // O(E)
            for (int j = 0; j < graph.length; j++) {
                for (int k = 0; k < graph[j].size(); k++) {
                    Edge e = graph[j].get(k);

                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if (dist[u] + wt < dist[v]) { // Relaxation step
                        dist[v] = dist[u] + wt;
                    }
                }
            }
        }

        for (int i = 0; i < dist.length; i++) {
            System.out.print(dist[i] + " ");
        }
    }

    static class Duo implements Comparable<Duo> {
        int v;
        int cost;

        public Duo(int v, int cost) {
            this.v = v;
            this.cost = cost;
        }

        @Override
        public int compareTo(Duo d2) {
            return this.cost - d2.cost;
        }
    }

    public static int prims(ArrayList<Edge>[] graph) {
        PriorityQueue<Duo> pq = new PriorityQueue<>();
        pq.add(new Duo(0, 0));
        boolean vis[] = new boolean[graph.length];
        int totalcost = 0;

        while (!pq.isEmpty()) {
            Duo curr = pq.remove();

            if (!vis[curr.v]) {
                vis[curr.v] = true;
                totalcost += curr.cost;
                for (int i = 0; i < graph[curr.v].size(); i++) {
                    Edge e = graph[curr.v].get(i);
                    pq.add(new Duo(e.dest, e.wt));
                }
            }
        }

        return totalcost;
    }

    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);
        System.out.println(prims(graph));
    }
}
