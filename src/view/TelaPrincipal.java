package view;

import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.*;

public class TelaPrincipal extends JFrame {

    private ArrayList<Clube> clubes = new ArrayList<>();
    private ArrayList<Campeonato> campeonatos = new ArrayList<>();
    private ArrayList<Participante> participantes = new ArrayList<>();
    private ArrayList<Partida> partidas = new ArrayList<>();
    private ArrayList<Aposta> apostas = new ArrayList<>();

    private DefaultTableModel modelClubes;
    private DefaultTableModel modelCampeonatos;
    private DefaultTableModel modelPartidas;
    private DefaultTableModel modelParticipantes;

    private JLabel lblClubes;
    private JLabel lblCampeonatos;
    private JLabel lblParticipantes;
    private JLabel lblPartidas;

    private JTabbedPane abas;

    // 🔥 COMBOBOX GLOBAL
    private JComboBox<Clube> cbCasa = new JComboBox<>();
    private JComboBox<Clube> cbVisitante = new JComboBox<>();
    private JComboBox<Campeonato> cbCampeonato = new JComboBox<>();
    private JComboBox<Participante> cbParticipante = new JComboBox<>();

    public TelaPrincipal() {

        setTitle("🏆 BOLÃO/APOSTAS");
        setSize(1200, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(criarHeader(), BorderLayout.NORTH);
        add(criarAbas(), BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel criarHeader() {

        JPanel header = new JPanel();
        header.setBackground(new Color(20, 20, 20));
        header.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("SISTEMA DE BOLÃO E APOSTAS");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));

        header.add(titulo);
        return header;
    }

    private JTabbedPane criarAbas() {

        abas = new JTabbedPane();

        abas.addTab("🏠 Dashboard", dashboard());
        abas.addTab("⚽ Clubes", abaClubes());
        abas.addTab("🏆 Campeonatos", abaCampeonatos());
        abas.addTab("📅 Partidas / Apostas", abaApostas());
        abas.addTab("👤 Participantes", abaParticipantes());

        return abas;
    }

    private JPanel dashboard() {

        JPanel p = new JPanel(new GridLayout(2, 2, 15, 15));
        p.setBorder(new EmptyBorder(20, 20, 20, 20));

        lblClubes = criarLabel();
        lblCampeonatos = criarLabel();
        lblParticipantes = criarLabel();
        lblPartidas = criarLabel();

        p.add(card("Clubes", lblClubes));
        p.add(card("Campeonatos", lblCampeonatos));
        p.add(card("Participantes", lblParticipantes));
        p.add(card("Partidas", lblPartidas));

        atualizarDashboard();
        return p;
    }

    private JLabel criarLabel() {
        JLabel l = new JLabel("0", SwingConstants.CENTER);
        l.setFont(new Font("Segoe UI", Font.BOLD, 30));
        l.setForeground(new Color(0, 120, 255));
        return l;
    }

    private JPanel card(String titulo, JLabel valor) {

        JPanel c = new JPanel(new BorderLayout());
        c.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel t = new JLabel(titulo, SwingConstants.CENTER);
        t.setFont(new Font("Segoe UI", Font.BOLD, 14));

        c.add(t, BorderLayout.NORTH);
        c.add(valor, BorderLayout.CENTER);

        return c;
    }

    private void atualizarDashboard() {
        lblClubes.setText(String.valueOf(clubes.size()));
        lblCampeonatos.setText(String.valueOf(campeonatos.size()));
        lblParticipantes.setText(String.valueOf(participantes.size()));
        lblPartidas.setText(String.valueOf(partidas.size()));

        abas.repaint();
        abas.revalidate();
    }

    private JPanel abaClubes() {

        JPanel p = new JPanel(new BorderLayout());

        modelClubes = new DefaultTableModel(new String[]{"Nome"}, 0);
        JTable tabela = new JTable(modelClubes);

        JTextField txt = new JTextField(15);
        JButton btn = new JButton("Adicionar Clube");

        btn.addActionListener(e -> {

            String nome = txt.getText().trim();

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite o nome do clube!");
                return;
            }

            for (Clube c : clubes) {
                if (c.getNome().equalsIgnoreCase(nome)) {
                    JOptionPane.showMessageDialog(this, "Clube já existe!");
                    return;
                }
            }

            Clube c = new Clube(nome);
            clubes.add(c);

            modelClubes.addRow(new Object[]{nome});

            cbCasa.addItem(c);
            cbVisitante.addItem(c);

            txt.setText("");
            atualizarDashboard();
        });

        JPanel top = new JPanel();
        top.add(txt);
        top.add(btn);

        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(tabela), BorderLayout.CENTER);

        return p;
    }

    private JPanel abaCampeonatos() {

        JPanel p = new JPanel(new BorderLayout());

        modelCampeonatos = new DefaultTableModel(new String[]{"Nome"}, 0);
        JTable tabela = new JTable(modelCampeonatos);

        JTextField txt = new JTextField(15);
        JButton btn = new JButton("Criar Campeonato");

        btn.addActionListener(e -> {

            String nome = txt.getText().trim();

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite o nome do campeonato!");
                return;
            }

            Campeonato c = new Campeonato(nome);
            campeonatos.add(c);

            modelCampeonatos.addRow(new Object[]{nome});
            cbCampeonato.addItem(c);

            txt.setText("");
            atualizarDashboard();
        });

        JPanel top = new JPanel();
        top.add(txt);
        top.add(btn);

        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(tabela), BorderLayout.CENTER);

        return p;
    }


    private JPanel abaApostas() {

        JPanel p = new JPanel(new BorderLayout());

        modelPartidas = new DefaultTableModel(
                new String[]{"Casa", "Visitante", "Campeonato", "Participante", "Placar"}, 0);

        JTable tabela = new JTable(modelPartidas);

        cbCasa.setPreferredSize(new Dimension(160, 25));
        cbVisitante.setPreferredSize(new Dimension(160, 25));
        cbCampeonato.setPreferredSize(new Dimension(160, 25));
        cbParticipante.setPreferredSize(new Dimension(160, 25));

        JTextField gc = new JTextField(3);
        JTextField gv = new JTextField(3);

        JButton btn = new JButton("Criar Aposta");

        btn.addActionListener(e -> {

            Clube casa = (Clube) cbCasa.getSelectedItem();
            Clube visit = (Clube) cbVisitante.getSelectedItem();
            Campeonato camp = (Campeonato) cbCampeonato.getSelectedItem();
            Participante part = (Participante) cbParticipante.getSelectedItem();

            if (casa == null || visit == null || camp == null || part == null) {
                JOptionPane.showMessageDialog(this, "Selecione todos os campos!");
                return;
            }

            try {
                int g1 = Integer.parseInt(gc.getText());
                int g2 = Integer.parseInt(gv.getText());

                Partida p1 = new Partida(casa, visit, LocalDateTime.now());
                p1.registrarResultado(g1, g2);

                apostas.add(new Aposta(part, p1, g1, g2));
                partidas.add(p1);

                modelPartidas.addRow(new Object[]{
                        casa.getNome(),
                        visit.getNome(),
                        camp.getNome(),
                        part.getNome(),
                        g1 + " x " + g2
                });

                atualizarDashboard();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Digite placar válido!");
            }
        });

        JPanel top = new JPanel();
        top.add(new JLabel("Casa"));
        top.add(cbCasa);
        top.add(new JLabel("Visitante"));
        top.add(cbVisitante);
        top.add(new JLabel("Campeonato"));
        top.add(cbCampeonato);
        top.add(new JLabel("Participante"));
        top.add(cbParticipante);
        top.add(new JLabel("Gols Casa"));
        top.add(gc);
        top.add(new JLabel("Gols Visitante"));
        top.add(gv);
        top.add(btn);

        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(tabela), BorderLayout.CENTER);

        return p;
    }

    private JPanel abaParticipantes() {

        JPanel p = new JPanel(new BorderLayout());

        modelParticipantes = new DefaultTableModel(new String[]{"Nome", "Email"}, 0);
        JTable tabela = new JTable(modelParticipantes);

        JTextField nome = new JTextField(10);
        JTextField email = new JTextField(10);

        JButton btn = new JButton("Adicionar");

        btn.addActionListener(e -> {

            String n = nome.getText().trim();
            String em = email.getText().trim();

            if (n.isEmpty() || em.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                return;
            }

            Participante p1 = new Participante(n, em);
            participantes.add(p1);

            modelParticipantes.addRow(new Object[]{n, em});

            cbParticipante.addItem(p1);

            atualizarDashboard();

            nome.setText("");
            email.setText("");
        });

        JPanel top = new JPanel();
        top.add(nome);
        top.add(email);
        top.add(btn);

        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(tabela), BorderLayout.CENTER);

        return p;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaPrincipal::new);
    }
}