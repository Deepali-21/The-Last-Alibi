package thelastalibi;
import javax.swing.*;
import java.awt.*;

public class EndingPanel extends JPanel
{
  public EndingPanel(boolean won, Runnable onRestart)
  {
    setLayout(new BorderLayout(20, 20));
    setBackground(new Color(30, 25, 30));
    JLabel title;
    JTextArea message;
    
    if(won)
    {
      title= new JLabel("CASE SOLVED!", SwingConstants.CENTER);
      title.setForeground(new Color(80, 200, 120));
      message= new JTextArea("Congratulations, Detective!\n\n"
                           + "You successfully indentified Arthur Wilson "
                           + "as Richard Blackwood's murderer.\n\n"
                           + "The financial records and false alibi "
                           + "exposed his crime.\n\n"
                           + "The truth has finally been revealed."
                           + "You have escaped Blackwood Mansion!");
    }
    else
    {
      title= new JLabel("CASE UNSOLVED!", SwingConstants.CENTER);
      title.setForeground(new Color(220, 80, 80));
      message= new JTextArea("You made the wrong accusation!\n\n"
                           + "The real murderer remains unidentified.\n\n"
                           + "The mystery of Blackwood Mansion "
                           + "remains unsolved.\n\n"
                           + "Better luck next time, Detective!");
    }
    
    title.setFont(new Font("Serif", Font.BOLD, 30));
    message.setEditable(false);
    message.setLineWrap(true);
    message.setWrapStyleWord(true);
    message.setFont(new Font("Serif", Font.PLAIN, 18));
    message.setBackground(new Color(30, 25, 30));
    message.setForeground(Color.WHITE);
    
    JButton restartButton= new JButton("Play Again!");
    restartButton.addActionListener(e -> onRestart.run());
    add(title, BorderLayout.NORTH);
    add(message, BorderLayout.CENTER);
    add(restartButton, BorderLayout.SOUTH);
  }
}