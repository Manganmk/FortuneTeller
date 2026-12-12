import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame
{

    private JPanel mainPanel;
    private JPanel topPanel;
    private JPanel middlePanel;
    private JPanel bottomPanel;

    private JLabel titleLabel;
    private ImageIcon icon;

    private JTextArea fortuneArea;
    private JScrollPane scrollPane;

    private JButton readButton;
    private JButton quitButton;

    private Font titleFont;
    private Font fortuneFont;
    private Font buttonFont;

    private ArrayList<String> fortunes = new ArrayList<>();
    private Random random = new Random();
    private int lastIndex = -1;

    public FortuneTellerFrame()

    {

        titleFont = new Font("Serif", Font.BOLD | Font.ITALIC, 48);
        fortuneFont = new Font("SansSerif", Font.PLAIN, 18);
        buttonFont = new Font("SansSerif", Font.BOLD, 20);

        loadFortunes();

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);

        createMiddlePanel();
        mainPanel.add(middlePanel, BorderLayout.CENTER);

        createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        int frameWidth = screenWidth * 3 / 4;
        int frameHeight = screenHeight * 3 / 4;
        setSize(frameWidth, frameHeight);
        setLocation((screenWidth - frameWidth) / 2, (screenHeight - frameHeight) / 2);

    }

    private void createTopPanel()
    {

        topPanel = new JPanel();

        ImageIcon original = new ImageIcon("CrystalBall.jpg");
        Image scaled = original.getImage().getScaledInstance(-1, 180, Image.SCALE_SMOOTH);
        icon = new ImageIcon(scaled);

        titleLabel = new JLabel("Fortune Teller", icon, JLabel.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(new Color(75, 30, 130));
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);

        topPanel.add(titleLabel);

    }

    private void createMiddlePanel()
    {

        middlePanel = new JPanel(new BorderLayout());
        middlePanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        fortuneArea = new JTextArea(10, 50);
        fortuneArea.setFont(fortuneFont);
        fortuneArea.setEditable(false);
        fortuneArea.setLineWrap(true);
        fortuneArea.setWrapStyleWord(true);
        fortuneArea.setMargin(new Insets(10, 15, 10, 15));

        scrollPane = new JScrollPane(fortuneArea);
        middlePanel.add(scrollPane, BorderLayout.CENTER);

    }

    private void createBottomPanel()
    {

        bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(1, 2, 40, 0));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 150, 20, 150));

        readButton = new JButton("Read My Fortune!");
        readButton.setFont(buttonFont);
        readButton.addActionListener(e -> showNextFortune());

        quitButton = new JButton("Quit");
        quitButton.setFont(buttonFont);
        quitButton.addActionListener(e -> System.exit(0));

        bottomPanel.add(readButton);
        bottomPanel.add(quitButton);

    }

    private void showNextFortune()
    {

        int newIndex;
        do

        {

            newIndex = random.nextInt(fortunes.size());

        }
        while (newIndex == lastIndex);

        lastIndex = newIndex;
        fortuneArea.append(fortunes.get(newIndex) + "\n");

    }

    private void loadFortunes()
    {

        fortunes.add("You will find a bug in your code. It was a missing semicolon all along.");
        fortunes.add("A great fortune awaits you... right after this commercial break.");
        fortunes.add("Your next pizza will have the perfect cheese-to-crust ratio.");
        fortunes.add("Someone will compliment your code. Do not ask which part.");
        fortunes.add("You will finally understand recursion once you finally understand recursion.");
        fortunes.add("Beware of a dog wearing sunglasses. He knows what you did.");
        fortunes.add("Tomorrow your Wi-Fi will work perfectly. Enjoy it while it lasts.");
        fortunes.add("You will pass your next test with flying colors, mostly red ones.");
        fortunes.add("A stranger will hold the door for you. Return the favor and walk through it.");
        fortunes.add("Your houseplant believes in you. Water it anyway.");
        fortunes.add("You will spend 10 minutes looking for the phone that is in your hand.");
        fortunes.add("Good news: your code compiles. Bad news: nobody knows why.");
        fortunes.add("The crystal ball is cloudy today. Try turning it off and on again.");
        fortunes.add("An unexpected snack is in your future. Check the back of the fridge.");

    }
}
