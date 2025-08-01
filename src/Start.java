import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Start extends JFrame {
    private JComboBox<Borger> borgerDropdown;
    private JButton visKnap;
    private List<Borger> borgere;

    public Start(List<Borger> borgere) {
        this.borgere = borgere;

        setTitle("Vælg borger");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel med overskrift
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        topPanel.setBackground(new Color(245, 245, 245));

        JLabel titleLabel = new JLabel("Vælg borger");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        topPanel.add(titleLabel);

        // Center panel med dropdown og knap
        JPanel midPanel = new JPanel();
        midPanel.setLayout(new BoxLayout(midPanel, BoxLayout.Y_AXIS));
        midPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        midPanel.setBackground(Color.WHITE);

        borgerDropdown = new JComboBox<>();
        for (Borger b : borgere) {
            borgerDropdown.addItem(b);
        }
        borgerDropdown.setFont(new Font("SansSerif", Font.PLAIN, 14));
        borgerDropdown.setBackground(Color.WHITE);
        borgerDropdown.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        borgerDropdown.setAlignmentX(Component.LEFT_ALIGNMENT);

        visKnap = new JButton("Åbn vaccinekort");
        visKnap.setFont(new Font("SansSerif", Font.PLAIN, 14));
        visKnap.setBackground(new Color(230, 0, 0));
        visKnap.setForeground(Color.WHITE);
        visKnap.setFocusPainted(false);
        visKnap.setAlignmentX(Component.LEFT_ALIGNMENT);
        visKnap.setMaximumSize(new Dimension(200, 35));
        visKnap.setCursor(new Cursor(Cursor.HAND_CURSOR));

        visKnap.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Borger valgt = (Borger) borgerDropdown.getSelectedItem();
                MainFrame frame = new MainFrame();
                frame.init(Start.this.borgere);
                frame.showBorgerInfo(valgt);
                dispose(); // Luk dropdown-vinduet hvis ønsket
            }
        });

        midPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        midPanel.add(borgerDropdown);
        midPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        midPanel.add(visKnap);

        // Læg paneler i vinduet
        add(topPanel, BorderLayout.NORTH);
        add(midPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}
