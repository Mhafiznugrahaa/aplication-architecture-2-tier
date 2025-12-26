package worker.barang;

import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

// import api.BarangApiClient;
import service.BarangService;
import model.Barang;
import view.BarangFrame;

public class LoadBarangWorker extends SwingWorker<List<Barang>, Void> {
    private final BarangFrame frame;
    // private final BarangApiClient barangApiClient;
    private final BarangService barangService;

    public LoadBarangWorker(BarangFrame frame, BarangService barangService) {
        this.frame = frame;
        // this.barangApiClient = barangApiClient;
        this.barangService = barangService;
        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Loading barang data...");
    }

    @Override
    protected List<Barang> doInBackground() throws Exception {
        return barangService.getAllBarang();
    }

    @Override
    protected void done() {
        frame.getProgressBar().setIndeterminate(false);
        try {
            List<Barang> result = get();
            frame.getProgressBar().setString(result.size() + " records loaded");
        } catch (Exception e) {
            frame.getProgressBar().setString("Failed to load data");
            JOptionPane.showMessageDialog(frame,
                    "Error loading data: \n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}