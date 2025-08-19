import javax.swing.*;
// this is advance java code.

public class NewMain {
    public static void main(String[] args){
        Table t =new Table();
    }
}

class Table{
    
    JFrame f1;
    
    public Table(){
    f1 = new JFrame("Write Example");
    f1.setSize(500, 500);
    f1.setLayout(null);
    f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    String[][] data = {{"1","Apple","5kg"}, 
                        {"2","Grapes","2kg"},{"3","oranges","6kg"},{"4","banana","7kg"},{"5","cheery","2.5kg"}, {"6","pineapple","7kg"}
                        };
     
    String[] cols = {"SN","Name","Weight"};
     
    JTable tbl = new JTable(data, cols);
    JScrollPane sp = new JScrollPane(tbl);
    sp.setBounds(200,250,200,200);
    f1.add(sp);
    f1.setVisible(true);
    }
}