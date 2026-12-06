import java.awt.Color;
import java.util.Date;
import javax.swing.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.time.YearMonth;
public class ExpenceMain extends javax.swing.JFrame {   
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ExpenceMain.class.getName());
    Storage obj;
    void refreshHome(){
        SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        YearMonth currentYearMonth = YearMonth.now();
        int m=currentYearMonth.getMonthValue();
        int y=currentYearMonth.getYear();
        String yearmonth=currentYearMonth.toString();
        jLabel14.setText(yearmonth);
        String month=String.valueOf(m);
        String year=String.valueOf(y);
        ArrayList<Double>data=obj.getIncomeExpense(month,year);
        String income=String.valueOf(data.get(0));
        double expense=data.get(1);
        jLabel16.setText(income);
        jLabel18.setText(String.valueOf(expense));
        double sav=Double.parseDouble(income)-expense;
        jLabel20.setText(String.valueOf(sav));
        ArrayList<Transaction>last5=obj.lastFive();
        DefaultTableModel model = (DefaultTableModel)last5table.getModel();
        model.setRowCount(0);
        for(Transaction i:last5){
            String d=formatter.format(i.date);
            model.addRow(new Object[]{
                i.type,
                i.category,
                i.amount,
                d,
                i.description
            });
        }
    }
    
    
    public ExpenceMain(Storage obj){
        //SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        this.obj=obj;
        initComponents();
        refreshHome();
        /*YearMonth currentYearMonth = YearMonth.now();
        int m=currentYearMonth.getMonthValue();
        int y=currentYearMonth.getYear();
        String yearmonth=currentYearMonth.toString();
        jLabel14.setText(yearmonth);
        String month=String.valueOf(m);
        String year=String.valueOf(y);
        ArrayList<Double>data=obj.getIncomeExpense(month,year);
        String income=String.valueOf(data.get(0));
        double expense=data.get(1);
        jLabel16.setText(income);
        jLabel18.setText(String.valueOf(expense));
        double sav=Double.parseDouble(income)-expense;
        jLabel20.setText(String.valueOf(sav));
        ArrayList<Transaction>last5=obj.lastFive();
        DefaultTableModel model = (DefaultTableModel)last5table.getModel();
        model.setRowCount(0);
        for(Transaction i:last5){
            String d=formatter.format(i.date);
            model.addRow(new Object[]{
                i.type,
                i.category,
                i.amount,
                d,
                i.description
            });
        }*/
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        heading = new javax.swing.JLabel();
        sidebarpanel = new javax.swing.JPanel();
        b1 = new javax.swing.JButton();
        b2 = new javax.swing.JButton();
        b3 = new javax.swing.JButton();
        b4 = new javax.swing.JButton();
        b5 = new javax.swing.JButton();
        b6 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        b7 = new javax.swing.JButton();
        b8 = new javax.swing.JButton();
        centerpanel = new javax.swing.JPanel();
        homepanel = new javax.swing.JPanel();
        l1 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        last5table = new javax.swing.JTable();
        addpanel = new javax.swing.JPanel();
        l3 = new javax.swing.JLabel();
        l4 = new javax.swing.JLabel();
        e1 = new javax.swing.JTextField();
        l5 = new javax.swing.JLabel();
        cb1 = new javax.swing.JComboBox<>();
        l6 = new javax.swing.JLabel();
        cb2 = new javax.swing.JComboBox<>();
        l7 = new javax.swing.JLabel();
        datechooser = new com.toedter.calendar.JDateChooser();
        l8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        area1 = new javax.swing.JTextArea();
        addbutton = new javax.swing.JButton();
        deletepanel = new javax.swing.JPanel();
        l9 = new javax.swing.JLabel();
        l10 = new javax.swing.JLabel();
        e2 = new javax.swing.JTextField();
        l11 = new javax.swing.JLabel();
        cb3 = new javax.swing.JComboBox<>();
        cb4 = new javax.swing.JComboBox<>();
        l12 = new javax.swing.JLabel();
        l13 = new javax.swing.JLabel();
        datechooser1 = new com.toedter.calendar.JDateChooser();
        deletebutton = new javax.swing.JButton();
        deletetable = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        deltable = new javax.swing.JTable();
        displayall = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        disptable = new javax.swing.JTable();
        monthlypanel = new javax.swing.JPanel();
        l2 = new javax.swing.JLabel();
        mch = new com.toedter.calendar.JMonthChooser();
        jButton2 = new javax.swing.JButton();
        e3 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        mtablepanel = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        mtable = new javax.swing.JTable();
        green = new javax.swing.JLabel();
        red = new javax.swing.JLabel();
        insghtpanel = new javax.swing.JPanel();
        l14 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        mch1 = new com.toedter.calendar.JMonthChooser();
        jLabel5 = new javax.swing.JLabel();
        e4 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        ipanel = new javax.swing.JPanel();
        l15 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        e5 = new javax.swing.JTextField();
        e6 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        e7 = new javax.swing.JTextField();
        e8 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        e9 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        e10 = new javax.swing.JTextField();
        e11 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        e12 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        heading.setFont(new java.awt.Font("Sylfaen", 1, 24)); // NOI18N
        heading.setText("EXPENCE MANAGEMENT SYSTEM");

        sidebarpanel.setBackground(new java.awt.Color(204, 255, 204));
        sidebarpanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        b1.setText("ADD");
        b1.addActionListener(this::b1ActionPerformed);

        b2.setText("DELETE");
        b2.addActionListener(this::b2ActionPerformed);

        b3.setText("MONTHLY");
        b3.addActionListener(this::b3ActionPerformed);

        b4.setText("EXIT");
        b4.addActionListener(this::b4ActionPerformed);

        b5.setText("ALL TRANSACTION");
        b5.addActionListener(this::b5ActionPerformed);

        b6.setText("INSIGHTS");
        b6.addActionListener(this::b6ActionPerformed);

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        jLabel1.setText("MENU ");

        b7.setText("SAVE");
        b7.addActionListener(this::b7ActionPerformed);

        b8.setText("HOME");
        b8.addActionListener(this::b8ActionPerformed);

        javax.swing.GroupLayout sidebarpanelLayout = new javax.swing.GroupLayout(sidebarpanel);
        sidebarpanel.setLayout(sidebarpanelLayout);
        sidebarpanelLayout.setHorizontalGroup(
            sidebarpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarpanelLayout.createSequentialGroup()
                .addGroup(sidebarpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarpanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(sidebarpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(b5)
                            .addComponent(b6)
                            .addComponent(b3)
                            .addComponent(b2)
                            .addComponent(b4)
                            .addComponent(b1)))
                    .addGroup(sidebarpanelLayout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel1))
                    .addGroup(sidebarpanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(b7))
                    .addGroup(sidebarpanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(b8)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        sidebarpanelLayout.setVerticalGroup(
            sidebarpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarpanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addGap(26, 26, 26)
                .addComponent(b1)
                .addGap(18, 18, 18)
                .addComponent(b2)
                .addGap(18, 18, 18)
                .addComponent(b3)
                .addGap(18, 18, 18)
                .addComponent(b5)
                .addGap(18, 18, 18)
                .addComponent(b6)
                .addGap(18, 18, 18)
                .addComponent(b7)
                .addGap(11, 11, 11)
                .addComponent(b8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(b4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        centerpanel.setLayout(new java.awt.CardLayout());

        l1.setFont(new java.awt.Font("SimSun-ExtG", 1, 24)); // NOI18N
        l1.setText("Dashboard");

        jLabel14.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel14.setText("YEAR-MONTH");

        jLabel15.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel15.setText("TOTAL INCOME OF CURRENT MONTH");

        jLabel16.setBackground(new java.awt.Color(255, 255, 255));
        jLabel16.setFont(new java.awt.Font("Yu Gothic", 1, 12)); // NOI18N
        jLabel16.setText("<INCOME>");

        jLabel17.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel17.setText("TOTAL EXPENSE OF CURRENT MONTH");

        jLabel18.setBackground(new java.awt.Color(255, 255, 255));
        jLabel18.setFont(new java.awt.Font("Yu Gothic", 1, 12)); // NOI18N
        jLabel18.setText("<EXPENSE>");

        jLabel19.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel19.setText("NET SAVING OF THIS MONTH");

        jLabel20.setBackground(new java.awt.Color(255, 255, 255));
        jLabel20.setFont(new java.awt.Font("Yu Gothic", 1, 12)); // NOI18N
        jLabel20.setText("<SAVING>");

        jLabel21.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel21.setText("LAST 5 TRANSACTIONS");

        last5table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "TYPE", "CATEGORY", "AMOUNT", "DATE", "DESCRIPTION"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane5.setViewportView(last5table);

        javax.swing.GroupLayout homepanelLayout = new javax.swing.GroupLayout(homepanel);
        homepanel.setLayout(homepanelLayout);
        homepanelLayout.setHorizontalGroup(
            homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(homepanelLayout.createSequentialGroup()
                .addGroup(homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(homepanelLayout.createSequentialGroup()
                        .addGroup(homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(homepanelLayout.createSequentialGroup()
                                .addGap(156, 156, 156)
                                .addComponent(l1))
                            .addGroup(homepanelLayout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addGroup(homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel14)
                                    .addGroup(homepanelLayout.createSequentialGroup()
                                        .addComponent(jLabel15)
                                        .addGap(24, 24, 24)
                                        .addComponent(jLabel16))
                                    .addGroup(homepanelLayout.createSequentialGroup()
                                        .addGroup(homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel17)
                                            .addComponent(jLabel19)
                                            .addComponent(jLabel21, javax.swing.GroupLayout.Alignment.TRAILING))
                                        .addGap(19, 19, 19)
                                        .addGroup(homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel20)
                                            .addComponent(jLabel18))))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 476, Short.MAX_VALUE))
                .addContainerGap())
        );
        homepanelLayout.setVerticalGroup(
            homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(homepanelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(l1)
                .addGap(28, 28, 28)
                .addComponent(jLabel14)
                .addGap(18, 18, 18)
                .addGroup(homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(jLabel16))
                .addGap(18, 18, 18)
                .addGroup(homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(jLabel18))
                .addGap(18, 18, 18)
                .addGroup(homepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(jLabel20))
                .addGap(18, 18, 18)
                .addComponent(jLabel21)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        centerpanel.add(homepanel, "card2");

        l3.setFont(new java.awt.Font("SimSun-ExtG", 1, 24)); // NOI18N
        l3.setText("ADD EXPENSE WINDOW");

        l4.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l4.setText("Enter amount");

        l5.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l5.setText("Select Type");

        cb1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "INCOME", "EXPENSE" }));
        cb1.addActionListener(this::cb1ActionPerformed);

        l6.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l6.setText("Select category");

        l7.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l7.setText("Select Date");

        datechooser.setDateFormatString("yyyy-MM-dd");

        l8.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l8.setText("Enter Description");

        area1.setColumns(20);
        area1.setRows(5);
        jScrollPane1.setViewportView(area1);

        addbutton.setText("ADD ");
        addbutton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addbuttonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                addbuttonMouseExited(evt);
            }
        });
        addbutton.addActionListener(this::addbuttonActionPerformed);

        javax.swing.GroupLayout addpanelLayout = new javax.swing.GroupLayout(addpanel);
        addpanel.setLayout(addpanelLayout);
        addpanelLayout.setHorizontalGroup(
            addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addpanelLayout.createSequentialGroup()
                .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(addpanelLayout.createSequentialGroup()
                        .addGap(114, 114, 114)
                        .addComponent(l3))
                    .addGroup(addpanelLayout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(l5)
                            .addGroup(addpanelLayout.createSequentialGroup()
                                .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(l4)
                                    .addComponent(l6)
                                    .addComponent(l7)
                                    .addComponent(l8))
                                .addGap(18, 18, 18)
                                .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cb1, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(e1, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cb2, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(datechooser, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(addpanelLayout.createSequentialGroup()
                                .addGap(113, 113, 113)
                                .addComponent(addbutton)))))
                .addContainerGap(71, Short.MAX_VALUE))
        );
        addpanelLayout.setVerticalGroup(
            addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addpanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(l3)
                .addGap(30, 30, 30)
                .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l4)
                    .addComponent(e1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l5)
                    .addComponent(cb1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l6)
                    .addComponent(cb2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(l7)
                    .addComponent(datechooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(addpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(l8)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(addbutton)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        centerpanel.add(addpanel, "card3");

        l9.setFont(new java.awt.Font("SimSun-ExtG", 1, 24)); // NOI18N
        l9.setText("DELETE EXPENSE WINDOW");

        l10.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l10.setText("Enter amount");

        l11.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l11.setText("Select Type");

        cb3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "INCOME", "EXPENSE" }));
        cb3.addActionListener(this::cb3ActionPerformed);

        l12.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l12.setText("Select category");

        l13.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14)); // NOI18N
        l13.setText("Select Date");

        datechooser1.setDateFormatString("yyyy-MM-dd");

        deletebutton.setText("DELETE");
        deletebutton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deletebuttonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                deletebuttonMouseExited(evt);
            }
        });
        deletebutton.addActionListener(this::deletebuttonActionPerformed);

        javax.swing.GroupLayout deletepanelLayout = new javax.swing.GroupLayout(deletepanel);
        deletepanel.setLayout(deletepanelLayout);
        deletepanelLayout.setHorizontalGroup(
            deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(deletepanelLayout.createSequentialGroup()
                .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(deletepanelLayout.createSequentialGroup()
                            .addGap(99, 99, 99)
                            .addComponent(l9))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, deletepanelLayout.createSequentialGroup()
                            .addGap(64, 64, 64)
                            .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(l11)
                                .addGroup(deletepanelLayout.createSequentialGroup()
                                    .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(l10)
                                        .addComponent(l12)
                                        .addComponent(l13))
                                    .addGap(18, 18, 18)
                                    .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(cb3, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(e2, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(cb4, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(datechooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(deletepanelLayout.createSequentialGroup()
                        .addGap(159, 159, 159)
                        .addComponent(deletebutton)))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        deletepanelLayout.setVerticalGroup(
            deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(deletepanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(l9)
                .addGap(26, 26, 26)
                .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l10)
                    .addComponent(e2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l11)
                    .addComponent(cb3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l12)
                    .addComponent(cb4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(deletepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(l13)
                    .addComponent(datechooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addComponent(deletebutton)
                .addContainerGap(142, Short.MAX_VALUE))
        );

        centerpanel.add(deletepanel, "card4");

        jButton1.setText("DELETE SELECTED");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        deltable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "SELECT", "TYPE", "CATEGORY", "AMOUNT", "DESCRIPTION", "DATE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        deltable.setColumnSelectionAllowed(true);
        deltable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane3.setViewportView(deltable);
        deltable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout deletetableLayout = new javax.swing.GroupLayout(deletetable);
        deletetable.setLayout(deletetableLayout);
        deletetableLayout.setHorizontalGroup(
            deletetableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(deletetableLayout.createSequentialGroup()
                .addGap(168, 168, 168)
                .addComponent(jButton1)
                .addContainerGap(187, Short.MAX_VALUE))
            .addGroup(deletetableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(deletetableLayout.createSequentialGroup()
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        deletetableLayout.setVerticalGroup(
            deletetableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, deletetableLayout.createSequentialGroup()
                .addContainerGap(322, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(64, 64, 64))
            .addGroup(deletetableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, deletetableLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(96, Short.MAX_VALUE)))
        );

        centerpanel.add(deletetable, "card5");

        disptable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "DATE", "TYPE", "CATEGORY", "AMOUNT", "DESCRIPTION"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        disptable.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(disptable);

        javax.swing.GroupLayout displayallLayout = new javax.swing.GroupLayout(displayall);
        displayall.setLayout(displayallLayout);
        displayallLayout.setHorizontalGroup(
            displayallLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 482, Short.MAX_VALUE)
            .addGroup(displayallLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 482, Short.MAX_VALUE))
        );
        displayallLayout.setVerticalGroup(
            displayallLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 409, Short.MAX_VALUE)
            .addGroup(displayallLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, displayallLayout.createSequentialGroup()
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 403, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        centerpanel.add(displayall, "card6");

        l2.setFont(new java.awt.Font("SimSun-ExtG", 1, 24)); // NOI18N
        l2.setText("MONTHLY DATA");

        jButton2.setText("SELECT");
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButton2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButton2MouseExited(evt);
            }
        });
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jLabel6.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        jLabel6.setText("ENTER YEAR");

        jLabel7.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        jLabel7.setText("SELECT MONTH");

        javax.swing.GroupLayout monthlypanelLayout = new javax.swing.GroupLayout(monthlypanel);
        monthlypanel.setLayout(monthlypanelLayout);
        monthlypanelLayout.setHorizontalGroup(
            monthlypanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(monthlypanelLayout.createSequentialGroup()
                .addGroup(monthlypanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(monthlypanelLayout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(l2))
                    .addGroup(monthlypanelLayout.createSequentialGroup()
                        .addGap(174, 174, 174)
                        .addComponent(jButton2)))
                .addContainerGap(186, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, monthlypanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(monthlypanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6))
                .addGap(33, 33, 33)
                .addGroup(monthlypanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(mch, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(e3))
                .addGap(99, 99, 99))
        );
        monthlypanelLayout.setVerticalGroup(
            monthlypanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(monthlypanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(l2)
                .addGap(56, 56, 56)
                .addGroup(monthlypanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(monthlypanelLayout.createSequentialGroup()
                        .addComponent(mch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addGroup(monthlypanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(e3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)))
                    .addComponent(jLabel7))
                .addGap(27, 27, 27)
                .addComponent(jButton2)
                .addContainerGap(205, Short.MAX_VALUE))
        );

        centerpanel.add(monthlypanel, "card7");

        mtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "TYPE", "CATEGORY", "AMOUNT", "DATE", "DESCRIPTION"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane4.setViewportView(mtable);

        green.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                greenMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                greenMouseExited(evt);
            }
        });

        red.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                redMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                redMouseExited(evt);
            }
        });

        javax.swing.GroupLayout mtablepanelLayout = new javax.swing.GroupLayout(mtablepanel);
        mtablepanel.setLayout(mtablepanelLayout);
        mtablepanelLayout.setHorizontalGroup(
            mtablepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 482, Short.MAX_VALUE)
            .addGroup(mtablepanelLayout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(mtablepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(red, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
                    .addComponent(green, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        mtablepanelLayout.setVerticalGroup(
            mtablepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mtablepanelLayout.createSequentialGroup()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(green, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(red, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 18, Short.MAX_VALUE))
        );

        centerpanel.add(mtablepanel, "card8");

        l14.setFont(new java.awt.Font("SimSun-ExtG", 1, 24)); // NOI18N
        l14.setText("INSIGHTS");

        jLabel4.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        jLabel4.setText("SELECT MONTH");

        jLabel5.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        jLabel5.setText("ENTER YEAR");

        jButton3.setText("SELECT");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        javax.swing.GroupLayout insghtpanelLayout = new javax.swing.GroupLayout(insghtpanel);
        insghtpanel.setLayout(insghtpanelLayout);
        insghtpanelLayout.setHorizontalGroup(
            insghtpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insghtpanelLayout.createSequentialGroup()
                .addGroup(insghtpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(insghtpanelLayout.createSequentialGroup()
                        .addGap(175, 175, 175)
                        .addComponent(l14))
                    .addGroup(insghtpanelLayout.createSequentialGroup()
                        .addGap(102, 102, 102)
                        .addGroup(insghtpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(30, 30, 30)
                        .addGroup(insghtpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(mch1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(e4)))
                    .addGroup(insghtpanelLayout.createSequentialGroup()
                        .addGap(172, 172, 172)
                        .addComponent(jButton3)))
                .addContainerGap(127, Short.MAX_VALUE))
        );
        insghtpanelLayout.setVerticalGroup(
            insghtpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insghtpanelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(l14)
                .addGap(44, 44, 44)
                .addGroup(insghtpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(mch1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(insghtpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(e4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addComponent(jButton3)
                .addContainerGap(196, Short.MAX_VALUE))
        );

        centerpanel.add(insghtpanel, "card9");

        l15.setFont(new java.awt.Font("SimSun-ExtG", 1, 24)); // NOI18N
        l15.setText("INSIGHTS OF THE MONTH");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("TOTAL INCOME");

        e5.setEditable(false);
        e5.setBackground(new java.awt.Color(0, 0, 0));
        e5.setForeground(new java.awt.Color(102, 255, 102));

        e6.setEditable(false);
        e6.setBackground(new java.awt.Color(0, 0, 0));
        e6.setForeground(new java.awt.Color(255, 0, 51));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("TOTAL EXPENSE");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel8.setText("AVG DAILY EXPENSE");

        e7.setEditable(false);
        e7.setBackground(new java.awt.Color(0, 0, 0));
        e7.setForeground(new java.awt.Color(255, 0, 51));

        e8.setEditable(false);
        e8.setBackground(new java.awt.Color(0, 0, 0));
        e8.setForeground(new java.awt.Color(102, 255, 102));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel9.setText("TOT. TRANSACTION");

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel10.setText("MONTLY SAVING");

        e9.setEditable(false);
        e9.setBackground(new java.awt.Color(0, 0, 0));
        e9.setForeground(new java.awt.Color(102, 255, 102));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel11.setText("HEIGHEST EXPENSE");

        e10.setEditable(false);
        e10.setBackground(new java.awt.Color(0, 0, 0));
        e10.setForeground(new java.awt.Color(102, 255, 102));

        e11.setEditable(false);
        e11.setBackground(new java.awt.Color(0, 0, 0));
        e11.setForeground(new java.awt.Color(102, 255, 102));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel12.setText("HIGH EXPENSE CATEGORY");

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel13.setText("INCOME TO EXPENSE RATIO");

        e12.setEditable(false);
        e12.setBackground(new java.awt.Color(0, 0, 0));
        e12.setForeground(new java.awt.Color(102, 255, 102));

        javax.swing.GroupLayout ipanelLayout = new javax.swing.GroupLayout(ipanel);
        ipanel.setLayout(ipanelLayout);
        ipanelLayout.setHorizontalGroup(
            ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ipanelLayout.createSequentialGroup()
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ipanelLayout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13))
                        .addGap(28, 28, 28)
                        .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(e5, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                            .addComponent(e6)
                            .addComponent(e7)
                            .addComponent(e8)
                            .addComponent(e9)
                            .addComponent(e10)
                            .addComponent(e11)
                            .addComponent(e12)))
                    .addGroup(ipanelLayout.createSequentialGroup()
                        .addGap(82, 82, 82)
                        .addComponent(l15)))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        ipanelLayout.setVerticalGroup(
            ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ipanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(l15)
                .addGap(37, 37, 37)
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(e5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(e6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(e7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(e8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(18, 18, 18)
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(e9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(e10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(e11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addGap(18, 18, 18)
                .addGroup(ipanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(e12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        centerpanel.add(ipanel, "card10");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sidebarpanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(centerpanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(heading)
                .addGap(115, 115, 115))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(heading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(sidebarpanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(centerpanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void b4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b4ActionPerformed
        obj.save();
        System.exit(0);
    }//GEN-LAST:event_b4ActionPerformed

    private void b1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b1ActionPerformed
        centerpanel.removeAll();
        centerpanel.add(addpanel);
        centerpanel.repaint();
        centerpanel.revalidate();
    }//GEN-LAST:event_b1ActionPerformed

    private void cb1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cb1ActionPerformed
        String k=(String)cb1.getSelectedItem();
        if(k.equals("INCOME")){
            cb2.removeAllItems();
            cb2.addItem("SALARY");
            cb2.addItem("INVESTMENT RETURNS");
            cb2.addItem("OTHERS");
        }
        else{
            cb2.removeAllItems();
            cb2.addItem("FOOD");
            cb2.addItem("TRAVEL");
            cb2.addItem("EDUCATION");
            cb2.addItem("SHOPPING");
            cb2.addItem("OTHERS");
        }
    }//GEN-LAST:event_cb1ActionPerformed

    private void addbuttonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addbuttonMouseEntered
        addbutton.setBackground(Color.green);
    }//GEN-LAST:event_addbuttonMouseEntered

    private void addbuttonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addbuttonMouseExited
       addbutton.setBackground(null);
    }//GEN-LAST:event_addbuttonMouseExited

    private void addbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbuttonActionPerformed
        try{
            double amount=Double.parseDouble(e1.getText());
            if(amount<=0){throw new Errors("INVALID AMOUNT GIVEN");}
            String type=(String)cb1.getSelectedItem();
            String category=(String)cb2.getSelectedItem();
            Date d=datechooser.getDate();
            String description=area1.getText();
            Transaction t=new Transaction(amount,d,description,category,type);
            obj.add(t);
            e1.setText("");
            area1.setText("");
            JOptionPane.showMessageDialog(null, "Successfully added");
        }
        catch(Errors E){
            e1.setText("");
            area1.setText("");
            JOptionPane.showMessageDialog(null, E.getMessage());
        }
        catch(Exception E){
            JOptionPane.showMessageDialog(null, "Some Error has occured");
        }
    }//GEN-LAST:event_addbuttonActionPerformed

    private void b2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b2ActionPerformed
        centerpanel.removeAll();
        centerpanel.add(deletepanel);
        centerpanel.repaint();
        centerpanel.revalidate();
    }//GEN-LAST:event_b2ActionPerformed

    private void cb3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cb3ActionPerformed
        String k=(String)cb3.getSelectedItem();
        if(k.equals("INCOME")){
            cb4.removeAllItems();
            cb4.addItem("SALARY");
            cb4.addItem("INVESTMENT RETURNS");
            cb4.addItem("OTHERS");
        }
        else{
            cb4.removeAllItems();
            cb4.addItem("FOOD");
            cb4.addItem("TRAVEL");
            cb4.addItem("EDUCATION");
            cb4.addItem("SHOPPING");
            cb4.addItem("OTHERS");
        }
    }//GEN-LAST:event_cb3ActionPerformed

    private void deletebuttonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletebuttonMouseEntered
        deletebutton.setBackground(Color.red);
    }//GEN-LAST:event_deletebuttonMouseEntered

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        obj.save();
    }//GEN-LAST:event_formWindowClosing

    private void deletebuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebuttonActionPerformed
        try{
            double amount=Double.parseDouble(e2.getText());
            if(amount<=0){throw new Errors("INVALID AMOUNT GIVEN");}
            String type=(String)cb3.getSelectedItem();
            String category=(String)cb4.getSelectedItem();
            Date d=datechooser1.getDate();
            int k=obj.deleteData(amount,d,type,category);
            if(k==1){
                JOptionPane.showMessageDialog(null, "Successfully deleted");
                obj.save();
            }
            else if(k==2){
                JOptionPane.showMessageDialog(null, "Data not found");
            }
            else if(k==3){
                try{
                    centerpanel.removeAll();
                    centerpanel.add(deletetable);
                    centerpanel.repaint();
                    centerpanel.revalidate();
                    ArrayList<Transaction>deldata=obj.getDelData();
                    DefaultTableModel model = (DefaultTableModel)deltable.getModel();
                    SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
                    model.setRowCount(0);
                    for(Transaction i:deldata){
                        String tempd=formatter.format(i.date);
                        model.addRow(new Object[]{
                            false,
                            i.type,
                            i.category,
                            i.amount,
                            i.description,
                            tempd
                        });
                    }
                }
                catch(Exception E){}
            }
            else{
                JOptionPane.showMessageDialog(null, "Some Error has occured");
            }
            e2.setText("");
            
        }
        catch(Errors E){
            e1.setText("");
            
            JOptionPane.showMessageDialog(null, E.getMessage());
        }
        catch(Exception E){
            JOptionPane.showMessageDialog(null, "Some Error has occured");
        }
    }//GEN-LAST:event_deletebuttonActionPerformed

    private void deletebuttonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletebuttonMouseExited
        deletebutton.setBackground(null);
    }//GEN-LAST:event_deletebuttonMouseExited

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try{
            SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
            ArrayList<Transaction>values=new ArrayList<>();
            for(int i=0;i<deltable.getRowCount();i++){
                boolean selected=(boolean)deltable.getValueAt(i,0);
                if(selected){
                    String type=(String)deltable.getValueAt(i,1);
                    String category=(String)deltable.getValueAt(i,2);
                    double amount=(double)deltable.getValueAt(i,3);
                    String description=(String)deltable.getValueAt(i,4);
                    String temp=(String)deltable.getValueAt(i,5);
                    Date date=formatter.parse(temp);
                    Transaction t=new Transaction(amount,date,description,category,type);
                    values.add(t);
                }
            }
            obj.deleteMultiple(values);
            obj.save();
            centerpanel.removeAll();
            centerpanel.add(deletepanel);
            centerpanel.repaint();
            centerpanel.revalidate();
            JOptionPane.showMessageDialog(null, "Deleted successfully");
        }
        catch(Exception E){}
    }//GEN-LAST:event_jButton1ActionPerformed

    private void b7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b7ActionPerformed
        obj.save();
        JOptionPane.showMessageDialog(null,"Saved successfully");
    }//GEN-LAST:event_b7ActionPerformed

    private void b5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b5ActionPerformed
        SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        centerpanel.removeAll();
        centerpanel.add(displayall);
        centerpanel.repaint();
        centerpanel.revalidate();
        ArrayList<Transaction>data=obj.getData();
        DefaultTableModel model1=(DefaultTableModel)disptable.getModel();
        model1.setRowCount(0);
        for(Transaction i:data){
            String d=formatter.format(i.date);
            model1.addRow(new Object[]{
                d,
                i.type,
                i.category,
                i.amount,
                i.description
            });
        }
    }//GEN-LAST:event_b5ActionPerformed

    private void b8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b8ActionPerformed
        refreshHome();
        centerpanel.removeAll();
        centerpanel.add(homepanel);
        centerpanel.repaint();
        centerpanel.revalidate();
    }//GEN-LAST:event_b8ActionPerformed

    private void jButton2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseEntered
        jButton2.setBackground(Color.MAGENTA);
    }//GEN-LAST:event_jButton2MouseEntered

    private void jButton2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseExited
        jButton2.setBackground(null);
    }//GEN-LAST:event_jButton2MouseExited

    private void b3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b3ActionPerformed
        centerpanel.removeAll();
        centerpanel.add(monthlypanel);
        centerpanel.repaint();
        centerpanel.revalidate();
    }//GEN-LAST:event_b3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        try{
            int year=Integer.parseInt(e3.getText());
            System.out.println(year);
            if(year<1000||year>9999){throw new Errors("Invalid year given");}
            else{
                String y=Integer.toString(year);
                String m="";
                int a=mch.getMonth();
                a=a+1;
                if(a<10){
                    m=m+"0"+String.valueOf(a);
                }
                else{
                    m=m+String.valueOf(a);
                }
                ArrayList<Transaction>month=obj.getMonthly(m,y);
                if(month.isEmpty()){throw new Errors("NO DATA FOUND");}
                else{
                    centerpanel.removeAll();
                    centerpanel.add(mtablepanel);
                    centerpanel.repaint();
                    centerpanel.revalidate();
                    SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
                    DefaultTableModel model1=(DefaultTableModel)mtable.getModel();
                    model1.setRowCount(0);
                    double inc=0.0;
                    double exp=0.0;
                    for(Transaction i:month){
                        String d=formatter.format(i.date);
                        if(i.type.equals("INCOME")){
                                inc=inc+i.amount;
                        }
                        else{
                            exp=exp+i.amount;
                        }
                        model1.addRow(new Object[]{
                            i.type,
                            i.category,
                            i.amount,
                            d,
                            i.description
                            
                        });
                    }
                    String txt="TOTAL INCOME:"+inc+"\n";
                    green.setText(txt);
                    String text="TOTAL EXPENDITURE:"+exp+"\n";
                    red.setText(text);
                    
                }
            }    
        }
        catch(Errors E){
            JOptionPane.showMessageDialog(null,E.getMessage());
        }
        catch(Exception E){
            JOptionPane.showMessageDialog(null,"Some Error has occured");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void greenMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_greenMouseEntered
        green.setForeground(Color.green);
    }//GEN-LAST:event_greenMouseEntered

    private void greenMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_greenMouseExited
        green.setForeground(null);
    }//GEN-LAST:event_greenMouseExited

    private void redMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_redMouseEntered
        red.setForeground(Color.red);
    }//GEN-LAST:event_redMouseEntered

    private void redMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_redMouseExited
       red.setForeground(null);
    }//GEN-LAST:event_redMouseExited

    private void b6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b6ActionPerformed
        centerpanel.removeAll();
        centerpanel.add(insghtpanel);
        centerpanel.repaint();
        centerpanel.revalidate();
    }//GEN-LAST:event_b6ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        try{
            int year=Integer.parseInt(e4.getText());
            if(year<1000||year>9999){throw new Errors("Invalid year given");}
            else{
                String y=Integer.toString(year);
                String m="";
                int a=mch1.getMonth();
                a=a+1;
                if(a<10){
                    m=m+"0"+String.valueOf(a);
                }
                else{
                    m=m+String.valueOf(a);
                }
                ArrayList<Double>inc_exp=obj.getIncomeExpense(m,y);
                if(inc_exp.isEmpty()){throw new Errors("NO DATA FOUND");}
                else{
                    centerpanel.removeAll();
                    centerpanel.add(ipanel);
                    centerpanel.repaint();
                    centerpanel.revalidate();
                    e5.setText(Double.toString(inc_exp.get(0)));
                    e6.setText(Double.toString(inc_exp.get(1)));
                    e7.setText(Double.toString(inc_exp.get(2)));
                    e8.setText(Double.toString(inc_exp.get(3)));
                    double sav=(inc_exp.get(0))-(inc_exp.get(1));
                    e9.setText(Double.toString(sav));
                    if(sav>=0){e9.setForeground(Color.green);}
                    else{e9.setForeground(Color.red);}
                    e10.setText(Double.toString(inc_exp.get(4)));
                    String cat=obj.getCategory(m,y);
                    e11.setText(cat);
                    double ratio=inc_exp.get(0)/inc_exp.get(1);
                    e12.setText(Double.toString(ratio));
                }
            }
        }
        catch(Errors E){
            JOptionPane.showMessageDialog(null,E.getMessage());
        }
        catch(Exception E){
            JOptionPane.showMessageDialog(null,"Some Error has occured");
        }
    }//GEN-LAST:event_jButton3ActionPerformed
    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        Storage obj=new Storage();
        java.awt.EventQueue.invokeLater(() -> new ExpenceMain(obj).setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addbutton;
    private javax.swing.JPanel addpanel;
    private javax.swing.JTextArea area1;
    private javax.swing.JButton b1;
    private javax.swing.JButton b2;
    private javax.swing.JButton b3;
    private javax.swing.JButton b4;
    private javax.swing.JButton b5;
    private javax.swing.JButton b6;
    private javax.swing.JButton b7;
    private javax.swing.JButton b8;
    private javax.swing.JComboBox<String> cb1;
    private javax.swing.JComboBox<String> cb2;
    private javax.swing.JComboBox<String> cb3;
    private javax.swing.JComboBox<String> cb4;
    private javax.swing.JPanel centerpanel;
    private com.toedter.calendar.JDateChooser datechooser;
    private com.toedter.calendar.JDateChooser datechooser1;
    private javax.swing.JButton deletebutton;
    private javax.swing.JPanel deletepanel;
    private javax.swing.JPanel deletetable;
    private javax.swing.JTable deltable;
    private javax.swing.JPanel displayall;
    private javax.swing.JTable disptable;
    private javax.swing.JTextField e1;
    private javax.swing.JTextField e10;
    private javax.swing.JTextField e11;
    private javax.swing.JTextField e12;
    private javax.swing.JTextField e2;
    private javax.swing.JTextField e3;
    private javax.swing.JTextField e4;
    private javax.swing.JTextField e5;
    private javax.swing.JTextField e6;
    private javax.swing.JTextField e7;
    private javax.swing.JTextField e8;
    private javax.swing.JTextField e9;
    private javax.swing.JLabel green;
    private javax.swing.JLabel heading;
    private javax.swing.JPanel homepanel;
    private javax.swing.JPanel insghtpanel;
    private javax.swing.JPanel ipanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel l1;
    private javax.swing.JLabel l10;
    private javax.swing.JLabel l11;
    private javax.swing.JLabel l12;
    private javax.swing.JLabel l13;
    private javax.swing.JLabel l14;
    private javax.swing.JLabel l15;
    private javax.swing.JLabel l2;
    private javax.swing.JLabel l3;
    private javax.swing.JLabel l4;
    private javax.swing.JLabel l5;
    private javax.swing.JLabel l6;
    private javax.swing.JLabel l7;
    private javax.swing.JLabel l8;
    private javax.swing.JLabel l9;
    private javax.swing.JTable last5table;
    private com.toedter.calendar.JMonthChooser mch;
    private com.toedter.calendar.JMonthChooser mch1;
    private javax.swing.JPanel monthlypanel;
    private javax.swing.JTable mtable;
    private javax.swing.JPanel mtablepanel;
    private javax.swing.JLabel red;
    private javax.swing.JPanel sidebarpanel;
    // End of variables declaration//GEN-END:variables
}
