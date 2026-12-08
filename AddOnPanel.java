import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddOnPanel extends JPanel
{
   public final double SAMBAL_SOTONG = 5.00;
   public final double SAMBAL_UDANG = 5.50;
   public final double SAMBAL_KERANG = 4.50;
   public final double AYAM_RENDANG = 5.00;
   public final double AYAM_MERAH = 4.50;
   public final double AYAM_GORENG_BEREMPAH = 4.50;
   public final double TELUR_GORENG = 1.50;

   private JCheckBox sambalSotong;
   private JCheckBox sambalUdang;
   private JCheckBox sambalKerang;
   private JCheckBox ayamRendang;
   private JCheckBox ayamMerah;
   private JCheckBox ayamGorengBerempah;
   private JCheckBox telurGoreng;
   private JCheckBox noAddOn;

   public AddOnPanel()
   {
      setLayout(new GridLayout(8, 1));

      noAddOn = new JCheckBox("No Add-On (RM 0.00)", true);
      sambalSotong = new JCheckBox("Sambal Sotong (RM 5.00)");
      sambalUdang = new JCheckBox("Sambal Udang (RM 5.50)");
      sambalKerang = new JCheckBox("Sambal Kerang (RM 4.50)");
      ayamRendang = new JCheckBox("Ayam Rendang (RM 5.00)");
      ayamMerah = new JCheckBox("Ayam Merah (RM 4.50)");
      ayamGorengBerempah = new JCheckBox("Ayam Goreng Berempah (RM 4.50)");
      telurGoreng = new JCheckBox("Telur Goreng (RM 1.50)");

      noAddOn.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) {
            updateAddOnState();
         }
      });

      updateAddOnState();

      setBorder(BorderFactory.createTitledBorder("Add-On"));

      add(noAddOn);
      add(sambalSotong);
      add(sambalUdang);
      add(sambalKerang);
      add(ayamRendang);
      add(ayamMerah);
      add(ayamGorengBerempah);
      add(telurGoreng);
   }

   private void updateAddOnState()
   {
      boolean isNone = noAddOn.isSelected();
      JCheckBox[] items = {
         sambalSotong, sambalUdang, sambalKerang,
         ayamRendang, ayamMerah, ayamGorengBerempah, telurGoreng
      };

      for (JCheckBox item : items)
      {
         if (isNone)
            item.setSelected(false);
         item.setEnabled(!isNone);
      }
   }

   public double getAddOnCost()
   {
      if (noAddOn.isSelected())
         return 0.0;

      double addOnCost = 0.0;

      if (sambalSotong.isSelected())
         addOnCost += SAMBAL_SOTONG;
      if (sambalUdang.isSelected())
         addOnCost += SAMBAL_UDANG;
      if (sambalKerang.isSelected())
         addOnCost += SAMBAL_KERANG;
      if (ayamRendang.isSelected())
         addOnCost += AYAM_RENDANG;
      if (ayamMerah.isSelected())
         addOnCost += AYAM_MERAH;
      if (ayamGorengBerempah.isSelected())
         addOnCost += AYAM_GORENG_BEREMPAH;
      if (telurGoreng.isSelected())
         addOnCost += TELUR_GORENG;

      return addOnCost;
   }

   public String getSelectedAddOnNames()
   {
      if (noAddOn.isSelected())
         return "Tiada Add-On";

      String selected = "";

      if (sambalSotong.isSelected())
         selected = selected + "Sambal Sotong, ";
      if (sambalUdang.isSelected())
         selected = selected + "Sambal Udang, ";
      if (sambalKerang.isSelected())
         selected = selected + "Sambal Kerang, ";
      if (ayamRendang.isSelected())
         selected = selected + "Ayam Rendang, ";
      if (ayamMerah.isSelected())
         selected = selected + "Ayam Merah, ";
      if (ayamGorengBerempah.isSelected())
         selected = selected + "Ayam Goreng Berempah, ";
      if (telurGoreng.isSelected())
         selected = selected + "Telur Goreng, ";

      if (selected.equals(""))
         return "Tiada Add-On";

      // Buang koma dan ruang kosong di hujung
      return selected.substring(0, selected.length() - 2);
   }

   public void resetSelection()
   {
      noAddOn.setSelected(true);
      updateAddOnState();
   }
}