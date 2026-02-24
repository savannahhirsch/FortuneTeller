import javax.swing.*;
import java.awt.*;


public class FortuneTellerFrame extends JFrame {
    JPanel mainPnl;
    JPanel iconPnl;
    JPanel displayPnl;
    JPanel controlPnl;

    JLabel iconLbl;
    ImageIcon tellerIcon;

    JScrollPane scroller;
    JTextArea fortuneDisplay;

    JButton fortuneBtn;
    JButton quitBtn;

    java.util.Random rnd = new java.util.Random();

    int curDex = -1;

    private String[] fortunes = {
            "You will have a fun adventure soon.",
            "Someone will make you smile today.",
            "You will make a new best friend.",
            "Someone new will enter your life shortly.",
            "You will have good luck today.",
            "A creative project will bring you joy.",
            "You will receive good news soon.",
            "Your efforts will be rewarded.",
            "A forgotten memory will bring you comfort.",
            "An unexpected journey awaits.",
            "A new friendship will blossom.",
            "Good fortune will find you."
    };

    public FortuneTellerFrame() {

        super("Fortune Teller");

        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);
        createIconPanel();
        createDisplayPanel();
        createControlPanel();


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Toolkit toolkit = Toolkit.getDefaultToolkit();   // get the toolkit
        Dimension screenSize = toolkit.getScreenSize();
        setSize(screenSize.width * 3 / 4, screenSize.height * 3 / 4);
        setVisible(true);



    }
    private void createControlPanel() {
        controlPnl = new JPanel();
        mainPnl.add(controlPnl, BorderLayout.SOUTH);
        controlPnl.setLayout(new GridLayout(1, 2));
        fortuneBtn = new JButton("Read My Fortune");
        quitBtn = new JButton("Quit");

        controlPnl.add(fortuneBtn);
        controlPnl.add(quitBtn);

        fortuneBtn.addActionListener(e->
        {
            int newDex = -1;
            do
            {

                newDex = rnd.nextInt(fortunes.length);

            }while(newDex == curDex);

            fortuneDisplay.append(fortunes[newDex] + "\n");
            curDex = newDex;
        });
        quitBtn.addActionListener(e-> System.exit(0));

    }
    private void createDisplayPanel() {

        displayPnl = new JPanel();
        fortuneDisplay = new JTextArea(10, 30);
        fortuneDisplay.setEditable(false);
        scroller = new JScrollPane(fortuneDisplay);
        displayPnl.add(scroller);
        mainPnl.add(displayPnl, BorderLayout.CENTER);
        fortuneDisplay.setFont(new Font("Times", Font.PLAIN, 16));

    }

    private void createIconPanel() {

        iconPnl = new JPanel();
        tellerIcon = new ImageIcon("fortune.jpg");

        iconLbl = new JLabel("Fortune Teller", tellerIcon,  JLabel.CENTER);
        iconLbl.setFont(new Font("Serif", Font.BOLD, 48));
        iconLbl.setVerticalTextPosition(JLabel.BOTTOM);
        iconLbl.setHorizontalTextPosition(JLabel.CENTER);

        iconPnl.add(iconLbl);
        mainPnl.add(iconPnl, BorderLayout.NORTH);

    }

}