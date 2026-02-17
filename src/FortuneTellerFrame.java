import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {
    JPanel mainPnl, topPnl, midPnl, botPnl;
    JLabel titleLbl;
    ImageIcon icon;
    JTextArea fortuneArea;
    JScrollPane scrollPane;
    JButton fortuneBtn, quitBtn;


    ArrayList<String> fortunes;
    int lastIndex = -1;
    Random rnd = new Random();

    public FortuneTellerFrame() {
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());

        createTopPanel();
        createMiddlePanel();
        createBottomPanel();
        loadFortunes();

        add(mainPnl);

        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        setSize(screenWidth * 3 / 4, screenHeight * 3 / 4);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Fortune Teller");
    }

    private void createTopPanel() {
        topPnl = new JPanel();
        icon = new ImageIcon("fortune_teller.png");

        titleLbl = new JLabel("Fortune Teller", icon, JLabel.CENTER);
        titleLbl.setFont(new Font("Serif", Font.BOLD, 48));
        titleLbl.setVerticalTextPosition(JLabel.BOTTOM);
        titleLbl.setHorizontalTextPosition(JLabel.CENTER);

        topPnl.add(titleLbl);
        mainPnl.add(topPnl, BorderLayout.NORTH);
    }

    private void createMiddlePanel() {
        midPnl = new JPanel();
        fortuneArea = new JTextArea(10, 40);
        fortuneArea.setFont(new Font("SansSerif", Font.PLAIN, 18));
        fortuneArea.setEditable(false);

        scrollPane = new JScrollPane(fortuneArea);
        midPnl.add(scrollPane);
        mainPnl.add(midPnl, BorderLayout.CENTER);
    }

    private void createBottomPanel() {
        botPnl = new JPanel();
        fortuneBtn = new JButton("Read My Fortune!");
        quitBtn = new JButton("Quit");

        fortuneBtn.setFont(new Font("Arial", Font.BOLD, 20));
        quitBtn.setFont(new Font("Arial", Font.BOLD, 20));

        fortuneBtn.addActionListener((ActionEvent ae) -> {
            int newIndex;
            do {
                newIndex = rnd.nextInt(fortunes.size());
            } while (newIndex == lastIndex);

            lastIndex = newIndex;
            fortuneArea.append(fortunes.get(newIndex) + "\n");
        });

        quitBtn.addActionListener((ActionEvent ae) -> System.exit(0));

        botPnl.add(fortuneBtn);
        botPnl.add(quitBtn);
        mainPnl.add(botPnl, BorderLayout.SOUTH);
    }

    private void loadFortunes() {
        fortunes = new ArrayList<>();
        fortunes.add("You will find a high-paying job... in your dreams.");
        fortunes.add("Today is a great day to finish your lab early.");
        fortunes.add("Error 404: Fortune not found.");
        fortunes.add("A fresh pair of socks is in your future.");
        fortunes.add("You will soon be hungry again. Order pizza.");
        fortunes.add("Someone is looking at you. Oh wait, that's just a mirror.");
        fortunes.add("Your code will compile on the first try (unlikely).");
        fortunes.add("You will find money in an old pair of pants.");
        fortunes.add("Don't trust the previous fortune; it's a liar.");
        fortunes.add("You are the chosen one... to do the dishes.");
        fortunes.add("Look behind you. Just kidding, nothing is there.");
        fortunes.add("A great project grade is coming your way!");
    }
}