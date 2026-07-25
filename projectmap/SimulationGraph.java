import java.util.*;

public class SimulationGraph {
    private List<GraphNode> nodes;
    private List<GraphEdge> edges;
    private int vertexCount;
    
    public SimulationGraph(int vertexCount) {
        this.vertexCount = vertexCount;
        this.nodes = new ArrayList<>();
        this.edges = new ArrayList<>();
    }
    
    public void addNode(GraphNode node) {
        nodes.add(node);
    }
    
    public void addEdge(int source, int destination, int weight) {
        edges.add(new GraphEdge(source, destination, weight));
    }
    
    public List<GraphNode> getNodes() {
        return nodes;
    }
    
    public List<GraphEdge> getEdges() {
        return edges;
    }
    
    public GraphNode getNode(int id) {
        return nodes.get(id);
    }
    
    public List<Integer> getNeighbors(int nodeId) {
        List<Integer> neighbors = new ArrayList<>();
        for (GraphEdge edge : edges) {
            if (edge.source == nodeId) {
                neighbors.add(edge.destination);
            } else if (edge.destination == nodeId) {
                neighbors.add(edge.source);
            }
        }
        return neighbors;
    }
    
    public void resetGraph() {
        for (GraphNode node : nodes) {
            node.visited = false;
            node.isProcessing = false;
        }
    }
}