package worker.barang;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

// import api.BarangApiClient;
import service.BarangService;
import model.Barang;
import view.BarangFrame;

public class UpdateBarangWorker extends SwingWorker<Void, Void> {
    private final BarangFrame frame;
    // private final BarangApiClient barangApiClient;
    private final BarangService barangService;
    private final Barang barang;

    public UpdateBarangWorker(BarangFrame frame, BarangService barangService, Barang barang) {
        this.frame = frame;
        // this.barangApiClient = barangApiClient;
        this.barangService = barangService;
        this.barang = barang;
        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Updating barang data...");
    }

    @Override
    protected Void doInBackground() throws Exception {
        barangService.UpdateBarang(barang);
        return null;
    }

    @Override
    protected void done() {
        frame.getProgressBar().setIndeterminate(false);
        try {
            get();
            frame.getProgressBar().setString("Barang updated successfully");
            JOptionPane.showMessageDialog(frame,
                    "Barang record has been updated.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            frame.getProgressBar().setString("Failed to update barang");
            JOptionPane.showMessageDialog(frame,
                    "Error updating data: \n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}