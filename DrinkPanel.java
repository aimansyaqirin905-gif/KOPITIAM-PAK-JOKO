import javax.swing.*;
import java.awt.*;

public class DrinkPanel extends JPanel
{
   // Harga minuman (RM)
   public final double TEH_O_PANAS = 1.80;
   public final double TEH_O_AIS = 2.20;
   public final double TEH_TARIK = 2.30;
   public final double TEH_AIS = 2.60;
   public final double KOPI_TARIK = 2.50;
   public final double KOPI_AIS = 2.80;
   public final double MILO_PANAS = 3.00;
   public final double MILO_AIS = 3.50;

   private JRadioButton tehOPanas;
   private JRadioButton tehOAis;
   private JRadioButton tehTarik;
   private JRadioButton tehAis;
   private JRadioButton kopiTarik;
   private JRadioButton kopiAis;
   private JRadioButton miloPanas;
   private JRadioButton miloAis;
   private ButtonGroup bg;

   public DrinkPanel()
   {
      setLayout(new GridLayout(8, 1));

      tehOPanas = new JRadioButton("Teh O Panas (RM 1.80)");
      tehOAis = new JRadioButton("Teh O Ais (RM 2.20)");
      tehTarik = new JRadioButton("Teh Tarik (RM 2.30)");
      tehAis = new JRadioButton("Teh Ais (RM 2.60)");
      kopiTarik = new JRadioButton("Kopi Tarik (RM 2.50)");
      kopiAis = new JRadioButton("Kopi Ais (RM 2.80)", true);
      miloPanas = new JRadioButton("Milo Panas (RM 3.00)");
      miloAis = new JRadioButton("Milo Ais (RM 3.50)");

      bg = new ButtonGroup();
      bg.add(tehOPanas);
      bg.add(tehOAis);
      bg.add(tehTarik);
      bg.add(tehAis);
      bg.add(kopiTarik);
      bg.add(kopiAis);
      bg.add(miloPanas);
      bg.add(miloAis);

      setBorder(BorderFactory.createTitledBorder("Minuman"));

      add(tehOPanas);
      add(tehOAis);
      add(tehTarik);
      add(tehAis);
      add(kopiTarik);
      add(kopiAis);
      add(miloPanas);
      add(miloAis);
   }

   public double getDrinkCost()
   {
      if (tehOPanas.isSelected())
         return TEH_O_PANAS;
      else if (tehOAis.isSelected())
         return TEH_O_AIS;
      else if (tehTarik.isSelected())
         return TEH_TARIK;
      else if (tehAis.isSelected())
         return TEH_AIS;
      else if (kopiTarik.isSelected())
         return KOPI_TARIK;
      else if (kopiAis.isSelected())
         return KOPI_AIS;
      else if (miloPanas.isSelected())
         return MILO_PANAS;
      else
         return MILO_AIS;
   }

   public String getSelectedDrinkName()
   {
      if (tehOPanas.isSelected())
         return "Teh O Panas";
      else if (tehOAis.isSelected())
         return "Teh O Ais";
      else if (tehTarik.isSelected())
         return "Teh Tarik";
      else if (tehAis.isSelected())
         return "Teh Ais";
      else if (kopiTarik.isSelected())
         return "Kopi Tarik";
      else if (kopiAis.isSelected())
         return "Kopi Ais";
      else if (miloPanas.isSelected())
         return "Milo Panas";
      else
         return "Milo Ais";
   }

   public void resetSelection()
   {
      kopiAis.setSelected(true);
   }
}