import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

import java.awt.*;


public class MainFrame extends JFrame {
    private JLabel titleLabel;
    private JLabel borgerInfoLabel;
    private JPanel vaccineListPanel; 
    private java.util.List<Borger> borgere;


    public void init(java.util.List<Borger> borgere){
        this.borgere = borgere;
        setTitle("Vaccination");
        setSize(450,300);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(new EmptyBorder(10,10,10,10));

        titleLabel = new JLabel("Vaccinekort");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        borgerInfoLabel = new JLabel("Navn: - , CPR: -");
        borgerInfoLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        borgerInfoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Panel til vaccinationsliste
        vaccineListPanel = new JPanel();
        vaccineListPanel.setLayout(new BoxLayout(vaccineListPanel, BoxLayout.Y_AXIS));
        vaccineListPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(vaccineListPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        // Tilbageknap
        JButton tilbageKnap = new JButton("← Tilbage");
        tilbageKnap.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tilbageKnap.setFocusPainted(false);
        tilbageKnap.setAlignmentX(Component.LEFT_ALIGNMENT);
        tilbageKnap.addActionListener(e -> {
            new Start(borgere); // Gå tilbage
            dispose();           // Luk vaccinekortet
        });

        topPanel.add(titleLabel);
        topPanel.add(Box.createRigidArea(new Dimension(0,5)));
        topPanel.add(borgerInfoLabel);
        topPanel.add(Box.createRigidArea(new Dimension(0,10))); 
        topPanel.add(tilbageKnap);

        // Tilføj paneler til main frame
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    public void showBorgerInfo(Borger borger){
        borgerInfoLabel.setText("Navn " + borger.borgerName + "CPR: " + borger.borgerCPR);
        vaccineListPanel.removeAll();

        for (Vaccination v : borger.vaccinationer) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 5, 0, 0, Color.RED),
                    new EmptyBorder(10, 10, 10, 10)
            ));
            card.setBackground(Color.WHITE);

            JLabel dato = new JLabel(v.dateGiven);
            dato.setFont(new Font("SansSerif", Font.PLAIN, 12));

            JLabel vaccineNavn = new JLabel(v.vaccinationName);
            vaccineNavn.setFont(new Font("SansSerif", Font.BOLD, 14));

            JLabel givetAf = new JLabel("Givet af personale ID: " + v.staffId);
            givetAf.setFont(new Font("SansSerif", Font.ITALIC, 12));

            card.add(dato);
            card.add(Box.createRigidArea(new Dimension(0, 5)));
            card.add(vaccineNavn);
            card.add(Box.createRigidArea(new Dimension(0, 5)));
            card.add(givetAf);
            card.setAlignmentX(Component.LEFT_ALIGNMENT);

            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
            card.setPreferredSize(new Dimension(450, 90));

            vaccineListPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            vaccineListPanel.add(card);
        }

        vaccineListPanel.revalidate();
        vaccineListPanel.repaint();
    }
}
