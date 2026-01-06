import javax.swing.*;
import java.awt.*;

public class AnaPencere extends JFrame {
    public AnaPencere() {
        setTitle("Mayın Tarlası - Pro Sürüm");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Üst kısma bir bilgi paneli ekleyebiliriz (Opsiyonel)
        JLabel bilgiEtiketi = new JLabel("Mayınlardan Kaçın!", SwingConstants.CENTER);
        bilgiEtiketi.setFont(new Font("Arial", Font.BOLD, 20));
        bilgiEtiketi.setOpaque(true);
        bilgiEtiketi.setBackground(Color.DARK_GRAY);
        bilgiEtiketi.setForeground(Color.ORANGE);
        add(bilgiEtiketi, BorderLayout.NORTH);

        OyunPaneli panel = new OyunPaneli();
        add(panel, BorderLayout.CENTER);

        pack(); // Hücreler 45x45 olduğu için bu sefer kocaman bir pencere açılacak
        setLocationRelativeTo(null);
        setVisible(true);
    }
}