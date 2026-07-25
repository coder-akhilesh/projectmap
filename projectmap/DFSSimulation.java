import java.util.*;

public class DFSSimulation {
    private SimulationGraph graph;
    private List<Integer> traversalOrder;
    private Stack<Integer> stack;
    private boolean[] visited;
    private int currentStep;
    private boolean isRunning;
    
    public DFSSimulation(SimulationGraph graph) {
        this.graph = graph;
        this.traversalOrder = new ArrayList<>();
        this.stack = new Stack<>();
        this.visited = new boolean[graph.getNodes().size()];
        this.currentStep = 0;
        this.isRunning = false;
    }
    
    public void start(int startVertex) {
        graph.resetGraph();
        traversalOrder.clear();
        Arrays.fill(visited, false);
        stack.clear();
        currentStep = 0;
        isRunning = true;
        
        stack.push(startVertex);
        visited[startVertex] = true;
        graph.getNode(startVertex).isProcessing = true;
    }
    
    public boolean nextStep() {
        if (!isRunning) return false;
        
        if (stack.isEmpty()) {
            isRunning = false;
            return false;
        }
        
        int vertex = stack.pop();
        traversalOrder.add(vertex);
        graph.getNode(vertex).visited = true;
        graph.getNode(vertex).isProcessing = false;
        
        List<Integer> neighbors = graph.getNeighbors(vertex);
        for (int i = neighbors.size() - 1; i >= 0; i--) {
            int neighbor = neighbors.get(i);
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                stack.push(neighbor);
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