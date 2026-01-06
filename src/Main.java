public class Main {
    public static void main(String[] args) {
        // Swing arayüzünü güvenli bir iş parçacığında başlatıyoruz
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new AnaPencere();
            }
        });
    }
}