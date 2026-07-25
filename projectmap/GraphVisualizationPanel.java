import java.awt.*;
import javax.swing.*;

public class GraphVisualizationPanel extends JPanel {
    private SimulationGraph graph;
    private BFSSimulation bfsSimulation;
    private DFSSimulation dfsSimulation;
    private String currentAlgorithm;
    private int animationSpeed = 1000;  // milliseconds
    
    public GraphVisualizationPanel() {
        setBackground(new Color(240, 240, 240));
        currentAlgorithm = "NONE";
    }
    
    public void setGraph(SimulationGraph graph) {
        this.graph = graph;
        this.bfsSimulation = new BFSSimulation(graph);
        this.dfsSimulation = new DFSSimulation(graph);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        if (graph == null) return;
        
        // Draw edges
        g2d.setStroke(new BasicStroke(2));
        g2d.setColor(new Color(100, 100, 100));
        
        for (GraphEdge edge : graph.getEdges()) {
            GraphNode source = graph.getNode(edge.source);
            GraphNode destination = graph.getNode(edge.destination);
            
            g2d.drawLine(source.x, source.y, destination.x, destination.y);
            
            // Draw weight
            int midX = (source.x + destination.x) / 2;
            int midY = (source.y + destination.y) / 2;
            g2d.setColor(new Color(50, 50, 50));
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            g2d.drawString(String.valueOf(edge.weight), midX, midY);
        }
        
        // Draw nodes
        for (GraphNode node : graph.getNodes()) {
            drawNode(g2d, node);
        }
        
        // Draw algorithm info
        drawInfo(g2d);
    }
    
   private void drawNode(Graphics2D g2d, GraphNode node) {
    int radius = 25;
    
    // Set color based on state
    if (node.isProcessing) {
        g2d.setColor(new Color(255, 200, 0));
    } else if (node.visited) {
        g2d.setColor(new Color(100, 200, 100));
    } else {
        g2d.setColor(new Color(200, 200, 200));
    }
    
    g2d.fillOval(node.x - radius, node.y - radius, radius * 2, radius * 2);
    
    // Draw border
    g2d.setColor(new Color(50, 50, 50));
    g2d.setStroke(new BasicStroke(2));
    g2d.drawOval(node.x - radius, node.y - radius, radius * 2, radius * 2);
    
    // Draw node ID with distance
    g2d.setColor(Color.BLACK);
    g2d.setFont(new Font("Arial", Font.BOLD, 14));
    FontMetrics fm = g2d.getFontMetrics();
    String text = String.valueOf(node.id);
    int textX = node.x - fm.stringWidth(text) / 2;
    int textY = node.y + fm.getAscent() / 2;
    g2d.drawString(text, textX, textY);
}
    private void drawInfo(Graphics2D g2d) {
        g2d.setColor(new Color(50, 50, 50));
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        
        int y = 20;
        g2d.drawString("Algorithm: " + currentAlgorithm, 20, y);
        
        if (!currentAlgorithm.equals("NONE")) {
            if (currentAlgorithm.equals("BFS")) {
                g2d.drawString("Step: " + bfsSimulation.getCurrentStep(), 20, y + 25);
                g2d.drawString("Traversal: " + bfsSimulation.getTraversalOrder().toString(), 20, y + 50);
            } else if (currentAlgorithm.equals("DFS")) {
                g2d.drawString("Step: " + dfsSimulation.getCurrentStep(), 20, y + 25);
                g2d.drawString("Traversal: " + dfsSimulation.getTraversalOrder().toString(), 20, y + 50);
            }
        }
        
        // Draw legend
        g2d.setColor(new Color(200, 200, 200));
        g2d.fillRect(20, getHeight() - 90, 200, 80);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(20, getHeight() - 90, 200, 80);
        
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString("Legend:", 30, getHeight() - 75);
        
        g2d.setColor(new Color(200, 200, 200));
        g2d.fillOval(30, getHeight() - 60, 15, 15);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(30, getHeight() - 60, 15, 15);
        g2d.drawString("Unvisited", 55, getHeight() - 52);
        
        g2d.setColor(new Color(100, 200, 100));
        g2d.fillOval(30, getHeight() - 40, 15, 15);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(30, getHeight() - 40, 15, 15);
        g2d.drawString("Visited", 55, getHeight() - 32);
        
        g2d.setColor(new Color(255, 200, 0));
        g2d.fillOval(30, getHeight() - 20, 15, 15);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(30, getHeight() - 20, 15, 15);
        g2d.drawString("Processing", 55, getHeight() - 12);
    }
    
    public void startBFS(int startVertex) {
        currentAlgorithm = "BFS";
        bfsSimulation.start(startVertex);
        repaint();
    }
    
    public void startDFS(int startVertex) {
        currentAlgorithm = "DFS";
        dfsSimulation.start(startVertex);
        repaint();
    }
    
    public void nextStep() {
        if (currentAlgorithm.equals("BFS")) {
            bfsSimulation.nextStep();
        } else if (currentAlgorithm.equals("DFS")) {
            dfsSimulation.nextStep();
        }
        repaint();
    }
    
    public void setAnimationSpeed(int speed) {
        this.animationSpeed = speed;
    }
    
    public int getAnimationSpeed() {
        return animationSpeed;
    }
    
    public void reset() {
        currentAlgorithm = "NONE";
        graph.resetGraph();
        repaint();
    }
}