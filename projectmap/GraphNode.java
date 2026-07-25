public class GraphNode {
    public int id;
    public int x, y;  // Position for visualization
    public boolean visited;
    public boolean isProcessing;
    
    public GraphNode(int id, int x, int y) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.visited = false;
        this.isProcessing = false;
    }
}