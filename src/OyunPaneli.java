import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class OyunPaneli extends JPanel {
    private final int BOYUT = 15;
    private final int MAYIN_SAYISI = 40; // 15x15 için 40 mayın daha dengeli
    private Hucre[][] matris = new Hucre[BOYUT][BOYUT];

    public OyunPaneli() {
        // GridLayout(satır, sütun, yatay boşluk, dikey boşluk)
        setLayout(new GridLayout(BOYUT, BOYUT, 2, 2));
        setBackground(Color.BLACK);
        bileşenleriOlustur();
        mayinlariYerlestir();
        sayilariHesapla();
    }

    private void bileşenleriOlustur() {
        for (int i = 0; i < BOYUT; i++) {
            for (int j = 0; j < BOYUT; j++) {
                matris[i][j] = new Hucre(i, j);
                matris[i][j].addActionListener(new HücreDinleyici());
                add(matris[i][j]);
            }
        }
    }

    private void mayinlariYerlestir() {
        Random rand = new Random();
        int yerlestirilenMayin = 0;
        while (yerlestirilenMayin < MAYIN_SAYISI) {
            int r = rand.nextInt(BOYUT);
            int c = rand.nextInt(BOYUT);
            if (!matris[r][c].isMayinMi()) {
                matris[r][c].setMayinMi(true);
                yerlestirilenMayin++;
            }
        }
    }

    private void sayilariHesapla() {
        for (int i = 0; i < BOYUT; i++) {
            for (int j = 0; j < BOYUT; j++) {
                if (!matris[i][j].isMayinMi()) {
                    int sayac = 0;
                    for (int x = -1; x <= 1; x++) {
                        for (int y = -1; y <= 1; y++) {
                            int ni = i + x;
                            int nj = j + y;
                            if (ni >= 0 && ni < BOYUT && nj >= 0 && nj < BOYUT && matris[ni][nj].isMayinMi()) {
                                sayac++;
                            }
                        }
                    }
                    matris[i][j].setKomsuMayinSayisi(sayac);
                }
            }
        }
    }

    private class HücreDinleyici implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Hucre tıklanan = (Hucre) e.getSource();
            if (tıklanan.isMayinMi()) {
                tıklanan.hucreyiAc();
                JOptionPane.showMessageDialog(null, "BOOM! Oyun Bitti.");
                System.exit(0);
            } else {
                hucreyiVeKomsulariAc(tıklanan.getSatir(), tıklanan.getSutun());
            }
        }
    }

    private void hucreyiVeKomsulariAc(int r, int c) {
        if (r < 0 || r >= BOYUT || c < 0 || c >= BOYUT || matris[r][c].isAcildiMi()) return;

        matris[r][c].hucreyiAc();

        if (matris[r][c].getKomsuMayinSayisi() == 0) {
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    hucreyiVeKomsulariAc(r + x, c + y);
                }
            }
        }
    }
}