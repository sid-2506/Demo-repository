
import java.util.ArrayList;
import java.util.Stack;

public class DirectedGraph {
    static class Edge{
        int src,dest;

        public Edge(int src, int dest){
            this.src = src;
            this.dest = dest;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

            // graph[0].add(new Edge(0,2));
            // graph[1].add(new Edge(1,0));
            // graph[2].add(new Edge(2,3));
            // graph[3].add(new Edge(3,0));

            // graph[0].add(new Edge(0, 1));
            // graph[2].add(new Edge(2, 1));
            // graph[2].add(new Edge(2, 3));
            // graph[3].add(new Edge(3, 4));
            // // graph[4].add(new Edge(4, 2));
            
            // graph[5].add(new Edge(5, 0));
            // graph[5].add(new Edge(5, 2));
            // graph[4].add(new Edge(4, 0));
            // graph[4].add(new Edge(4, 1));
            // graph[3].add(new Edge(3, 1));
            // graph[2].add(new Edge(2, 3));
            
            graph[0].add(new Edge(0, 1));
            graph[0].add(new Edge(0, 4));
            graph[1].add(new Edge(1, 0));
            graph[1].add(new Edge(1, 2));
            // graph[1].add(new Edge(1, 4));
            graph[2].add(new Edge(2, 1));
            graph[2].add(new Edge(2, 3));
            graph[3].add(new Edge(3, 2));
            graph[4].add(new Edge(4, 0));
            // graph[4].add(new Edge(4, 1));
            graph[4].add(new Edge(4, 5));
            graph[5].add(new Edge(5, 4));
    }

    public static boolean detectCycle(ArrayList<Edge> graph[],int curr,boolean []visited, boolean []recStack){
        visited[curr] = true;
        recStack[curr] = true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(recStack[e.dest]){
                return true;
            }else if(!visited[e.dest]){
                return detectCycle(graph, e.dest, visited, recStack);
            }
        }

        recStack[curr] = false;
        return false;
    }

    public static void topologicalSort(ArrayList<Edge> [] graph, boolean[] visited, int curr, Stack<Integer> stack){
        visited[curr] = true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!visited[e.dest]){
                topologicalSort(graph,visited,e.dest,stack);
            }
        }

        stack.push(curr);
    }

    // DETECT CYCLE IN UNDIRECTED GRAPH
    public static boolean  detectCycle2(ArrayList<Edge>[] graph,boolean []visited, int curr,int parent){
        visited[curr] = true;
        // System.out.println(curr);

        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);

            if(visited[e.dest]&&e.dest!=parent){
                return true;
            }else if(visited[e.dest]&&e.dest==parent){
                continue;
            }else{
                boolean res = detectCycle2(graph, visited, e.dest, curr);
                if(res){
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge> []graph = new ArrayList[V];

        boolean []visited = new boolean[V];
        
        createGraph(graph);
        
        // boolean []recStack = new boolean[V];
        // boolean isCycle = false; 
        // for(int i=0;i<V;i++){
        //     if(!visited[i]){
        //         boolean res = detectCycle(graph, i, visited, recStack);
        //         if(res){
        //             isCycle = true;
        //             break;
        //         }
        //     }
        // }
        // System.out.println(isCycle);

        // // TOPOLOGICAL SORT
        // // topologicalSort(graph,visited,0);
        // Stack<Integer> stack = new Stack<>();
        // for(int i=0;i<V;i++){
        //     if(!visited[i]){
        //         topologicalSort(graph, visited, i,stack);
        //     }
        // }

        // for(int i=0;i<V;i++){
        //     System.out.println(stack.pop());
        // }

        // CYCLE DETECTION IN UNDIRECTED GRAPH
        System.out.println(detectCycle2(graph,visited,0,-1));
    }
}