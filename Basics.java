import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Basics{
    static class Edge{
        int src, dest;

        public Edge(int src, int dest){
            this.src = src;
            this.dest = dest;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,2));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,3));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,4));

        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,4));
        graph[3].add(new Edge(3,5));
        
        graph[4].add(new Edge(4,2));
        graph[4].add(new Edge(4,3));
        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,3));
        graph[5].add(new Edge(5,4));

        // Testing whether our bfs2 and dfs works properly for not fully connected graph
        graph[5].add(new Edge(5,6));

        graph[6].add(new Edge(6,5));

    }

    public static void showNeighbours(ArrayList<Edge> graph[], int i){
        for(int j=0;j<graph[i].size();j++){
            System.out.println(graph[i].get(j).dest);
        }
    }

    // BREADTH FIRST SEARCH (BFS)
    public static void BFS(ArrayList<Edge> graph[], int start){
        Queue<Integer> queue = new LinkedList<>();

        boolean []visited = new boolean[graph.length];

        queue.add(start);

        while(!queue.isEmpty()){
            int curr = queue.remove();

            if(!visited[curr]){
                System.out.println(curr);
                visited[curr] = true;

                for(int i=0;i<graph[curr].size();i++){
                    queue.add(graph[curr].get(i).dest);
                }
            }
        }
    }

    public static void BFS2(ArrayList<Edge> []graph, int start, boolean []visited){
        Queue<Integer> queue = new LinkedList<>();

        queue.add(start);

        while(!queue.isEmpty()){
            int curr = queue.remove();

            if(!visited[curr]){
                System.out.println(curr);
                visited[curr] = true;

                for(int j=0;j<graph[curr].size();j++){
                    queue.add(graph[curr].get(j).dest);
                }
            }
        }
    }

    public static void DFS(ArrayList<Edge> graph[], int curr, boolean[] visited){
        if(visited[curr]){
            return;
        }
        
        System.out.println(curr);
        visited[curr] = true;
        for(int i=0;i<graph[curr].size();i++){
            DFS(graph,graph[curr].get(i).dest,visited);
        }
    }

    // Print all paths
    public static void printAllPaths(ArrayList<Edge> graph[], boolean visited[], int curr, String path, int tar){
        if(curr==tar){
            System.out.println(path);
            return;
        }

        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);

            if(!visited[e.dest]){
                visited[curr] = true;
                printAllPaths(graph, visited, e.dest, path+e.dest, tar);
                visited[curr]= false;
            }
        }
    }

    public static void main(String[] args){
        int V = 7;

        ArrayList<Edge> graph[] = new ArrayList[V];

        createGraph(graph);

        // showNeighbours(graph,2);

        // // BREADTH FIRST SEARCH
        // // BFS(graph, 0);

        // // BFS of graph which is not fully connected
        
        // boolean visited[] = new boolean[V];

        // for(int i=0;i<graph.length;i++){
        //     if(visited[i]==false){
            //         BFS2(graph,i,visited);
        //     }
        // }
        
        // DEPTH FIRST SEARCH
        // boolean visited[] = new boolean[V];
        // // DFS(graph,0,visited);
        
        // // // BFS of graph which is not fully connected
        // for(int i=0;i<graph.length;i++){
        //     if(visited[i]==false){
        //         DFS(graph,i,visited);
        //     }
        // }
        
        int curr=0,tar = 5;
        boolean visited[] = new boolean[V];

        printAllPaths(graph, visited, curr, String.valueOf(curr), tar);
    }
}