import javax.swing.*;
import java.awt.*;
import java.util.concurrent.CountDownLatch;

public class VisualKomputasiThread extends JFrame {

    private JProgressBar[] barSerial;
    private JProgressBar[] barParallel;
    private JLabel waktuSerial;
    private JLabel waktuParallel;
    private JButton tombolMulai;

    public VisualKomputasiThread() {
        setTitle("Simulasi Komputasi Serial vs Paralel");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        barSerial = new JProgressBar[4];
        barParallel = new JProgressBar[4];
        waktuSerial = new JLabel("Waktu: - ms", JLabel.CENTER);
        waktuParallel = new JLabel("Waktu: - ms", JLabel.CENTER);
        tombolMulai = new JButton("Jalankan Simulasi");

        setLayout(new BorderLayout(10, 10));
        add(panelUtama(), BorderLayout.CENTER);
        add(panelKontrol(), BorderLayout.SOUTH);

        tombolMulai.addActionListener(e -> mulaiSimulasi());
    }

    // ===== PANEL UTAMA =====
    private JPanel panelUtama() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(panelProses("MODE SERIAL", barSerial, waktuSerial, new Color(240, 220, 220)));
        panel.add(panelProses("MODE PARALEL", barParallel, waktuParallel, new Color(220, 240, 220)));

        return panel;
    }

    private JPanel panelProses(String judul, JProgressBar[] bars, JLabel waktu, Color warna) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(warna);
        panel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));

        JLabel lblJudul = new JLabel(judul, JLabel.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lblJudul, BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridLayout(4, 1, 5, 5));
        tengah.setOpaque(false);

        for (int i = 0; i < bars.length; i++) {
            bars[i] = new JProgressBar(0, 100);
            bars[i].setStringPainted(true);
            tengah.add(bars[i]);
        }

        panel.add(tengah, BorderLayout.CENTER);
        panel.add(waktu, BorderLayout.SOUTH);

        return panel;
    }

    // ===== PANEL KONTROL =====
    private JPanel panelKontrol() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel info = new JLabel(
                "<html><center>"
                + "<b>Serial:</b> Proses satu per satu (mudah & stabil)<br>"
                + "<b>Paralel:</b> Banyak proses bersamaan (lebih cepat)"
                + "</center></html>",
                JLabel.CENTER
        );

        panel.add(info, BorderLayout.CENTER);
        panel.add(tombolMulai, BorderLayout.SOUTH);

        return panel;
    }

    // ===== LOGIKA SIMULASI =====
    private void mulaiSimulasi() {
        tombolMulai.setEnabled(false);
        resetUI();

        // SERIAL
        new Thread(() -> {
            long mulai = System.currentTimeMillis();
            for (JProgressBar bar : barSerial) {
                jalankanTugas(bar);
            }
            long selesai = System.currentTimeMillis();
            waktuSerial.setText("Waktu: " + (selesai - mulai) + " ms");
            tombolMulai.setEnabled(true);
        }).start();

        // PARALEL
        new Thread(() -> {
            long mulai = System.currentTimeMillis();
            CountDownLatch latch = new CountDownLatch(barParallel.length);

            for (JProgressBar bar : barParallel) {
                new Thread(() -> {
                    jalankanTugas(bar);
                    latch.countDown();
                }).start();
            }

            try {
                latch.await();
            } catch (InterruptedException ignored) {}

            long selesai = System.currentTimeMillis();
            waktuParallel.setText("Waktu: " + (selesai - mulai) + " ms");
        }).start();
    }

    private void jalankanTugas(JProgressBar bar) {
        for (int i = 0; i <= 100; i++) {
            final int nilai = i;
            SwingUtilities.invokeLater(() -> bar.setValue(nilai));
            try {
                Thread.sleep(18);
            } catch (InterruptedException ignored) {}
        }
    }

    private void resetUI() {
        for (int i = 0; i < 4; i++) {
            barSerial[i].setValue(0);
            barParallel[i].setValue(0);
        }
        waktuSerial.setText("Menghitung...");
        waktuParallel.setText("Menghitung...");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VisualKomputasiThread().setVisible(true));
    }
}