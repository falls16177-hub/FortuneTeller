package com.example.fortuneteller;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.*;

public class FortuneTellerFrame extends JFrame {
    private final JTextArea fortunesArea;
    private final JButton readFortuneButton;
    private final JButton quitButton;
    private final List<String> fortunes;
    private final Random random = new Random();
    private int lastIndex = -1;

    public FortuneTellerFrame() {
        super("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Fonts
        Font titleFont = new Font("Serif", Font.BOLD, 48);
        Font buttonFont = new Font("SansSerif", Font.PLAIN, 18);
        Font textFont = new Font("Monospaced", Font.PLAIN, 16);

        // Top panel with title and image
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Fortune Teller", getIcon(), SwingConstants.CENTER);
        titleLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        titleLabel.setVerticalTextPosition(SwingConstants.BOTTOM); // Text below the icon
        titleLabel.setFont(titleFont);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(titleLabel, BorderLayout.CENTER);

        // Middle panel with scrollable text area
        fortunesArea = new JTextArea(12, 40);
        fortunesArea.setEditable(false);
        fortunesArea.setLineWrap(true);
        fortunesArea.setWrapStyleWord(true);
        fortunesArea.setFont(textFont);
        JScrollPane scrollPane = new JScrollPane(fortunesArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Your Fortunes"));

        // Bottom panel with buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        readFortuneButton = new JButton("Read My Fortune!");
        readFortuneButton.setFont(buttonFont);
        quitButton = new JButton("Quit");
        quitButton.setFont(buttonFont);
        bottomPanel.add(readFortuneButton);
        bottomPanel.add(quitButton);

        // Add to frame
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Fortunes list
        fortunes = Arrays.asList(
                "You will find a free snack in the break room—if you get there first.",
                "A bug you fear will vanish when you run the debugger.",
                "Your code will compile on the first try. Today is not that day.",
                "Someone will praise your variable naming. It will be you.",
                "A surprise meeting will be canceled. Rejoice wisely.",
                "Great fortune awaits after one more null check.",
                "Your coffee will stay warm exactly as long as your build takes.",
                "You will refactor and forget why it works—but it still will.",
                "An off-by-one error will become your even-by-zero lesson.",
                "Backup your work. Future-you is already thanking you.",
                "Your playlist will shuffle to the perfect song during crunch time.",
                "A rubber duck will solve your biggest problem today. Quack."
        );

        // Listeners (lambda expressions)
        readFortuneButton.addActionListener(e -> appendRandomFortune());
        quitButton.addActionListener(e -> System.exit(0));

        // Frame sizing: 3/4 of the screen, centered
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screen.width * 0.75);
        int height = (int) (screen.height * 0.75);
        setSize(width, height);
        setLocationRelativeTo(null);
    }

    private void appendRandomFortune() {
        if (fortunes.isEmpty()) return;
        int index;
        do {
            index = random.nextInt(fortunes.size());
        } while (index == lastIndex && fortunes.size() > 1);
        lastIndex = index;
        fortunesArea.append("\u2022 " + fortunes.get(index) + "\n");
        fortunesArea.setCaretPosition(fortunesArea.getDocument().getLength()); // auto-scroll
    }

    private ImageIcon getIcon() {
        // Try classpath resource first: /images/fortune.png
        try {
            java.net.URL url = getClass().getResource("/images/fortune.png");
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                // Scale down if too large relative to screen
                Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
                int maxW = (int) (screen.width * 0.25);
                int maxH = (int) (screen.height * 0.25);
                if (icon.getIconWidth() > maxW || icon.getIconHeight() > maxH) {
                    Image scaled = icon.getImage().getScaledInstance(maxW, -1, Image.SCALE_SMOOTH);
                    icon = new ImageIcon(scaled);
                }
                return icon;
            }
        } catch (Exception ignored) { }

        // Fallback: try local file under project directory
        java.io.File f = new java.io.File("images/fortune.png");
        if (f.exists()) {
            ImageIcon icon = new ImageIcon(f.getAbsolutePath());
            return icon;
        }
        // No icon available
        return null;
    }
}
