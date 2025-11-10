
public class CalculatorFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CalculatorFrame.class.getName());

    public CalculatorFrame() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtScreen = new javax.swing.JTextField();
        btnClear = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnParcent = new javax.swing.JButton();
        btnX = new javax.swing.JButton();
        btnMinus = new javax.swing.JButton();
        btnPlus = new javax.swing.JButton();
        btnEquals = new javax.swing.JButton();
        btnN9 = new javax.swing.JButton();
        btnN6 = new javax.swing.JButton();
        btnN3 = new javax.swing.JButton();
        btnDot = new javax.swing.JButton();
        btnN8 = new javax.swing.JButton();
        btnN7 = new javax.swing.JButton();
        btnN4 = new javax.swing.JButton();
        btnN1 = new javax.swing.JButton();
        btnN5 = new javax.swing.JButton();
        btnN2 = new javax.swing.JButton();
        btnN0 = new javax.swing.JButton();
        btnDivide = new javax.swing.JButton();
        btnOff = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        txtScreen.setEditable(false);
        txtScreen.setBackground(new java.awt.Color(0, 0, 0));
        txtScreen.setFont(new java.awt.Font("Dialog", 1, 48)); // NOI18N
        txtScreen.setForeground(new java.awt.Color(255, 255, 255));
        txtScreen.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtScreen.setText("0");
        txtScreen.setBorder(null);
        txtScreen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtScreenActionPerformed(evt);
            }
        });

        btnClear.setBackground(new java.awt.Color(91, 91, 91));
        btnClear.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnClear.setForeground(new java.awt.Color(197, 197, 197));
        btnClear.setText("AC");
        btnClear.setActionCommand("");
        btnClear.setAlignmentX(5.0F);
        btnClear.setAlignmentY(6.0F);
        btnClear.setBorder(null);
        btnClear.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnClear.setFocusable(false);
        btnClear.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnClear.setIconTextGap(50);
        btnClear.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnClear.setVerifyInputWhenFocusTarget(false);
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(91, 91, 91));
        btnDelete.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(197, 197, 197));
        btnDelete.setText("⌫");
        btnDelete.setActionCommand("");
        btnDelete.setAlignmentX(5.0F);
        btnDelete.setAlignmentY(6.0F);
        btnDelete.setBorder(null);
        btnDelete.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnDelete.setFocusable(false);
        btnDelete.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete.setIconTextGap(50);
        btnDelete.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnDelete.setVerifyInputWhenFocusTarget(false);
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnParcent.setBackground(new java.awt.Color(91, 91, 91));
        btnParcent.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnParcent.setForeground(new java.awt.Color(197, 197, 197));
        btnParcent.setText("%");
        btnParcent.setActionCommand("");
        btnParcent.setAlignmentX(5.0F);
        btnParcent.setAlignmentY(6.0F);
        btnParcent.setBorder(null);
        btnParcent.setBorderPainted(false);
        btnParcent.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnParcent.setFocusable(false);
        btnParcent.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnParcent.setIconTextGap(50);
        btnParcent.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnParcent.setVerifyInputWhenFocusTarget(false);
        btnParcent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnParcentActionPerformed(evt);
            }
        });

        btnX.setBackground(new java.awt.Color(255, 146, 0));
        btnX.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnX.setForeground(new java.awt.Color(255, 255, 255));
        btnX.setText("x");
        btnX.setActionCommand("");
        btnX.setAlignmentX(5.0F);
        btnX.setAlignmentY(6.0F);
        btnX.setBorder(null);
        btnX.setBorderPainted(false);
        btnX.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnX.setFocusable(false);
        btnX.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnX.setIconTextGap(50);
        btnX.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnX.setVerifyInputWhenFocusTarget(false);
        btnX.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXActionPerformed(evt);
            }
        });

        btnMinus.setBackground(new java.awt.Color(255, 146, 0));
        btnMinus.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnMinus.setForeground(new java.awt.Color(255, 255, 255));
        btnMinus.setText("-");
        btnMinus.setActionCommand("");
        btnMinus.setAlignmentX(5.0F);
        btnMinus.setAlignmentY(6.0F);
        btnMinus.setBorder(null);
        btnMinus.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnMinus.setFocusable(false);
        btnMinus.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnMinus.setIconTextGap(50);
        btnMinus.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnMinus.setVerifyInputWhenFocusTarget(false);
        btnMinus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMinusActionPerformed(evt);
            }
        });

        btnPlus.setBackground(new java.awt.Color(255, 146, 0));
        btnPlus.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnPlus.setForeground(new java.awt.Color(255, 255, 255));
        btnPlus.setText("+");
        btnPlus.setActionCommand("");
        btnPlus.setAlignmentX(5.0F);
        btnPlus.setAlignmentY(6.0F);
        btnPlus.setBorder(null);
        btnPlus.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnPlus.setFocusable(false);
        btnPlus.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPlus.setIconTextGap(50);
        btnPlus.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnPlus.setVerifyInputWhenFocusTarget(false);
        btnPlus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlusActionPerformed(evt);
            }
        });

        btnEquals.setBackground(new java.awt.Color(255, 146, 0));
        btnEquals.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnEquals.setForeground(new java.awt.Color(255, 255, 255));
        btnEquals.setText("=");
        btnEquals.setActionCommand("");
        btnEquals.setAlignmentX(5.0F);
        btnEquals.setAlignmentY(6.0F);
        btnEquals.setBorder(null);
        btnEquals.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnEquals.setFocusable(false);
        btnEquals.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEquals.setIconTextGap(50);
        btnEquals.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnEquals.setVerifyInputWhenFocusTarget(false);
        btnEquals.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEqualsActionPerformed(evt);
            }
        });

        btnN9.setBackground(new java.awt.Color(47, 47, 47));
        btnN9.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN9.setForeground(new java.awt.Color(197, 197, 197));
        btnN9.setText("9");
        btnN9.setActionCommand("");
        btnN9.setAlignmentX(5.0F);
        btnN9.setAlignmentY(6.0F);
        btnN9.setBorder(null);
        btnN9.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN9.setFocusable(false);
        btnN9.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN9.setIconTextGap(50);
        btnN9.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN9.setVerifyInputWhenFocusTarget(false);
        btnN9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN9ActionPerformed(evt);
            }
        });

        btnN6.setBackground(new java.awt.Color(47, 47, 47));
        btnN6.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN6.setForeground(new java.awt.Color(197, 197, 197));
        btnN6.setText("6");
        btnN6.setActionCommand("");
        btnN6.setAlignmentX(5.0F);
        btnN6.setAlignmentY(6.0F);
        btnN6.setBorder(null);
        btnN6.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN6.setFocusable(false);
        btnN6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN6.setIconTextGap(50);
        btnN6.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN6.setVerifyInputWhenFocusTarget(false);
        btnN6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN6ActionPerformed(evt);
            }
        });

        btnN3.setBackground(new java.awt.Color(47, 47, 47));
        btnN3.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN3.setForeground(new java.awt.Color(197, 197, 197));
        btnN3.setText("3");
        btnN3.setActionCommand("");
        btnN3.setAlignmentX(5.0F);
        btnN3.setAlignmentY(6.0F);
        btnN3.setBorder(null);
        btnN3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN3.setFocusable(false);
        btnN3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN3.setIconTextGap(50);
        btnN3.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN3.setVerifyInputWhenFocusTarget(false);
        btnN3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN3ActionPerformed(evt);
            }
        });

        btnDot.setBackground(new java.awt.Color(47, 47, 47));
        btnDot.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnDot.setForeground(new java.awt.Color(197, 197, 197));
        btnDot.setText(".");
        btnDot.setActionCommand("");
        btnDot.setAlignmentX(5.0F);
        btnDot.setAlignmentY(6.0F);
        btnDot.setBorder(null);
        btnDot.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnDot.setFocusable(false);
        btnDot.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDot.setIconTextGap(50);
        btnDot.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnDot.setVerifyInputWhenFocusTarget(false);
        btnDot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDotActionPerformed(evt);
            }
        });

        btnN8.setBackground(new java.awt.Color(47, 47, 47));
        btnN8.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN8.setForeground(new java.awt.Color(197, 197, 197));
        btnN8.setText("8");
        btnN8.setActionCommand("");
        btnN8.setAlignmentX(5.0F);
        btnN8.setAlignmentY(6.0F);
        btnN8.setBorder(null);
        btnN8.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN8.setFocusable(false);
        btnN8.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN8.setIconTextGap(50);
        btnN8.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN8.setVerifyInputWhenFocusTarget(false);
        btnN8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN8ActionPerformed(evt);
            }
        });

        btnN7.setBackground(new java.awt.Color(47, 47, 47));
        btnN7.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN7.setForeground(new java.awt.Color(197, 197, 197));
        btnN7.setText("7");
        btnN7.setActionCommand("");
        btnN7.setAlignmentX(5.0F);
        btnN7.setAlignmentY(6.0F);
        btnN7.setBorder(null);
        btnN7.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN7.setFocusable(false);
        btnN7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN7.setIconTextGap(50);
        btnN7.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN7.setVerifyInputWhenFocusTarget(false);
        btnN7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN7ActionPerformed(evt);
            }
        });

        btnN4.setBackground(new java.awt.Color(47, 47, 47));
        btnN4.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN4.setForeground(new java.awt.Color(197, 197, 197));
        btnN4.setText("4");
        btnN4.setActionCommand("");
        btnN4.setAlignmentX(5.0F);
        btnN4.setAlignmentY(6.0F);
        btnN4.setBorder(null);
        btnN4.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN4.setFocusable(false);
        btnN4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN4.setIconTextGap(50);
        btnN4.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN4.setVerifyInputWhenFocusTarget(false);
        btnN4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN4ActionPerformed(evt);
            }
        });

        btnN1.setBackground(new java.awt.Color(47, 47, 47));
        btnN1.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN1.setForeground(new java.awt.Color(197, 197, 197));
        btnN1.setText("1");
        btnN1.setActionCommand("");
        btnN1.setAlignmentX(5.0F);
        btnN1.setAlignmentY(6.0F);
        btnN1.setBorder(null);
        btnN1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN1.setFocusable(false);
        btnN1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN1.setIconTextGap(50);
        btnN1.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN1.setVerifyInputWhenFocusTarget(false);
        btnN1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN1ActionPerformed(evt);
            }
        });

        btnN5.setBackground(new java.awt.Color(47, 47, 47));
        btnN5.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN5.setForeground(new java.awt.Color(197, 197, 197));
        btnN5.setText("5");
        btnN5.setActionCommand("");
        btnN5.setAlignmentX(5.0F);
        btnN5.setAlignmentY(6.0F);
        btnN5.setBorder(null);
        btnN5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN5.setFocusable(false);
        btnN5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN5.setIconTextGap(50);
        btnN5.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN5.setVerifyInputWhenFocusTarget(false);
        btnN5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN5ActionPerformed(evt);
            }
        });

        btnN2.setBackground(new java.awt.Color(47, 47, 47));
        btnN2.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN2.setForeground(new java.awt.Color(197, 197, 197));
        btnN2.setText("2");
        btnN2.setActionCommand("");
        btnN2.setAlignmentX(5.0F);
        btnN2.setAlignmentY(6.0F);
        btnN2.setBorder(null);
        btnN2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN2.setFocusable(false);
        btnN2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN2.setIconTextGap(50);
        btnN2.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN2.setVerifyInputWhenFocusTarget(false);
        btnN2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN2ActionPerformed(evt);
            }
        });

        btnN0.setBackground(new java.awt.Color(47, 47, 47));
        btnN0.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnN0.setForeground(new java.awt.Color(197, 197, 197));
        btnN0.setText("0");
        btnN0.setActionCommand("");
        btnN0.setAlignmentX(5.0F);
        btnN0.setAlignmentY(6.0F);
        btnN0.setBorder(null);
        btnN0.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnN0.setFocusable(false);
        btnN0.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnN0.setIconTextGap(50);
        btnN0.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnN0.setVerifyInputWhenFocusTarget(false);
        btnN0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnN0ActionPerformed(evt);
            }
        });

        btnDivide.setBackground(new java.awt.Color(255, 146, 0));
        btnDivide.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnDivide.setForeground(new java.awt.Color(255, 255, 255));
        btnDivide.setText("÷");
        btnDivide.setToolTipText("");
        btnDivide.setActionCommand("");
        btnDivide.setAlignmentX(5.0F);
        btnDivide.setAlignmentY(6.0F);
        btnDivide.setBorder(null);
        btnDivide.setBorderPainted(false);
        btnDivide.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnDivide.setFocusable(false);
        btnDivide.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDivide.setIconTextGap(50);
        btnDivide.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnDivide.setVerifyInputWhenFocusTarget(false);
        btnDivide.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDivideActionPerformed(evt);
            }
        });

        btnOff.setBackground(new java.awt.Color(255, 0, 0));
        btnOff.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        btnOff.setForeground(new java.awt.Color(255, 255, 255));
        btnOff.setText("Off");
        btnOff.setActionCommand("");
        btnOff.setAlignmentX(5.0F);
        btnOff.setAlignmentY(6.0F);
        btnOff.setBorder(null);
        btnOff.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnOff.setFocusable(false);
        btnOff.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnOff.setIconTextGap(50);
        btnOff.setMargin(new java.awt.Insets(50, 2, 14, 14));
        btnOff.setVerifyInputWhenFocusTarget(false);
        btnOff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOffActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnN7, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnN4, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnN1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, 0)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnN8, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnN5, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnN2, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnN0, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnOff, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, 0)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnN3, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnDot, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnN6, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtScreen, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, 0)
                                        .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, 0)
                                        .addComponent(btnParcent, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(btnN9, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, 0)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnDivide, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(btnX, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnMinus, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(btnPlus, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(btnEquals, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(txtScreen, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnN4, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(btnN1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(77, 77, 77))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnParcent, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, 0)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(btnN7, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnN8, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(0, 0, 0)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(btnN5, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnN6, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(0, 0, 0)
                                    .addComponent(btnN2, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(0, 0, 0)
                                    .addComponent(btnN0, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(btnOff, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(154, 154, 154)
                                .addComponent(btnN3, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(btnDot, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addComponent(btnDivide, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnX, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnN9, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, 0)
                        .addComponent(btnMinus, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(btnPlus, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(btnEquals, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void typing(String caractere) {

        if(txtScreen.getText().equals("0")){
            txtScreen.setText(caractere);
        } else {
            if(caractere.equals(".") && txtScreen.getText().contains(".")){
            }else{
            
            txtScreen.setText(txtScreen.getText().concat(caractere)); }
        }

    }
    

    
    
    private void txtScreenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtScreenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtScreenActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        txtScreen.setText("0");
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        String actualScreen = txtScreen.getText();
        
        if(actualScreen.length() > 0 && !actualScreen.equals("0")){
            int length = actualScreen.length();
            String newLength = actualScreen.substring(0, length - 1);
            if(newLength.isEmpty()){
                txtScreen.setText("0");
            } else {
                txtScreen.setText(newLength);
            }
        
        }
        
    }//GEN-LAST:event_btnDeleteActionPerformed

        
    
    
    
    
    private void btnParcentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnParcentActionPerformed
        
        txtScreen.setText(txtScreen.getText().concat("÷"));
        String divideButton = txtScreen.getText();
        if(divideButton.contains("÷")){
        txtScreen.setText("");
        }
    }//GEN-LAST:event_btnParcentActionPerformed

    private void btnXActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXActionPerformed
       String current = txtScreen.getText().trim();

// Se estiver com "Undefined", começa do zero
if (current.equals("Undefined")) {
    txtScreen.setText("0");
} 
// Se a tela estiver vazia, não deixa começar com operador
else if (current.isEmpty()) {
    txtScreen.setText("");
} 
// Só adiciona se o último caractere NÃO for operador
else {
    char lastChar = current.charAt(current.length() - 1);
    if (lastChar != '÷' && lastChar != 'x' && lastChar != '+' && lastChar != '-') {
        txtScreen.setText(current.concat("x"));
    }
}

    }//GEN-LAST:event_btnXActionPerformed

    private void btnMinusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMinusActionPerformed
        String current = txtScreen.getText().trim();

// Se estiver com "Undefined", começa do zero
if (current.equals("Undefined")) {
    txtScreen.setText("0");
} 
// Se a tela estiver vazia, não deixa começar com operador
else if (current.isEmpty()) {
    txtScreen.setText("");
} 
// Só adiciona se o último caractere NÃO for operador
else {
    char lastChar = current.charAt(current.length() - 1);
    if (lastChar != '÷' && lastChar != 'x' && lastChar != '+' && lastChar != '-') {
        txtScreen.setText(current.concat("-"));
    }
}

    }//GEN-LAST:event_btnMinusActionPerformed

    private void btnPlusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlusActionPerformed
        String current = txtScreen.getText().trim();

// Se estiver com "Undefined", começa do zero
if (current.equals("Undefined")) {
    txtScreen.setText("0");
} 
// Se a tela estiver vazia, não deixa começar com operador
else if (current.isEmpty()) {
    txtScreen.setText("");
} 
// Só adiciona se o último caractere NÃO for operador
else {
    char lastChar = current.charAt(current.length() - 1);
    if (lastChar != '÷' && lastChar != 'x' && lastChar != '+' && lastChar != '-') {
        txtScreen.setText(current.concat("+"));
    }
}

        
    }//GEN-LAST:event_btnPlusActionPerformed

    private void btnEqualsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEqualsActionPerformed
        // TODO add your handling code here:
        String enter = txtScreen.getText();
        String operator1 = "";
        
        if(enter.contains("-")){
            operator1 = "-";
        }else if (enter.contains("+")){
            operator1 = "+";
        }else if(enter.contains("x")){
            operator1 = "x";
        }else if(enter.contains("÷")){
            operator1 = "÷";
        }
        
        
        
        switch(operator1){
            case "-":
                if(enter.contains(operator1)){
                    String[] part = enter.split("\\-");
                    if(part.length == 2){
                   
                        double value1 = Double.parseDouble(part[0].trim());
                        double value2 = Double.parseDouble(part[1].trim());
                        double resultFinal = value1 - value2;
                        txtScreen.setText(Double.toString(resultFinal));
                      
                    }
                }
            break;
            
            case "+":
                if(enter.contains(operator1)){
                   String[] part = enter.split("\\+");
                   if(part.length == 2){
                       double value1 = Double.parseDouble(part[0].trim());
                        double value2 = Double.parseDouble(part[1].trim());
                        double resultFinal = value1 + value2;
                        txtScreen.setText(Double.toString(resultFinal));
                   }
                }
            break;
            
            case "x":
                if(enter.contains(operator1)){
                    String[] part = enter.split("x");
                    if(part.length == 2){
                        double value1 = Double.parseDouble(part[0].trim());
                        double value2 = Double.parseDouble(part[1].trim());
                        double resultFinal = value1 * value2;
                        txtScreen.setText(Double.toString(resultFinal));
                    }
                            }
            
            break;
            
            case "÷":
                
                if(enter.contains(operator1)){
                    String[] part = enter.split("÷");
                    if(part.length == 2){
                        double value1 = Double.parseDouble(part[0].trim());
                        double value2 = Double.parseDouble(part[1].trim());
                        if(value2 == 0){
                            txtScreen.setText("Undefined");
                            
                        }else{
                            double resultFinal = value1/value2;
                            txtScreen.setText(Double.toString(resultFinal));
                        }
                    }
                }
        
        
        
        }
    }//GEN-LAST:event_btnEqualsActionPerformed

    private void btnN9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN9ActionPerformed
        // TODO add your handling code here:
        
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("9");
        }else{        
        typing("9");}
    }//GEN-LAST:event_btnN9ActionPerformed

    private void btnN6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN6ActionPerformed
        // TODO add your handling code here:
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("6");}
    }//GEN-LAST:event_btnN6ActionPerformed

    private void btnN3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN3ActionPerformed
        // TODO add your handling code here:
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("3");}
    }//GEN-LAST:event_btnN3ActionPerformed

    private void btnDotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDotActionPerformed
        // TODO add your handling code here:
        
        if(txtScreen.getText().equals("0")){
        txtScreen.setText(txtScreen.getText().concat("."));
        }else{
            typing(".");
        }
    }//GEN-LAST:event_btnDotActionPerformed

    private void btnN8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN8ActionPerformed
        // TODO add your handling code here:
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("8");}
    }//GEN-LAST:event_btnN8ActionPerformed

    private void btnN7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN7ActionPerformed
        // TODO add your handling code here:
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("7");}
    }//GEN-LAST:event_btnN7ActionPerformed

    private void btnN4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN4ActionPerformed
        // TODO add your handling code here:
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("4");}
    }//GEN-LAST:event_btnN4ActionPerformed

    private void btnN1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN1ActionPerformed
        //BOTÃO NUMERO 1
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("1");}
    }//GEN-LAST:event_btnN1ActionPerformed

    private void btnN5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN5ActionPerformed
        // TODO add your handling code here:
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("5");}
    }//GEN-LAST:event_btnN5ActionPerformed

    private void btnN2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN2ActionPerformed
        // TODO add your handling code here:
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("2");}
    }//GEN-LAST:event_btnN2ActionPerformed

    private void btnN0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnN0ActionPerformed
        // TODO add your handling code here:
        String undefinedMsg = txtScreen.getText();
        if(undefinedMsg.equals("Undefined")){
        txtScreen.setText("6");}else{
        typing("0");}
    }//GEN-LAST:event_btnN0ActionPerformed

    private void btnDivideActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDivideActionPerformed
        
        String current = txtScreen.getText();
        

// Se estiver com "Undefined", começa do zero
if (current.equals("Undefined")) {
    txtScreen.setText("0");
} 
// Se a tela estiver vazia, não deixa começar com operador
else if (current.isEmpty()) {
    txtScreen.setText("");
} 
// Só adiciona se o último caractere NÃO for operador
else {
    char lastChar = current.charAt(current.length() - 1);
    if (lastChar != '÷' && lastChar != 'x' && lastChar != '+' && lastChar != '-') {
        txtScreen.setText(current.concat("÷"));
    }
}

        
    }//GEN-LAST:event_btnDivideActionPerformed

    private void btnOffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOffActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_btnOffActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        

        java.awt.EventQueue.invokeLater(() -> new CalculatorFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnDivide;
    private javax.swing.JButton btnDot;
    private javax.swing.JButton btnEquals;
    private javax.swing.JButton btnMinus;
    private javax.swing.JButton btnN0;
    private javax.swing.JButton btnN1;
    private javax.swing.JButton btnN2;
    private javax.swing.JButton btnN3;
    private javax.swing.JButton btnN4;
    private javax.swing.JButton btnN5;
    private javax.swing.JButton btnN6;
    private javax.swing.JButton btnN7;
    private javax.swing.JButton btnN8;
    private javax.swing.JButton btnN9;
    private javax.swing.JButton btnOff;
    private javax.swing.JButton btnParcent;
    private javax.swing.JButton btnPlus;
    private javax.swing.JButton btnX;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtScreen;
    // End of variables declaration//GEN-END:variables
}
