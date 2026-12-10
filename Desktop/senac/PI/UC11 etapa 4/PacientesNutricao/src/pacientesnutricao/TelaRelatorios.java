package pacientesnutricao;

/**
 *
 * @author Ariadne
 */
public class TelaRelatorios extends javax.swing.JFrame {

    /**
     * Creates new form TelaRelatorios
     */
    public TelaRelatorios() {
        initComponents();
        carregarTiposRelatorio();
        atualizarDadosDoBanco();
    }
    @Override
    public void setVisible(boolean b) {
        if (b) {
            atualizarDadosDoBanco();
        }
        super.setVisible(b);
    }

    private void atualizarDadosDoBanco() {
        try {
            DadosMemoria.pacientes.clear();
            DadosMemoria.pacientes.addAll(new PacienteDAO().listar());

            DadosMemoria.consultas.clear();
            DadosMemoria.consultas.addAll(new ConsultaDAO().listar());

            DadosMemoria.dietas.clear();
            DadosMemoria.dietas.addAll(new DietaDAO().listar());

            carregarPacientesCombo();
        } catch (java.sql.SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar dados para relatório: " + e.getMessage()
            );
        }
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        cmbPaciente = new javax.swing.JComboBox<>();
        cmbTipoRelatorio = new javax.swing.JComboBox<>();
        btnGerar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtRelatorio = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblRelatorios = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 153, 255));

        jPanel2.setBackground(new java.awt.Color(102, 0, 153));

        lblTitulo.setText("Pacientes Nutrição — Relatórios");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(196, 196, 196)
                .addComponent(lblTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addContainerGap())
        );

        cmbPaciente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbTipoRelatorio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnGerar.setBackground(new java.awt.Color(102, 0, 153));
        btnGerar.setText("Gerar Relatório");
        btnGerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGerarActionPerformed(evt);
            }
        });

        btnLimpar.setBackground(new java.awt.Color(102, 0, 153));
        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        txtRelatorio.setColumns(20);
        txtRelatorio.setRows(5);
        jScrollPane1.setViewportView(txtRelatorio);

        tblRelatorios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Título / Tipo", "Data", "Resumo"
            }
        ));
        jScrollPane2.setViewportView(tblRelatorios);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 182, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addComponent(btnGerar)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(cmbTipoRelatorio, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnLimpar)
                                .addGap(93, 93, 93))))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTipoRelatorio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGerar)
                    .addComponent(btnLimpar))
                .addGap(53, 53, 53)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 307, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addContainerGap(152, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void carregarTiposRelatorio() {
        cmbTipoRelatorio.removeAllItems();
        cmbTipoRelatorio.addItem("Resumo Geral");
        cmbTipoRelatorio.addItem("Pacientes e IMC");
        cmbTipoRelatorio.addItem("Consultas");
        cmbTipoRelatorio.addItem("Dietas");
    }
    private void btnGerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarActionPerformed
        gerarRelatorio();
    }

    private Paciente buscarPacienteSelecionado() {
        Object selecionado = cmbPaciente.getSelectedItem();
        if (selecionado == null || "Todos os pacientes".equals(selecionado.toString())) {
            return null;
        }
        String nomeSelecionado = selecionado.toString();
        for (Paciente p : DadosMemoria.pacientes) {
            if (nomeSelecionado.equals(p.getNome())) {
                return p;
            }
        }
        return null;
    }

    private void gerarRelatorio() {
        atualizarDadosDoBanco();

        String tipo = (cmbTipoRelatorio.getSelectedItem() != null)
                ? cmbTipoRelatorio.getSelectedItem().toString()
                : "Resumo Geral";
        Paciente pacienteSelecionado = buscarPacienteSelecionado();

        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(tipo).append(" ===\n");
        sb.append("Data: ").append(java.time.LocalDate.now()).append("\n");
        sb.append("Filtro: ").append(pacienteSelecionado != null ? pacienteSelecionado.getNome() : "Todos os pacientes").append("\n\n");

        if ("Pacientes e IMC".equals(tipo)) {
            for (Paciente p : DadosMemoria.pacientes) {
                if (pacienteSelecionado != null && p.getId() != pacienteSelecionado.getId()) {
                    continue;
                }
                sb.append("- ").append(p.getNome())
                  .append(" | IMC: ").append(String.format("%.2f", p.calcularIMC()))
                  .append("\n");
            }
        } else if ("Consultas".equals(tipo)) {
            for (Consulta c : DadosMemoria.consultas) {
                if (pacienteSelecionado != null
                        && (c.getPaciente() == null || c.getPaciente().getId() != pacienteSelecionado.getId())) {
                    continue;
                }
                String nomePac = (c.getPaciente() != null) ? c.getPaciente().getNome() : "Sem paciente";
                String tipoConsulta = (c.getTipo() != null && !c.getTipo().isEmpty()) ? " (" + c.getTipo() + ")" : "";
                sb.append("- ").append(nomePac).append(tipoConsulta)
                  .append(" | Data: ").append(c.getDataConsulta())
                  .append(" ").append(c.getHorario())
                  .append(" | ").append(c.getObservacoes() != null ? c.getObservacoes() : "")
                  .append("\n");
            }
        } else if ("Dietas".equals(tipo)) {
            for (Dieta d : DadosMemoria.dietas) {
                if (pacienteSelecionado != null
                        && (d.getPaciente() == null || d.getPaciente().getId() != pacienteSelecionado.getId())) {
                    continue;
                }
                String nomePac = (d.getPaciente() != null) ? d.getPaciente().getNome() : "Sem paciente";
                sb.append("- ").append(nomePac)
                  .append(" | Plano: ").append(d.getPlanoAlimentar() != null ? d.getPlanoAlimentar() : "")
                  .append(" | ").append(d.getProgresso() != null ? d.getProgresso() : "")
                  .append("\n");
            }
        } else {
            sb.append("Total de pacientes: ").append(DadosMemoria.pacientes.size()).append("\n");
            sb.append("Total de consultas: ").append(DadosMemoria.consultas.size()).append("\n");
            sb.append("Total de dietas: ").append(DadosMemoria.dietas.size()).append("\n");
        }

        String textoFinal = sb.toString().trim();
        txtRelatorio.setText(textoFinal);

        int novoId = DadosMemoria.relatorios.size() + 1;
        String resumoCurto = tipo + " (" + textoFinal.replace("\n", " | ") + ")";
        Relatorio novoRelatorio = new Relatorio(
                novoId,
                pacienteSelecionado,
                java.time.LocalDate.now(),
                resumoCurto
        );

        DadosMemoria.relatorios.add(novoRelatorio);
        atualizarTabelaRelatorios();
    }

    private void atualizarTabelaRelatorios() {
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(
                new Object[]{"ID", "Título / Tipo", "Data", "Resumo"}, 0
        );
        String tipoAtual = (cmbTipoRelatorio.getSelectedItem() != null)
                ? cmbTipoRelatorio.getSelectedItem().toString()
                : "Relatório";

        for (Relatorio r : DadosMemoria.relatorios) {
            modelo.addRow(new Object[]{
                r.getId(),
                tipoAtual,
                r.getDataGeracao(),
                r.getResumo()
            });
        }
        tblRelatorios.setModel(modelo);
    }
    private void carregarPacientesCombo() {
        cmbPaciente.removeAllItems();
        cmbPaciente.addItem("Todos os pacientes");
        for (Paciente p : DadosMemoria.pacientes) {
            cmbPaciente.addItem(p.getNome());
        }
    
        
    }//GEN-LAST:event_btnGerarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        if (cmbTipoRelatorio.getItemCount() > 0) {
            cmbTipoRelatorio.setSelectedIndex(0);
        }
        if (cmbPaciente.getItemCount() > 0) {
            cmbPaciente.setSelectedIndex(0);
        }
        txtRelatorio.setText("");
    }//GEN-LAST:event_btnLimparActionPerformed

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
            java.util.logging.Logger.getLogger(TelaRelatorios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaRelatorios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaRelatorios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaRelatorios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaRelatorios().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGerar;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JComboBox<String> cmbPaciente;
    private javax.swing.JComboBox<String> cmbTipoRelatorio;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblRelatorios;
    private javax.swing.JTextArea txtRelatorio;
    // End of variables declaration//GEN-END:variables
}
