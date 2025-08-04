import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ExempleJtable extends JFrame {
    private JPanel container=new JPanel();
    private JTable table;
    private DefaultTableModel model;

    public ExempleJtable() {
        this.setTitle("Manipulation des Jtable");
        this.setSize(600, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        setLocationRelativeTo(null);


        this.setContentPane(container);
        //this.add(container);
        initComportement();
        this.setVisible(true);


    }
    private void initComportement(){
        model =new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("date");
        model.addColumn("UserName");
        model.addColumn("date");

        model.addRow(new Object[]{1,"Sawang","marc_ donald","2000-2006" });
        model.addRow(new Object[]{2,"Sawang","marc donald","2007-2008" });
        model.addRow(new Object[]{3,"TINKEU","hermione","2009-2010"});
        table=new JTable(model);
        container.add(new JScrollPane(table));




    }
}
