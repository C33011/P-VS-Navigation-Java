public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            GameUI ui = new GameUI();
            new GameLogic(ui);
            ui.setVisible(true);
        });
    }
}  
