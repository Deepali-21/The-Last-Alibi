package thelastalibi;
import javax.swing.*;
import java.awt.*;

public class InterrogationPanel extends JPanel
{
  private JComboBox<Suspect> suspectBox;
  private JComboBox<String> questionBox;
  private JTextArea dialougeArea;
  
  public InterrogationPanel(Runnable onProceed, Runnable onBack)
  {
    setLayout(new BorderLayout(15, 15));
    setBackground(new Color(35, 30, 35));
    JLabel title= new JLabel("SUSPECT INTERROGATION", SwingConstants.CENTER);
    title.setFont(new Font("Serif", Font.BOLD, 25));
    title.setForeground(Color.WHITE);
    add(title, BorderLayout.NORTH);
    JPanel centerPanel= new JPanel();
    centerPanel.setLayout(new GridLayout(3, 1, 10, 10));
    
    suspectBox= new JComboBox<>(Suspect.getSuspects());
    
    String[] questions= {"Motive", "Alibi", "Suspicious Activity"};
    
    questionBox= new JComboBox<>(questions);
    JButton askButton= new JButton("Ask Question");
    
    centerPanel.add(new JLabel("Select Suspect:"));
    centerPanel.add(suspectBox);
    centerPanel.add(new JLabel("Select Question:"));
    
    add(centerPanel, BorderLayout.WEST);
    
    JPanel rightPanel= new JPanel(new BorderLayout(5,5));
    rightPanel.setBackground(new Color(35, 30, 35));
    
    dialougeArea= new JTextArea();
    dialougeArea.setEditable(false);
    dialougeArea.setLineWrap(true);
    dialougeArea.setWrapStyleWord(true);
    dialougeArea.setFont(new Font("Serif", Font.PLAIN, 16));
    dialougeArea.setText("Choose a suspect and ask a question.");
    
    JScrollPane scroll= new JScrollPane(dialougeArea);
    
    rightPanel.add(questionBox, BorderLayout.NORTH);
    rightPanel.add(askButton, BorderLayout.CENTER);
    rightPanel.add(scroll, BorderLayout.SOUTH);
    add(rightPanel, BorderLayout.CENTER);
    
    askButton.addActionListener(e-> askQuestion());
    
    JButton proceedButton= new JButton("Proceed to Final Accusation");
    proceedButton.addActionListener(e-> onProceed.run());
    JButton backButton = new JButton("Back to Investigation");
    backButton.addActionListener(e -> onBack.run());

    JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 10, 10));
    bottomPanel.setOpaque(false);
    bottomPanel.add(backButton);
    bottomPanel.add(proceedButton);

    add(bottomPanel, BorderLayout.SOUTH);
  }
  
  private void askQuestion()
  {
    Suspect selected= (Suspect) suspectBox.getSelectedItem();
    String question= (String) questionBox.getSelectedItem();
    if (selected != null && question != null)
    {
      String response =selected.getResponse(question);
      dialougeArea.setText(selected.getName() + "\n\n" + response);
    }
  }
}