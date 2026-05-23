import javax.swing.JFrame;

/////////////////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
/////////////////////////////////// Soheil Nouhi Babajan \\\\\\\\\\\\\\\\\\\\\\
/////////////////////// Data Stracture and Algorithms project NO.2 \\\\\\\\\\\\
///////////////////////////////////// id: 4012023039 \\\\\\\\\\\\\\\\\\\\\\\\\\\
/////////////////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

public class Main extends JFrame {
    Polynomial p;
    Main(){
         p = new Polynomial();
         if(p.flag)
         start();
    }
    public void start(){
        this.add(p);
        this.setTitle("graph");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setVisible(true);
        this.setLocationRelativeTo(null);

    }
     public static void main(String[] args) {
        new Main();
    }
}
