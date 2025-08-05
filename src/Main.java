import ui.ParkingManagementSystemUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Parking Management System...");
        
        // Set the look and feel to system default
        try {
            javax.swing.UIManager.setLookAndFeel(
                javax.swing.UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        // Launch the application on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            ParkingManagementSystemUI parkingSystem = new ParkingManagementSystemUI();
            parkingSystem.setVisible(true);
            System.out.println("Parking Management System launched successfully!");
        });
    }
}