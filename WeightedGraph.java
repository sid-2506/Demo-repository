
import java.util.ArrayList;

class Edge{
    int src, dest, weight;

    public Edge(int src,int dest,int weight){
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }
}

class WeightedGraphDemo{
    int v = 4;
    ArrayList<Edge> graph[] =  new ArrayList[v];

    public WeightedGraphDemo() {
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,2,4));

        graph[1].add(new Edge(1,2,5));
        graph[1].add(new Edge(1,3,3));

        graph[2].add(new Edge(2,0,6));
        graph[2].add(new Edge(2,1,1));
        graph[2].add(new Edge(2,3,3));
    }

    public void printNeighbours(int v){
        for(int i=0;i<graph[v].size();i++){
            System.out.println(graph[v].get(i).dest+"-"+graph[v].get(i).weight);
        }
    }
}

public class WeightedGraph {
    public static void main(String[] args) {
        WeightedGraphDemo wGraph = new WeightedGraphDemo();

        wGraph.printNeighbours(2);
        wGraph.printNeighbours(1);
    }
}
