import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class app1 {

    public static void main(String[] args) {
        JFrame f1 = new JFrame();
        f1.setSize(200, 200);
        f1.setVisible(true);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar mb = new JMenuBar();

        JMenu m = new JMenu("File");
        JMenuItem mi1 = new JMenuItem("open");
        JMenuItem mi2 = new JMenuItem("save");
        JMenuItem mi3 = new JMenuItem("Exit");

        m.add(mi1);
        m.add(mi2);
        m.add(mi3);

        /*
         * create a menu colors having three colors as menu item. addactionlisten to
         * each menu item that will change the background color of jframe or title of
         * the jframe.
         */

        mb.add(m);
        mb.setBounds(100, 150, 200, 100);

        f1.setJMenuBar(mb);
    }
}
