import javax.swing.*;
import java.awt.*;

public class GreetingPanel extends JPanel
{
   private ImageIcon logoIcon;
   private JLabel titleLabel;

   public GreetingPanel()
   {
      setLayout(new FlowLayout(FlowLayout.CENTER));

      logoIcon = new ImageIcon("logo.png");
      if (logoIcon.getIconWidth() > 0)
      {
         Image scaled = logoIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
         logoIcon = new ImageIcon(scaled);
         titleLabel = new JLabel("Selamat Datang ke Kopitiam Pak Joko", logoIcon, JLabel.LEFT);
      }
      else
      {
         titleLabel = new JLabel("Selamat Datang ke Kopitiam Pak Joko");
      }

      titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
      add(titleLabel);
   }
}