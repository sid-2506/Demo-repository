
import java.util.ArrayList;
import java.util.PriorityQueue;

class Edge{
    int src,dest,weight;

    public Edge(int src, int dest, int weight){
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }
}

class Pair implements Comparable<Pair>{
    int node, dist;

    Pair(int node, int dist){
        this.node = node;
        this.dist = dist;
    }

    @Override
    public int compareTo(Pair p2){
        return this.dist - p2.dist;
    }
}

public class DijkstrasAlgo{
    public static void dijkstras(ArrayList<Edge> [] graph, int src){
        int[] distance = new int[graph.length];
        boolean[] visited = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(src, 0));
        for(int i=0;i<distance.length;i++){
            if(i!=src)
                distance[i] = Integer.MAX_VALUE;
        }

        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!visited[curr.node]){
                visited[curr.node] = true;
                for(int i=0;i<graph[curr.node].size();i++){
                    Edge e = graph[curr.node].get(i);

                    int u = e.src;
                    int v = e.dest;

                    if(distance[u]+e.weight<distance[v]){
                        distance[v] = distance[u]+e.weight;
                        pq.add(new Pair(v, distance[v]));
                    }
                }
            }
            for(int val:distance){
                System.out.print(val+" ");
            }
            System.out.println();
        }

        for(int i=0;i<distance.length;i++){
            System.out.print(distance[i]+" ");
        }

        System.out.println("\n");
    }

    public static void createGraph(ArrayList<Edge> []graph){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

        // graph[0].add(new Edge(0, 1, 2));
        // graph[0].add(new Edge(0, 2, 4));
        // graph[1].add(new Edge(1, 3, 7));
        // graph[1].add(new Edge(1, 2, 1));
        // graph[2].add(new Edge(2, 4, 3));
        // graph[3].add(new Edge(3, 5, 1));
        // graph[4].add(new Edge(4, 3, 2));
        // graph[4].add(new Edge(4, 5, 5));
        
        // graph[0].add(new Edge(0, 1, 2));
        // graph[0].add(new Edge(0, 2, 4));
        // graph[1].add(new Edge(1, 2, -4));
        // graph[2].add(new Edge(2, 3, 2));
        // graph[3].add(new Edge(3, 4, 4));
        // graph[4].add(new Edge(4, 1, -1));
        
        // graph[0].add(new Edge(0, 1, 8));
        // graph[0].add(new Edge(0, 2, 1));
        // graph[2].add(new Edge(2, 3, 1));
        // graph[3].add(new Edge(3, 1, -5));
        
        graph[0].add(new Edge(0, 1, 10));
        graph[0].add(new Edge(0, 2, 15));
        graph[0].add(new Edge(0, 3, 30));
        graph[1].add(new Edge(1, 0, 10));
        graph[1].add(new Edge(1, 3, 40));
        graph[2].add(new Edge(2, 0, 15));
        graph[2].add(new Edge(2, 3, 50));
        graph[3].add(new Edge(3, 1, 40));
        graph[3].add(new Edge(3, 2, 50));
    }

    // BELLMANFORD
    public static void bellmanFordAlgo(ArrayList<Edge>[] graph,int src, int V) {
        int [] dist = new int[V];

        for(int i=0;i<dist.length;i++){
            if(i==src){
                dist[i] = 0;
                continue;
            }
            dist[i] = Integer.MAX_VALUE;
        }

        for(int i=0;i<V-1;i++){
            for (int j=0;j<V;j++){
                for(int k=0;k<graph[j].size();k++){
                    Edge e = graph[j].get(k);

                    if(dist[e.dest]>dist[e.src]+e.weight){
                        dist[e.dest] = dist[e.src]+e.weight;
                    }
                }
            }
            for(int val:dist){
                System.out.print(val+" ");
            }
            System.out.println();
        }

        for(int i=0;i<dist.length;i++){
            System.out.print(dist[i]+" ");
        }
    }

    public static void primsAlgo(ArrayList<Edge> []graph,int src){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(src, 0));
        boolean[] visited = new boolean[graph.length];
        int cost = 0;

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();

            if(!visited[curr.node]){
                visited[curr.node] = true;

                cost+=curr.dist;

                for(int i=0;i<graph[curr.node].size();i++){
                    Edge e = graph[curr.node].get(i);

                    if(!visited[e.dest]){
                        pq.add(new Pair(e.dest, e.weight));
                    }
                }
            }
        }

        System.out.println("Minimum spanning tree cost : "+cost);
    }

    public static void main(String[] args) {
        int V = 5;

        ArrayList<Edge> []graph = new ArrayList[V];
        createGraph(graph);

        // dijkstras(graph, 0);
        // // dijkstras(graph, 1);
        // // dijkstras(graph, 2);
        // // dijkstras(graph, 3);
        // // dijkstras(graph, 4);
        // // dijkstras(graph, 5);

        // System.out.println("************************************");
        // bellmanFordAlgo(graph, 0, V);

        primsAlgo(graph, 0);
    }
}