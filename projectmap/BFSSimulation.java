import java.util.*;

public class BFSSimulation {
    private SimulationGraph graph;
    private List<Integer> traversalOrder;
    private Queue<Integer> queue;
    private boolean[] visited;
    private int currentStep;
    private boolean isRunning;
    
    public BFSSimulation(SimulationGraph graph) {
        this.graph = graph;
        this.traversalOrder = new ArrayList<>();
        this.queue = new LinkedList<>();
        this.visited = new boolean[graph.getNodes().size()];
        this.currentStep = 0;
        this.isRunning = false;
    }
    
    public void start(int startVertex) {
        graph.resetGraph();
        traversalOrder.clear();
        Arrays.fill(visited, false);
        queue.clear();
        currentStep = 0;
        isRunning = true;
        
        queue.add(startVertex);
        visited[startVertex] = true;
        graph.getNode(startVertex).isProcessing = true;
    }
    
    public boolean nextStep() {
        if (!isRunning) return false;
        
        if (queue.isEmpty()) {
            isRunning = false;
            return false;
        }
        
        int vertex = queue.poll();
        traversalOrder.add(vertex);
        graph.getNode(vertex).visited = true;
        graph.getNode(vertex).isProcessing = false;
        
        for (int neighbor : graph.getNeighbors(vertex)) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                queue.add(neighbor);
                graph.getNode(neighbor).isProcessing = true;
            }
        }
        
        currentStep++;
        return true;
    }
    
    public List<Integer> getTraversalOrder() {
        return traversalOrder;
    }
    
    public int getCurrentStep() {
        return currentStep;
    }
    
    public boolean isRunning() {
        return isRunning;
    }
}