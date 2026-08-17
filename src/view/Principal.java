/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import model.Estudante;
import model.Evento;
import controller.*;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 *
 * @author aluno
 */
public class Principal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Principal.class.getName());

    private static List<Estudante> listaEstudantes = new ArrayList<>();

    public static void registrarEmListaEstudantes(Estudante estudante) {
        listaEstudantes.add(estudante);

        Collections.sort(listaEstudantes);
    }

    public static List<Estudante> getListaEstudantes() {
        return listaEstudantes;
    }

    private static List<Evento> listaEventos = new ArrayList<>();

    public static int getlistaEventosSize() {
        return listaEventos.size();
    }

    public static void registrarEmListaEventos(Evento evento) {
        listaEventos.add(evento);
    }

    public static void editarListaEventos(Evento evento) {
        for (Evento eventoAntigo : listaEventos) {
            if (eventoAntigo.getId() == evento.getId()) {
                int index = listaEventos.indexOf(eventoAntigo);
                listaEventos.set(index, evento);
                break;
            }
        }
    }

    public static int getlistaEventosLastId() {
        int id = listaEventos.getLast().getId();
        return id;
    }

    private static double meta = 0;

    public static void setMeta(double meta) {
        Principal.meta = meta;
    }

    private static double investido = 0,
            arrecadado = 0,
            lucro = 0,
            porcentagem = 0;

    public static void editValores(int id) {

        for (Evento evento : listaEventos) {
            if (evento.getId() == id) {

                double antigoInvestido = evento.getInvestido();
                double antigoArrecadado = evento.getArrecadado();

                System.out.println(antigoInvestido);

                Principal.investido -= antigoInvestido;
                Principal.arrecadado -= antigoArrecadado;

                break;
            }
        }
    }

    public static void setValores(double novoInvestido, double novoArrecadado) {
        Principal.investido += novoInvestido;

        Principal.arrecadado += novoArrecadado;

        Principal.lucro = Principal.arrecadado - Principal.investido;

    }

    public static void definirProgressBar() {

        if (Principal.meta == 0) {
            if (Principal.lucro > 0) {
                Principal.porcentagem = 100;
            } else {
                Principal.porcentagem = 0;
            }
        } else {

            Principal.porcentagem = (Principal.lucro * 100) / Principal.meta;
        }
    }

    public Principal() {

        initComponents();

        String textoMeta = Conversores.formatarDouble(meta, 2);
        jLabelMeta.setText("R$ " + textoMeta);

        String textoInvestido = Conversores.formatarDouble(investido, 2);
        jLabelValorInvestido.setText("R$ " + textoInvestido);

        String textoArrecadado = Conversores.formatarDouble(arrecadado, 2);
        jLabelValorArrecadado.setText("R$ " + textoArrecadado);

        String textoLucro = Conversores.formatarDouble(lucro, 2);
        jLabelLucro.setText("R$ " + textoLucro);

        definirProgressBar();

        String textoPorcentagem = Conversores.formatarDouble(porcentagem, 2);
        jLabelPorcentagem.setText(textoPorcentagem + "%");

        int progressBar = (int) porcentagem;
        jProgressBarMeta.setValue(progressBar);

        // Cria um renderizador que centraliza o texto
        javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);

        // Aplica o alinhamento em todas as colunas forçadamente
        for (int i = 0; i < jTableEventos.getColumnCount(); i++) {
            // Garante o alinhamento da célula de dados
            jTableEventos.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);

            // Força o alinhamento do texto do cabeçalho (título) também
            ((javax.swing.table.DefaultTableCellRenderer) jTableEventos.getTableHeader().getDefaultRenderer())
                    .setHorizontalAlignment(javax.swing.JLabel.CENTER);
        }

        // Atualiza o visual da tabela imediatamente na tela
        jTableEventos.repaint();

        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("ID");
        model.addColumn("Data");
        model.addColumn("Evento");
        model.addColumn("Responsável");
        model.addColumn("Investido (R$)");
        model.addColumn("Arrecadado (R$)");
        model.addColumn("Lucro (R$)");
        model.addColumn("% da meta");
        jTableEventos.setModel(model);
        for (Evento evento : listaEventos) {
            DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            int id = evento.getId();
            String data = evento.getData().format(formatador);
            double investidoDouble = evento.getInvestido(),
                    arrecadadoDouble = evento.getArrecadado(),
                    lucroDouble = arrecadadoDouble - investidoDouble,
                    porcentagemMetaDouble = (lucroDouble * 100.0) / meta;
            String nomeEvento = evento.getNome(), nomeEstudante = evento.getEstudante().getNome(),
                    investido = Conversores.formatarDouble(investidoDouble, 2),
                    arrecadado = Conversores.formatarDouble(arrecadadoDouble, 2),
                    lucro = Conversores.formatarDouble(lucroDouble, 2),
                    porcentagemMeta = "100";

            if (meta > 0) {
                porcentagemMeta = Conversores.formatarDouble(porcentagemMetaDouble, 2);
            }

            System.out.println(id + " " + data + " " + nomeEvento + " " + nomeEstudante + " " + investido + " " + arrecadado + " " + lucro + " " + porcentagemMeta);

            model.addRow(new Object[]{id, data, nomeEvento, nomeEstudante, investido, arrecadado, lucro, porcentagemMeta + "%"});
        }

        //Atualiza valores do cabeçalho
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelMeta4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabelSobre = new javax.swing.JLabel();
        jLabelGerarRelatorio = new javax.swing.JLabel();
        jLabelEstudantes = new javax.swing.JLabel();
        jLabelDefinirMeta = new javax.swing.JLabel();
        jLabelDefinirMeta1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabelMeta = new javax.swing.JLabel();
        jLabelValorInvestido = new javax.swing.JLabel();
        jLabelValorArrecadado = new javax.swing.JLabel();
        jLabelLucro = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jProgressBarMeta = new javax.swing.JProgressBar();
        jLabelMeta1 = new javax.swing.JLabel();
        jLabelMeta2 = new javax.swing.JLabel();
        jLabelPorcentagem = new javax.swing.JLabel();
        jLabelMeta5 = new javax.swing.JLabel();
        jLabelMeta3 = new javax.swing.JLabel();
        jLabelMeta7 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTableEventos = new javax.swing.JTable();
        jPanel10 = new javax.swing.JPanel();
        jButtonCadastrarEvento = new javax.swing.JButton();
        jButtonEditarEvento = new javax.swing.JButton();
        jButtonExcluirEvento = new javax.swing.JButton();
        jButtonDetalhesEvento = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu2 = new javax.swing.JMenu();
        jMenu3 = new javax.swing.JMenu();

        jLabelMeta4.setFont(new java.awt.Font("Segoe UI", 0, 40)); // NOI18N
        jLabelMeta4.setForeground(new java.awt.Color(255, 255, 255));
        jLabelMeta4.setText("|");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Controle Financeiro - Formatura");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(0, 0, 102));

        jPanel2.setBackground(new java.awt.Color(0, 0, 51));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/img/graduateIcon.png"))); // NOI18N

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 40)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Formatura");

        jLabelSobre.setForeground(new java.awt.Color(255, 255, 255));
        jLabelSobre.setText("Sobre");
        jLabelSobre.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabelSobre.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelSobreMouseClicked(evt);
            }
        });

        jLabelGerarRelatorio.setForeground(new java.awt.Color(255, 255, 255));
        jLabelGerarRelatorio.setText("Gerar relatório");
        jLabelGerarRelatorio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabelGerarRelatorio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelGerarRelatorioMouseClicked(evt);
            }
        });

        jLabelEstudantes.setForeground(new java.awt.Color(255, 255, 255));
        jLabelEstudantes.setText("Cadastrar Estudante");
        jLabelEstudantes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabelEstudantes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelEstudantesMouseClicked(evt);
            }
        });

        jLabelDefinirMeta.setForeground(new java.awt.Color(255, 255, 255));
        jLabelDefinirMeta.setText("Definir meta");
        jLabelDefinirMeta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabelDefinirMeta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelDefinirMetaMouseClicked(evt);
            }
        });

        jLabelDefinirMeta1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabelDefinirMeta1.setForeground(new java.awt.Color(255, 255, 255));
        jLabelDefinirMeta1.setText("Controle Financeiro");
        jLabelDefinirMeta1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabelDefinirMeta1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelDefinirMeta1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelDefinirMeta1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelDefinirMeta)
                .addGap(18, 18, 18)
                .addComponent(jLabelEstudantes)
                .addGap(18, 18, 18)
                .addComponent(jLabelGerarRelatorio)
                .addGap(18, 18, 18)
                .addComponent(jLabelSobre, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(27, 27, 27))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabelDefinirMeta1))
                        .addGap(48, 48, 48))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelEstudantes)
                            .addComponent(jLabelDefinirMeta)
                            .addComponent(jLabelGerarRelatorio)
                            .addComponent(jLabelSobre))
                        .addGap(68, 68, 68))))
        );

        jPanel3.setBackground(new java.awt.Color(0, 0, 51));
        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Resumo Geral");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Meta da Formatura");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Total Investido");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Total Arrecadado");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Lucro Acumulado");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Meta Atingida");

        jLabelMeta.setForeground(new java.awt.Color(255, 255, 255));
        jLabelMeta.setText("meta");

        jLabelValorInvestido.setForeground(new java.awt.Color(255, 255, 255));
        jLabelValorInvestido.setText("total");

        jLabelValorArrecadado.setForeground(new java.awt.Color(255, 255, 255));
        jLabelValorArrecadado.setText("total");

        jLabelLucro.setForeground(new java.awt.Color(255, 255, 255));
        jLabelLucro.setText("lucro");

        jPanel5.setBackground(new java.awt.Color(0, 0, 51));

        jProgressBarMeta.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jProgressBarMeta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jProgressBarMeta, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 23, Short.MAX_VALUE))
        );

        jLabelMeta1.setFont(new java.awt.Font("Segoe UI", 0, 40)); // NOI18N
        jLabelMeta1.setForeground(new java.awt.Color(255, 255, 255));
        jLabelMeta1.setText("|");

        jLabelMeta2.setFont(new java.awt.Font("Segoe UI", 0, 40)); // NOI18N
        jLabelMeta2.setForeground(new java.awt.Color(255, 255, 255));
        jLabelMeta2.setText("|");

        jLabelPorcentagem.setForeground(new java.awt.Color(255, 255, 255));
        jLabelPorcentagem.setText("0%");

        jLabelMeta5.setFont(new java.awt.Font("Segoe UI", 0, 40)); // NOI18N
        jLabelMeta5.setForeground(new java.awt.Color(255, 255, 255));
        jLabelMeta5.setText("|");

        jLabelMeta3.setFont(new java.awt.Font("Segoe UI", 0, 40)); // NOI18N
        jLabelMeta3.setForeground(new java.awt.Color(255, 255, 255));
        jLabelMeta3.setText("|");

        jLabelMeta7.setFont(new java.awt.Font("Segoe UI", 0, 40)); // NOI18N
        jLabelMeta7.setForeground(new java.awt.Color(255, 255, 255));
        jLabelMeta7.setText("|");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(jLabelMeta1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelMeta)
                            .addComponent(jLabel8)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel7)))
                .addGap(54, 54, 54)
                .addComponent(jLabelMeta2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(jLabelValorInvestido))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(jLabelMeta5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addComponent(jLabelValorArrecadado))
                .addGap(57, 57, 57)
                .addComponent(jLabelMeta3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(jLabelLucro))
                .addGap(56, 56, 56)
                .addComponent(jLabelMeta7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabelPorcentagem))
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel7)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelMeta3)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabelMeta5)
                                .addComponent(jLabelMeta2))
                            .addComponent(jLabelMeta7))
                        .addGap(19, 19, 19))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap(49, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel12)
                                            .addComponent(jLabelPorcentagem)
                                            .addComponent(jLabel9)
                                            .addComponent(jLabel11)))
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabelValorArrecadado)
                                        .addComponent(jLabelValorInvestido)
                                        .addComponent(jLabelLucro))
                                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabelMeta)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabelMeta1)
                                .addGap(19, 19, 19)))))
                .addGap(23, 23, 23))
        );

        jPanel4.setBackground(new java.awt.Color(0, 0, 102));

        jPanel6.setBackground(new java.awt.Color(0, 0, 51));
        jPanel6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Eventos Cadastrados");

        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane3.setAutoscrolls(true);

        jTableEventos.setBackground(new java.awt.Color(255, 255, 255));
        jTableEventos.setForeground(new java.awt.Color(0, 0, 0));
        jTableEventos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Data", "Evento", "Responsável", "Investido (R$)", "Arrecadado (R$)", "Lucro (R$)", "% da meta"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableEventos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        jTableEventos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTableEventos.setGridColor(new java.awt.Color(102, 153, 255));
        jTableEventos.setSelectionBackground(new java.awt.Color(153, 204, 255));
        jTableEventos.setSelectionForeground(new java.awt.Color(0, 0, 0));
        jTableEventos.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(jTableEventos);
        if (jTableEventos.getColumnModel().getColumnCount() > 0) {
            jTableEventos.getColumnModel().getColumn(0).setMinWidth(40);
            jTableEventos.getColumnModel().getColumn(0).setPreferredWidth(50);
            jTableEventos.getColumnModel().getColumn(0).setMaxWidth(60);
            jTableEventos.getColumnModel().getColumn(1).setMinWidth(90);
            jTableEventos.getColumnModel().getColumn(1).setPreferredWidth(100);
            jTableEventos.getColumnModel().getColumn(1).setMaxWidth(110);
            jTableEventos.getColumnModel().getColumn(4).setMinWidth(100);
            jTableEventos.getColumnModel().getColumn(4).setPreferredWidth(120);
            jTableEventos.getColumnModel().getColumn(4).setMaxWidth(130);
            jTableEventos.getColumnModel().getColumn(5).setMinWidth(100);
            jTableEventos.getColumnModel().getColumn(5).setPreferredWidth(120);
            jTableEventos.getColumnModel().getColumn(5).setMaxWidth(130);
            jTableEventos.getColumnModel().getColumn(6).setMinWidth(90);
            jTableEventos.getColumnModel().getColumn(6).setPreferredWidth(120);
            jTableEventos.getColumnModel().getColumn(6).setMaxWidth(130);
            jTableEventos.getColumnModel().getColumn(7).setMinWidth(70);
            jTableEventos.getColumnModel().getColumn(7).setPreferredWidth(80);
            jTableEventos.getColumnModel().getColumn(7).setMaxWidth(90);
        }

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 892, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel10.setBackground(new java.awt.Color(0, 0, 102));

        jButtonCadastrarEvento.setBackground(new java.awt.Color(204, 204, 204));
        jButtonCadastrarEvento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/img/PlusIcon.png"))); // NOI18N
        jButtonCadastrarEvento.setText("Cadastrar Evento");
        jButtonCadastrarEvento.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonCadastrarEvento.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButtonCadastrarEvento.addActionListener(this::jButtonCadastrarEventoActionPerformed);

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonCadastrarEvento, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addComponent(jButtonCadastrarEvento, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 22, Short.MAX_VALUE))
        );

        jButtonEditarEvento.setBackground(new java.awt.Color(204, 204, 204));
        jButtonEditarEvento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/img/PencilIcon.png"))); // NOI18N
        jButtonEditarEvento.setText(" Editar");
        jButtonEditarEvento.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonEditarEvento.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButtonEditarEvento.addActionListener(this::jButtonEditarEventoActionPerformed);

        jButtonExcluirEvento.setBackground(new java.awt.Color(204, 204, 204));
        jButtonExcluirEvento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/img/TrashIcon.png"))); // NOI18N
        jButtonExcluirEvento.setText(" Excluir");
        jButtonExcluirEvento.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonExcluirEvento.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButtonExcluirEvento.addActionListener(this::jButtonExcluirEventoActionPerformed);

        jButtonDetalhesEvento.setBackground(new java.awt.Color(204, 204, 204));
        jButtonDetalhesEvento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/img/InformationIcon.png"))); // NOI18N
        jButtonDetalhesEvento.setText("Detalhes");
        jButtonDetalhesEvento.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonDetalhesEvento.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButtonDetalhesEvento.addActionListener(this::jButtonDetalhesEventoActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButtonEditarEvento, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButtonExcluirEvento, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButtonDetalhesEvento, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButtonDetalhesEvento, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButtonExcluirEvento, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jButtonEditarEvento, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jMenuBar1.setBackground(new java.awt.Color(0, 0, 51));

        jMenu2.setText("Definir Meta");
        jMenuBar1.add(jMenu2);

        jMenu3.setText("Cadastrar Estudante");
        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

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
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonCadastrarEventoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCadastrarEventoActionPerformed
        if (!listaEstudantes.isEmpty()) {
            CadastroEvento novoEvento = new CadastroEvento();
            novoEvento.setVisible(true);
            this.dispose();
        } else {
            Avisos.avisoNenhumEstudanteCadastrado();
        }


    }//GEN-LAST:event_jButtonCadastrarEventoActionPerformed

    private void jButtonDetalhesEventoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDetalhesEventoActionPerformed
        int linhaSelecionada = jTableEventos.getSelectedRow();

        if (linhaSelecionada >= 0) {
            String nome = "", responsavel = "", data = "", descricao = "", investido = "", arrecadado = "", lucro = "", porcentagem = "";
            String cpf = "", turma = "", telefone = "", email = "";
            int id = (int) jTableEventos.getValueAt(linhaSelecionada, 0);
            double investidoDouble, arrecadadoDouble, lucroDouble, porcentagemDouble;

            for (Evento evento : listaEventos) {
                if (evento.getId() == id) {
                    id = evento.getId();
                    nome = evento.getNome();
                    responsavel = evento.getEstudante().getNome();
                    descricao = evento.getDescricao();
                    arrecadadoDouble = evento.getArrecadado();
                    investidoDouble = evento.getInvestido();
                    investido = Conversores.formatarDouble(investidoDouble, 2).replace(".", ",");
                    arrecadado = Conversores.formatarDouble(arrecadadoDouble, 2).replace(".", ",");

                    lucroDouble = arrecadadoDouble - investidoDouble;
                    if (meta == 0) {
                        if (lucroDouble > 0) {
                            porcentagemDouble = 100;
                        } else {
                            porcentagemDouble = 0;
                        }
                    } else {

                        porcentagemDouble = (lucroDouble * 100) / meta;
                    }
                    lucro = Conversores.formatarDouble(lucroDouble, 2);
                    porcentagem = Conversores.formatarDouble(porcentagemDouble, 2);

                    DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    data = evento.getData().format(formatador);

                    cpf = Conversores.conversorCPF(evento.getEstudante().getCpf());
                    telefone = Conversores.conversorTelefone(evento.getEstudante().getTelefone());
                    turma = evento.getEstudante().getTurma();
                    email = evento.getEstudante().getEmail();

                    break;
                }
            }

            Detalhes detalhar = new Detalhes(id, nome, responsavel, data, descricao, investido, arrecadado, lucro, porcentagem, cpf, telefone, turma, email);
            detalhar.setVisible(true);
            this.dispose();
        } else {
            Avisos.verDetalhes();
        }
    }//GEN-LAST:event_jButtonDetalhesEventoActionPerformed

    private void jButtonEditarEventoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEditarEventoActionPerformed
        int linhaSelecionada = jTableEventos.getSelectedRow();

        if (linhaSelecionada >= 0) {
            String nome = "", resposavel = "", data = "", descricao = "", investido = "", arrecadado = "";
            int id = (int) jTableEventos.getValueAt(linhaSelecionada, 0);

            for (Evento evento : listaEventos) {
                if (id == evento.getId()) {
                    nome = evento.getNome();
                    resposavel = evento.getEstudante().getNome();
                    descricao = evento.getDescricao();
                    investido = Conversores.formatarDouble(evento.getInvestido(), 2).replace(".", ",");
                    arrecadado = Conversores.formatarDouble(evento.getArrecadado(), 2).replace(".", ",");

                    DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    data = evento.getData().format(formatador);
                    break;
                }
            }

            CadastroEvento evento = new CadastroEvento(id, nome, resposavel, data, descricao, investido, arrecadado);
            evento.setVisible(true);
            this.dispose();
        } else {
            Avisos.editarEvento();
        }
    }//GEN-LAST:event_jButtonEditarEventoActionPerformed

    private void jButtonExcluirEventoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonExcluirEventoActionPerformed
        int linhaSelecionada = jTableEventos.getSelectedRow();

        if (linhaSelecionada >= 0) {

            int excluir = Avisos.confirmarExclusao();

            //System.out.println(excluir);
            if (excluir == 0) {
                int id = (int) jTableEventos.getValueAt(linhaSelecionada, 0);

                // obtém o modelo da tabela (que contém os dados reais)
                javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) jTableEventos.getModel();

                //remove a linha do modelo baseando-se no índice
                modelo.removeRow(linhaSelecionada);

                editValores(id);
                setValores(0, 0);

                listaEventos.removeIf(evento -> evento.getId() == id);

                System.out.println("id: " + id);
                System.out.println("investido: " + Principal.investido);
                System.out.println("arrecadado: " + Principal.arrecadado);
                System.out.println("lucro: " + Principal.lucro);

                String textoInvestido = Conversores.formatarDouble(investido, 2);
                jLabelValorInvestido.setText("R$ " + textoInvestido);

                String textoArrecadado = Conversores.formatarDouble(arrecadado, 2);
                jLabelValorArrecadado.setText("R$ " + textoArrecadado);

                String textoLucro = Conversores.formatarDouble(lucro, 2);
                jLabelLucro.setText("R$ " + textoLucro);

                definirProgressBar();

                String textoPorcentagem = String.valueOf(porcentagem);
                jLabelPorcentagem.setText(textoPorcentagem + "%");

                int progressBar = (int) porcentagem;
                jProgressBarMeta.setValue(progressBar);

            }

        } else {
            //mensagem caso não tenha linha selecionada
            Avisos.excluirEvento();
        }
    }//GEN-LAST:event_jButtonExcluirEventoActionPerformed

    private void jLabelDefinirMeta1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelDefinirMeta1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelDefinirMeta1MouseClicked

    private void jLabelDefinirMetaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelDefinirMetaMouseClicked
        DefinirMeta novaMeta = new DefinirMeta();
        novaMeta.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabelDefinirMetaMouseClicked

    private void jLabelGerarRelatorioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelGerarRelatorioMouseClicked
        String nome, responsavel, data, descricao, investido, arrecadado, lucro, porcentagem, relatorio;
        int id;
        double lucroDouble, porcentagemMetaDouble, arrecadadoDouble, investidoDouble;
        
        relatorio = "Relatório Geral:\n\nMeta Total: R$"+Conversores.formatarDouble(Principal.meta, 2)+"\nTotal Investido: R$"+Conversores.formatarDouble(Principal.investido, 2)+
                "\nTotal Arrecadado: R$"+Conversores.formatarDouble(Principal.arrecadado, 2)+"\nLucro Total: R$"+Conversores.formatarDouble(Principal.lucro, 2)+"\nMeta Atingida: "+Conversores.formatarDouble(Principal.porcentagem, 2)+"%"+
                "\n\nRelatório de Eventos:\n\n";
        
        if (!listaEventos.isEmpty()) {
            for (Evento evento : listaEventos) {
                id = evento.getId();
                nome = evento.getNome();
                responsavel = evento.getEstudante().getNome();
                descricao = evento.getDescricao();
                arrecadadoDouble = evento.getArrecadado();
                investidoDouble = evento.getInvestido();
                investido = Conversores.formatarDouble(investidoDouble, 2).replace(".", ",");
                arrecadado = Conversores.formatarDouble(arrecadadoDouble, 2).replace(".", ",");

                lucroDouble = arrecadadoDouble - investidoDouble;
                if (meta == 0) {
                        if (lucroDouble > 0) {
                            porcentagemMetaDouble = 100;
                        } else {
                            porcentagemMetaDouble = 0;
                        }
                    } else {

                        porcentagemMetaDouble = (lucroDouble * 100) / meta;
                    }
                lucro = Conversores.formatarDouble(lucroDouble, 2);
                porcentagem = Conversores.formatarDouble(porcentagemMetaDouble, 2);

                DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                data = evento.getData().format(formatador);

                relatorio = relatorio + "Nome Evento: " + nome
                        + "\nID: " + id
                        + "\nResponsável: " + responsavel
                        + "\nData: " + data
                        + "\nDescrição: " + descricao
                        + "\nInvestido: R$" + investido
                        + "\nArrecadado: R$" + arrecadado
                        + "\nLucro: R$" + lucro
                        + "\nPorcentagem Meta: " + porcentagem + "%\n\n";

                Relatorio.gerarArquivo(relatorio);

            }
        } else Avisos.nenhumEventoCadastradoGerarRelatorio();
    }//GEN-LAST:event_jLabelGerarRelatorioMouseClicked

    private void jLabelSobreMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelSobreMouseClicked
        Sobre mostrarSobre = new Sobre();
        mostrarSobre.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabelSobreMouseClicked

    private void jLabelEstudantesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelEstudantesMouseClicked
        CadastroEstudante mostrarCadastroEstudante = new CadastroEstudante();
        mostrarCadastroEstudante.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabelEstudantesMouseClicked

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Principal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonCadastrarEvento;
    private javax.swing.JButton jButtonDetalhesEvento;
    private javax.swing.JButton jButtonEditarEvento;
    private javax.swing.JButton jButtonExcluirEvento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelDefinirMeta;
    private javax.swing.JLabel jLabelDefinirMeta1;
    private javax.swing.JLabel jLabelEstudantes;
    private javax.swing.JLabel jLabelGerarRelatorio;
    private javax.swing.JLabel jLabelLucro;
    private javax.swing.JLabel jLabelMeta;
    private javax.swing.JLabel jLabelMeta1;
    private javax.swing.JLabel jLabelMeta2;
    private javax.swing.JLabel jLabelMeta3;
    private javax.swing.JLabel jLabelMeta4;
    private javax.swing.JLabel jLabelMeta5;
    private javax.swing.JLabel jLabelMeta7;
    private javax.swing.JLabel jLabelPorcentagem;
    private javax.swing.JLabel jLabelSobre;
    private javax.swing.JLabel jLabelValorArrecadado;
    private javax.swing.JLabel jLabelValorInvestido;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JProgressBar jProgressBarMeta;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTableEventos;
    // End of variables declaration//GEN-END:variables
}
