import javax.swing.*;
import java.awt.*;

public class Hucre extends JButton {
    private int satir, sutun;
    private boolean mayinMi;
    private boolean acildiMi;
    private int komsuMayinSayisi;

    public Hucre(int satir, int sutun) {
        this.satir = satir;
        this.sutun = sutun;
        this.mayinMi = false;
        this.acildiMi = false;

        // Boyutu burada belirliyoruz (45x45 idealdir)
        this.setPreferredSize(new Dimension(45, 45));

        // Görsel Ayarlar
        this.setBackground(new Color(30, 30, 30)); // Tam siyah yerine koyu gri daha şık durur
        this.setForeground(Color.WHITE);
        this.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        this.setFocusPainted(false);
        this.setFont(new Font("Segoe UI", Font.BOLD, 18)); // Sayıları büyüttük
    }

    public int getSatir() { return satir; }
    public int getSutun() { return sutun; }
    public boolean isMayinMi() { return mayinMi; }
    public void setMayinMi(boolean mayinMi) { this.mayinMi = mayinMi; }
    public boolean isAcildiMi() { return acildiMi; }
    public void setAcildiMi(boolean acildiMi) { this.acildiMi = acildiMi; }
    public int getKomsuMayinSayisi() { return komsuMayinSayisi; }
    public void setKomsuMayinSayisi(int sayi) { this.komsuMayinSayisi = sayi; }

    public void hucreyiAc() {
        this.acildiMi = true;
        this.setBackground(new Color(70, 70, 70)); // Açılan hücre rengi
        if (mayinMi) {
            this.setText("💣");
            this.setBackground(Color.RED);
        } else if (komsuMayinSayisi > 0) {
            this.setText(String.valueOf(komsuMayinSayisi));
            // Sayıların rengini belirginleştirelim
            if(komsuMayinSayisi == 1) this.setForeground(Color.CYAN);
            else if(komsuMayinSayisi == 2) this.setForeground(Color.GREEN);
            else this.setForeground(Color.YELLOW);
        }
    }
}