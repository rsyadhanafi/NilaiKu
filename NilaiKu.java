package nilaiku;

public class NilaiKu {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                LoginView login = new LoginView();
                login.setLocationRelativeTo(null);
                login.setVisible(true);
            }
        });
    }
}