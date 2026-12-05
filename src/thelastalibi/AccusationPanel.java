package thelastalibi;
import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;
import java.util.function.BooleanSupplier;

public class AccusationPanel extends JPanel
{
  private JComboBox<Suspect> suspectBox;
  private JComboBox<String> reasonBox;
  private Consumer<Boolean> resultHandler;
  private BooleanSupplier evidenceCheck;
  
  public AccusationPanel(BooleanSupplier evidenceCheck, Consumer<Boolean> resultHandler, Runnable onBack)
  {
    this.evidenceCheck= evidenceCheck;
    this.resultHandler= resultHandler;
    setLayout(new GridLayout(6, 1, 10, 10));
    JLabel title= new JLabel("WHO IS THE MURDERER?", SwingConstants.CENTER);
    title.setFont(new Font("Serif", Font.BOLD, 25));
    suspectBox= new JComboBox<>(Suspect.getSuspects());
    String[] reasons= {"Financial fraud and false alibi", "Inheritance dispute", "Personal disagreement"};
    reasonBox= new JComboBox<>(reasons);
    JButton accuseButton= new JButton("Make Final Accusation");
    accuseButton.addActionListener(e -> makeAccusation());
    add(title);
    add(new JLabel("Select the murderer:"));
    add(suspectBox);
    add(reasonBox);
    add(accuseButton);
    JButton backButton = new JButton("Back to Investigation");
    backButton.addActionListener(e -> onBack.run());
    add(backButton);
  }
  private void makeAccusation()
  {
    if(!evidenceCheck.getAsBoolean())
    {
      JOptionPane.showMessageDialog(this, "You have not collected enough evidence!");
      return;
    }
    Suspect selected= (Suspect) suspectBox.getSelectedItem();
    String reason= (String) reasonBox.getSelectedItem();
    boolean correct= selected != null && selected.isMurderer() && reason.equals("Financial fraud and false alibi");
    resultHandler.accept(correct);
  }
}
      