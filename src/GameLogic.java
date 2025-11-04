import java.awt.Color;

public class GameLogic implements GameUI.UIEventListener {
    
    private Variance.VarianceType[][] grid;
    private int playerRow, playerCol;
    private GameUI ui;
    
    // Constructor for game logic
    public GameLogic(GameUI ui) {
        this.ui = ui;
        ui.setEventListener(this);
        initialize();
    }
    
    // creates the array with randomized variances (Variance.VarianceType might be messy but it works for now)
    private void initialize() {
        
        grid = new Variance.VarianceType[5][5];
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                // Initialize each cell with a random Variance type using getRandomVarianceType from VarianceType ADT
                grid[row][col] = Variance.VarianceType.getRandomVarianceType();
            }
        }


        //Select a random starting point
        playerRow = (int) (Math.random() * 5);
        playerCol = (int) (Math.random() * 5);

        updateDisplay();
        ui.addDebugMessage("Game initialized");
    }
    
    // Listener for clicking on cells and moving
    @Override
    public void onCellClicked(int row, int col) {
        ui.addDebugMessage("Cell clicked: (" + row + ", " + col + ")");
        
        if (isValidMove(row, col)) {
            playerRow = row;
            playerCol = col;
            ui.addDebugMessage("Moved to: (" + row + ", " + col + ")");
        } else {
            ui.addDebugMessage("Invalid move to: (" + row + ", " + col + ")");
        }
        updateDisplay();
    }
    
    // Handles traversal and event rolling 
    @Override
    public void onTraverseClicked() {

        Variance.VarianceType currentVariance = grid[playerRow][playerCol];
        ui.addDebugMessage("Event rolled:" + currentVariance.rollEvent());
        ui.addDebugMessage("Traverse clicked");
        
        
    }
    
    @Override
    public void onResetClicked() {
        ui.addDebugMessage("Reset clicked");

        initialize();
        updateDisplay();
    }
    
    
    // Checks if the player can move in the 4 squares around the player.
    public Boolean isValidMove(int row, int col) {
        return (Math.abs(playerRow - row) + Math.abs(playerCol - col)) == 1;
    }

    // Updates the display, marking tiles with colors based on context
    public void updateDisplay() {
    for (int row = 0; row < 5; row++) {
        for (int col = 0; col < 5; col++) {
            String varianceName = getVarianceName(grid[row][col]);
            String displayText = varianceName;
            Color cellColor;
            boolean enabled;
            
            if (row == playerRow && col == playerCol) {
                displayText = "● " + varianceName;
                cellColor = Color.RED;
                enabled = true;
            } else if (isValidMove(row, col)) {

                displayText = "^ " + varianceName;
                cellColor = Color.LIGHT_GRAY;
                enabled = true;
            } else {
                cellColor = Color.LIGHT_GRAY;
                enabled = false;
            }
            
            ui.updateCell(row, col, cellColor, displayText, enabled);
        }
    }
    
    ui.updatePosition(playerRow, playerCol);
}

    private String getVarianceName(Variance.VarianceType variance) {
    String fullName = variance.getClass().getSimpleName();
    return fullName;
}



} 
