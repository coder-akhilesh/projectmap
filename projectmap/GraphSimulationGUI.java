import java.awt.*;
import javax.swing.*;

public class GraphSimulationGUI extends JFrame {
    private GraphVisualizationPanel visualizationPanel;
    private SimulationGraph graph;
    private Timer animationTimer;
    
    public GraphSimulationGUI() {
        setTitle("Graph Data Structure Simulation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Create visualization panel
        visualizationPanel = new GraphVisualizationPanel();
        mainPanel.add(visualizationPanel, BorderLayout.CENTER);
        
        // Create control panel
        JPanel controlPanel = createControlPanel();
        mainPanel.add(controlPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Create graph
        initializeGraph();
        
        setVisible(true);
    }
    
    private void initializeGraph() {
        graph = new SimulationGraph(6);
        
        // Add nodes with positions (circular layout)
        int centerX = 400;
        int centerY = 300;
        int radius = 150;
        
        for (int i = 0; i < 6; i++) {
            double angle = (2 * Math.PI * i) / 6;
            int x = (int) (centerX + radius * Math.cos(angle));
            int y = (int) (centerY + radius * Math.sin(angle));
            graph.addNode(new GraphNode(i, x, y));
        }
        
        // Add edges (creating a connected graph)
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 4);
        graph.addEdge(0, 2, 2);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 8);
        graph.addEdge(2, 4, 10);
        graph.addEdge(3, 4, 2);
        graph.addEdge(3, 5, 6);
        graph.addEdge(4, 5, 3);
        
        visualizationPanel.setGraph(graph);
    }
    private JPanel createInfoPanel() {
    JPanel panel = new JPanel();
    panel.setBackground(new Color(240, 240, 240));
    panel.setBorder(BorderFactory.createTitledBorder("Algorithm Info"));
    panel.setPreferredSize(new Dimension(250, 0));
    
    JTextArea textArea = new JTextArea();
    textArea.setEditable(false);
    textArea.setFont(new Font("Courier New", Font.PLAIN, 12));
    JScrollPane scrollPane = new JScrollPane(textArea);
    
    panel.add(scrollPane);
    return panel;
}
    private JPanel createControlPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(220, 220, 220));
        panel.setBorder(BorderFactory.createTitledBorder("Controls"));
        panel.setPreferredSize(new Dimension(0, 100));
        
        // Algorithm selection
        JLabel algorithmLabel = new JLabel("Start Vertex:");
        JSpinner startVertexSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 5, 1));
        
        // BFS Button
        JButton bfsButton = new JButton("Start BFS");
        bfsButton.setFont(new Font("Arial", Font.BOLD, 12));
        bfsButton.setBackground(new Color(100, 200, 100));
        bfsButton.setForeground(Color.WHITE);
        bfsButton.addActionListener(e -> {
            int startVertex = (Integer) startVertexSpinner.getValue();
            visualizationPanel.startBFS(startVertex);
        });
        
        // DFS Button
        JButton dfsButton = new JButton("Start DFS");
        dfsButton.setFont(new Font("Arial", Font.BOLD, 12));
        dfsButton.setBackground(new Color(100, 150, 200));
        dfsButton.setForeground(Color.WHITE);
        dfsButton.addActionListener(e -> {
            int startVertex = (Integer) startVertexSpinner.getValue();
            visualizationPanel.startDFS(startVertex);
        });
        // Add this in createControlPanel() method

        // Next Step Button
        JButton nextButton = new JButton("Next Step");
        nextButton.setFont(new Font("Arial", Font.BOLD, 12));
        nextButton.setBackground(new Color(200, 150, 100));
        nextButton.setForeground(Color.WHITE);
        nextButton.addActionListener(e -> visualizationPanel.nextStep());
        
        // Auto Play Button
        JButton autoPlayButton = new JButton("Auto Play");
        autoPlayButton.setFont(new Font("Arial", Font.BOLD, 12));
        autoPlayButton.setBackground(new Color(200, 100, 100));
        autoPlayButton.setForeground(Color.WHITE);
        autoPlayButton.addActionListener(e -> startAutoPlay());
        
        // Reset Button
        JButton resetButton = new JButton("Reset");
        resetButton.setFont(new Font("Arial", Font.BOLD, 12));
        resetButton.setBackground(new Color(150, 150, 150));
        resetButton.setForeground(Color.WHITE);
        resetButton.addActionListener(e -> {
            visualizationPanel.reset();
            if (animationTimer != null) animationTimer.stop();
        });
        
        // Speed Slider
        JLabel speedLabel = new JLabel("Speed:");
        JSlider speedSlider = new JSlider(100, 2000, 1000);
        speedSlider.setMajorTickSpacing(500);
        speedSlider.setMinorTickSpacing(50);
        speedSlider.setPaintTicks(true);
        speedSlider.addChangeListener(e -> 
            visualizationPanel.setAnimationSpeed(speedSlider.getValue())
        );
    
        // Add components
        panel.add(algorithmLabel);
        panel.add(startVertexSpinner);
        panel.add(bfsButton);
        panel.add(dfsButton);
        panel.add(nextButton);
        
        panel.add(autoPlayButton);
        panel.add(resetButton);
        panel.add(speedLabel);
        panel.add(speedSlider);
        
        return panel;
    }
    
    private void startAutoPlay() {
        if (animationTimer != null && animationTimer.isRunning()) {
            animationTimer.stop();
            return;
        }
        
        animationTimer = new Timer(visualizationPanel.getAnimationSpeed(), e -> {
            visualizationPanel.nextStep();
        });
        animationTimer.start();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GraphSimulationGUI::new);
    }
}
