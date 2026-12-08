import javax.swing.*;
import java.awt.*;

public class FoodPanel extends JPanel
{
   // Harga makanan utama (RM)
   public final double NASI_LEMAK = 4.50;
   public final double BIHUN_GORENG = 5.50;
   public final double MEE_GORENG = 5.50;
   public final double KUEW_TIAW_GORENG = 5.50;

   private JRadioButton nasiLemak;
   private JRadioButton bihunGoreng;
   private JRadioButton meeGoreng;
   private JRadioButton kuewTiawGoreng;
   private ButtonGroup bg;

   public FoodPanel()
   {
      setLayout(new GridLayout(4, 1));

      nasiLemak = new JRadioButton("Nasi Lemak (RM 4.50)", true);
      bihunGoreng = new JRadioButton("Bihun Goreng (RM 5.50)");
      meeGoreng = new JRadioButton("Mee Goreng (RM 5.50)");
      kuewTiawGoreng = new JRadioButton("Kuew Tiaw Goreng (RM 5.50)");

      bg = new ButtonGroup();
      bg.add(nasiLemak);
      bg.add(bihunGoreng);
      bg.add(meeGoreng);
      bg.add(kuewTiawGoreng);

      setBorder(BorderFactory.createTitledBorder("Makanan Utama"));

      add(nasiLemak);
      add(bihunGoreng);
      add(meeGoreng);
      add(kuewTiawGoreng);
   }

   public double getFoodCost()
   {
      if (nasiLemak.isSelected())
         return NASI_LEMAK;
      else if (bihunGoreng.isSelected())
         return BIHUN_GORENG;
      else if (meeGoreng.isSelected())
         return MEE_GORENG;
      else
         return KUEW_TIAW_GORENG;
   }

   public String getSelectedFoodName()
   {
      if (nasiLemak.isSelected())
         return "Nasi Lemak";
      else if (bihunGoreng.isSelected())
         return "Bihun Goreng";
      else if (meeGoreng.isSelected())
         return "Mee Goreng";
      else
         return "Kuew Tiaw Goreng";
   }

   public void resetSelection()
   {
      nasiLemak.setSelected(true);
   }
}