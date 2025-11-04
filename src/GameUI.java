import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

// 95% of the code below is just taken from JSwing example repos. My work is in everything else, this is just to visualize everything
public class GameUI extends JFrame {
    
    private static final int GRID_SIZE = 5;
    private static final int CELL_SIZE = 80;
    
    private JButton[][] gridButtons;
    private JTextArea debugArea;
    private JLabel positionLabel;
    
    public interface UIEventListener {
        void onCellClicked(int row, int col);
        void onTraverseClicked();
        void onResetClicked();
    }
    
    private UIEventListener listener;
    
    public GameUI() {
        setupWindow();
        createComponents();
        layoutComponents();
    }
    
    private void setupWindow() {
        setTitle("5x5 Array Traversal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
    }
    
    private void createComponents() {
        gridButtons = new JButton[GRID_SIZE][GRID_SIZE];
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                btn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
                
                final int r = row;
                final int c = col;
                btn.addActionListener(e -> {
                    if (listener != null) listener.onCellClicked(r, c);
                });
                
                gridButtons[row][col] = btn;
            }
        }
        
        debugArea = new JTextArea(15, 25);
        debugArea.setEditable(false);
        debugArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        debugArea.setBackground(Color.BLACK);
        debugArea.setForeground(Color.GREEN);
        
        positionLabel = new JLabel("Position: (0, 0)");
        positionLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));
        
        JPanel gridPanel = new JPanel(new GridLayout(GRID_SIZE, GRID_SIZE, 2, 2));
        gridPanel.setBorder(BorderFactory.createTitledBorder("Array"));
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                gridPanel.add(gridButtons[row][col]);
            }
        }
        
        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        controlPanel.setPreferredSize(new Dimension(280, 0));
        
        JPanel topPanel = new JPanel();
        topPanel.add(positionLabel);
        controlPanel.add(topPanel, BorderLayout.NORTH);
        
        JScrollPane scrollPane = new JScrollPane(debugArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Debug"));
        controlPanel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        
        JButton traverseBtn = new JButton("Traverse");
        traverseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        traverseBtn.addActionListener(e -> {
            if (listener != null) listener.onTraverseClicked();
        });
        
        JButton resetBtn = new JButton("Reset");
        resetBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        resetBtn.addActionListener(e -> {
            if (listener != null) listener.onResetClicked();
        });
        
        buttonPanel.add(traverseBtn);
        buttonPanel.add(Box.createVerticalStrut(5));
        buttonPanel.add(resetBtn);
        controlPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(gridPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);
        
        pack();
    }
    
    
    public void setEventListener(UIEventListener listener) {
        this.listener = listener;
    }
    
    public void updateCell(int row, int col, Color color, String text, boolean enabled) {
        if (row >= 0 && row < GRID_SIZE && col >= 0 && col < GRID_SIZE) {
            gridButtons[row][col].setBackground(color);
            gridButtons[row][col].setText(text);
            gridButtons[row][col].setEnabled(enabled);
        }
    }
    
    public void updatePosition(int row, int col) {
        positionLabel.setText("Position: (" + row + ", " + col + ")");
    }
    
    public void addDebugMessage(String message) {
        String timestamp = java.time.LocalTime.now().toString().substring(0, 8);
        debugArea.append("[" + timestamp + "] " + message + "\n");
        debugArea.setCaretPosition(debugArea.getDocument().getLength());
    }
    
    public void clearDebug() {
        debugArea.setText("");
    }
    
    public void resetAllCells() {
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                updateCell(row, col, Color.LIGHT_GRAY, "", false);
            }
        }
    }
    
    public int getGridSize() {
        return GRID_SIZE;
    }
}  
