package pacientesnutricao;
/**
 *
 * @author Ariadne
 */
public class TelaDietas extends javax.swing.JFrame {
private final DietaDAO dietaDAO = new DietaDAO();
  public TelaDietas() {
        initComponents();
        carregarDietasDoBanco();
    }

    @Override
    public void setVisible(boolean b) {
        if (b) {
            carregarDietasDoBanco();
        }
        super.setVisible(b);
    }

    private void carregarDietasDoBanco() {
        try {
            DadosMemoria.pacientes.clear();
            DadosMemoria.pacientes.addAll(new PacienteDAO().listar());
            carregarPacientesCombo();

            DadosMemoria.dietas.clear();
            DadosMemoria.dietas.addAll(dietaDAO.listar());
            atualizarTabela();
        } catch (java.sql.SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar dietas do banco: " + e.getMessage());
        }
    }
    private java.util.List<Paciente> pacientesCombo = new java.util.ArrayList<>();
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        cmbPaciente = new javax.swing.JComboBox<>();
        lblObjetivo = new javax.swing.JLabel();
        txtObjetivo = new javax.swing.JTextField();
        lblCalorias = new javax.swing.JLabel();
        txtCalorias = new javax.swing.JTextField();
        lblDescricao = new javax.swing.JLabel();
        txtDescricao = new javax.swing.JTextField();
        btnSalvar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDietas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 153, 255));
        jPanel1.setForeground(new java.awt.Color(204, 153, 255));

        jPanel2.setBackground(new java.awt.Color(102, 0, 153));

        lblTitulo.setText("Pacientes Nutrição — Dietas");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(lblTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        cmbPaciente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblObjetivo.setText("Objetivo:");

        lblCalorias.setText("Calorias (kcal):");

        lblDescricao.setText("Refeições / Observações:");

        btnSalvar.setBackground(new java.awt.Color(102, 0, 153));
        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        btnLimpar.setBackground(new java.awt.Color(102, 0, 153));
        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        btnExcluir.setBackground(new java.awt.Color(102, 0, 153));
        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        tblDietas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Paciente", "Objetivo", "Calorias", "Descrição"
            }
        ));
        tblDietas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDietasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDietas);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblObjetivo)
                                .addGap(3, 3, 3)
                                .addComponent(txtObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblCalorias)
                                .addGap(4, 4, 4)
                                .addComponent(txtCalorias, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblDescricao)
                                .addGap(3, 3, 3)
                                .addComponent(txtDescricao)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnSalvar)
                        .addGap(78, 78, 78)
                        .addComponent(btnLimpar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnExcluir)
                        .addGap(27, 27, 27))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 13, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(cmbPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblObjetivo)
                    .addComponent(txtObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCalorias)
                    .addComponent(txtCalorias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDescricao)
                    .addComponent(txtDescricao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvar)
                    .addComponent(btnExcluir)
                    .addComponent(btnLimpar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 138, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
    if (cmbPaciente.getItemCount() > 0) {
            cmbPaciente.setSelectedIndex(0);
        }
        txtObjetivo.setText("");
        txtCalorias.setText("");
        txtDescricao.setText("");
        txtObjetivo.requestFocus();
    }//GEN-LAST:event_btnLimparActionPerformed
private void carregarPacientesCombo() {
        pacientesCombo.clear();
        javax.swing.DefaultComboBoxModel<String> model = new javax.swing.DefaultComboBoxModel<>();
        for (Paciente p : DadosMemoria.pacientes) {
            pacientesCombo.add(p);
            String nomeExibicao = (p.getNome() != null && !p.getNome().isEmpty())
                    ? p.getNome()
                    : "Paciente #" + p.getId();
            model.addElement(nomeExibicao);
        }
        cmbPaciente.setModel(model);
    }

    private void atualizarTabela() {
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(
            new Object[]{"ID", "Paciente", "Objetivo", "Calorias", "Descrição"}, 0
        );
        for (Dieta d : DadosMemoria.dietas) {
            String nomePaciente = (d.getPaciente() != null && d.getPaciente().getNome() != null)
                    ? d.getPaciente().getNome()
                    : "";
            String objetivo = d.getPlanoAlimentar() != null ? d.getPlanoAlimentar() : "";
            String prog = d.getProgresso() != null ? d.getProgresso() : "";
            String calorias = "";
            String descricao = prog;

            if (prog.startsWith("Calorias: ") && prog.contains(" | ")) {
                int separador = prog.indexOf(" | ");
                calorias = prog.substring("Calorias: ".length(), separador);
                descricao = prog.substring(separador + " | ".length());
            }

            modelo.addRow(new Object[]{
                d.getId(),
                nomePaciente,
                objetivo,
                calorias,
                descricao
            });
        }
        tblDietas.setModel(modelo);
    }
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
    int indicePaciente = cmbPaciente.getSelectedIndex();
        if (indicePaciente < 0 || indicePaciente >= pacientesCombo.size()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Cadastre e selecione um paciente primeiro.");
            return;
        }

        String objetivo = txtObjetivo.getText().trim();
        String caloriasTexto = txtCalorias.getText().trim();
        String descricao = txtDescricao.getText().trim();

        if (objetivo.isEmpty() || caloriasTexto.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Informe o objetivo e as calorias da dieta.");
            return;
        }

        int calorias;
        try {
            calorias = Integer.parseInt(caloriasTexto);
            if (calorias <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Informe um valor de calorias maior que zero.");
                return;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Informe um número válido para as calorias (ex.: 1800).");
            return;
        }

        Paciente pacienteSelecionado = pacientesCombo.get(indicePaciente);
        String resumoProgresso = "Calorias: " + calorias + " kcal | " + (descricao.isEmpty() ? "Sem observações" : descricao);

        Dieta dieta = new Dieta(
                0,
                pacienteSelecionado,
                objetivo,
                java.time.LocalDate.now(),
                resumoProgresso
        );

        try {
            dietaDAO.inserir(dieta);
            carregarDietasDoBanco();
            btnLimparActionPerformed(evt);
            javax.swing.JOptionPane.showMessageDialog(this, "Dieta salva com sucesso no banco!");
        } catch (java.sql.SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao salvar dieta: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
    int linhaSelecionada = tblDietas.getSelectedRow();
        if (linhaSelecionada == -1 || linhaSelecionada >= DadosMemoria.dietas.size()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma dieta na tabela para excluir.");
            return;
        }

        int confirmacao = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir a dieta selecionada?",
                "Confirmar exclusão",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
            try {
                Dieta selecionada = DadosMemoria.dietas.get(linhaSelecionada);
                dietaDAO.excluir(selecionada.getId());
                carregarDietasDoBanco();
                btnLimparActionPerformed(evt);
                javax.swing.JOptionPane.showMessageDialog(this, "Dieta excluída com sucesso!");
            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir dieta: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void tblDietasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDietasMouseClicked
    int linha = tblDietas.getSelectedRow();
        if (linha == -1 || linha >= DadosMemoria.dietas.size()) {
            return;
        }

        Dieta d = DadosMemoria.dietas.get(linha);

        if (d.getPaciente() != null) {
            int indicePaciente = pacientesCombo.indexOf(d.getPaciente());
            if (indicePaciente >= 0 && indicePaciente < cmbPaciente.getItemCount()) {
                cmbPaciente.setSelectedIndex(indicePaciente);
            }
        }

        txtObjetivo.setText(d.getPlanoAlimentar() != null ? d.getPlanoAlimentar() : "");

        String prog = d.getProgresso() != null ? d.getProgresso() : "";
        String calorias = "";
        String descricao = prog;

        if (prog.startsWith("Calorias: ") && prog.contains(" | ")) {
            int separador = prog.indexOf(" | ");
            String trechoCalorias = prog.substring("Calorias: ".length(), separador);
            calorias = trechoCalorias.replace(" kcal", "").trim();
            descricao = prog.substring(separador + " | ".length()).trim();
            if ("Sem observações".equals(descricao)) {
                descricao = "";
            }
        }

        txtCalorias.setText(calorias);
        txtDescricao.setText(descricao);
    }//GEN-LAST:event_tblDietasMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaDietas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaDietas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaDietas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaDietas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaDietas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<String> cmbPaciente;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCalorias;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblObjetivo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblDietas;
    private javax.swing.JTextField txtCalorias;
    private javax.swing.JTextField txtDescricao;
    private javax.swing.JTextField txtObjetivo;
    // End of variables declaration//GEN-END:variables
}
