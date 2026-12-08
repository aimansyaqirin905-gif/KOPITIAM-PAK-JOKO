import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class OrderCalculatorGUI extends JFrame implements ActionListener
{
   private GreetingPanel greeting;
   private FoodPanel food;
   private AddOnPanel addOn;
   private DrinkPanel drink;
   private JButton addOrderButton;
   private JButton calcButton;
   private JButton resetButton;
   private JButton exitButton;

   private JTextArea orderSummaryArea;
   private String allOrdersText;
   private int orderCount;
   private double accumulatedSubtotal;
   private final double TAX_RATE = 0.06;

   public OrderCalculatorGUI()
   {
      setTitle("Sistem Pesanan - Kopitiam Pak Joko");
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLayout(new BorderLayout(10, 10));

      allOrdersText = "";
      orderCount = 0;
      accumulatedSubtotal = 0.0;

      greeting = new GreetingPanel();
      food = new FoodPanel();
      addOn = new AddOnPanel();
      drink = new DrinkPanel();

      JPanel menuPanel = new JPanel(new GridLayout(1, 3, 10, 10));
      menuPanel.add(food);
      menuPanel.add(addOn);
      menuPanel.add(drink);

      orderSummaryArea = new JTextArea(8, 35);
      orderSummaryArea.setEditable(false);
      orderSummaryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
      orderSummaryArea.setBorder(BorderFactory.createTitledBorder("Senarai Pesanan Semasa"));

      JPanel centerWrapper = new JPanel(new BorderLayout(10, 10));
      centerWrapper.add(menuPanel, BorderLayout.CENTER);
      centerWrapper.add(orderSummaryArea, BorderLayout.SOUTH);

      JPanel buttonPanel = new JPanel();
      addOrderButton = new JButton("Add Order");
      calcButton = new JButton("Calculate Total");
      resetButton = new JButton("Reset All");
      exitButton = new JButton("Exit");

      addOrderButton.addActionListener(this);
      calcButton.addActionListener(this);
      resetButton.addActionListener(this);
      exitButton.addActionListener(this);

      buttonPanel.add(addOrderButton);
      buttonPanel.add(calcButton);
      buttonPanel.add(resetButton);
      buttonPanel.add(exitButton);

      add(greeting, BorderLayout.NORTH);
      add(centerWrapper, BorderLayout.CENTER);
      add(buttonPanel, BorderLayout.SOUTH);

      pack();
      setLocationRelativeTo(null);
      setVisible(true);
   }

   private void addCurrentOrder()
   {
      DecimalFormat rm = new DecimalFormat("0.00");
      double orderCost = food.getFoodCost() + addOn.getAddOnCost() + drink.getDrinkCost();

      orderCount = orderCount + 1;
      accumulatedSubtotal = accumulatedSubtotal + orderCost;

      String oneOrder = "Order #" + orderCount + ": " +
                        food.getSelectedFoodName() + " + [" +
                        addOn.getSelectedAddOnNames() + "] + " +
                        drink.getSelectedDrinkName() +
                        " -> RM " + rm.format(orderCost) + "\n";

      allOrdersText = allOrdersText + oneOrder;
      orderSummaryArea.setText(allOrdersText);

      food.resetSelection();
      addOn.resetSelection();
      drink.resetSelection();
   }

   @Override
   public void actionPerformed(ActionEvent e)
   {
      if (e.getSource() == addOrderButton)
      {
         addCurrentOrder();
      }
      else if (e.getSource() == calcButton)
      {
         if (orderCount == 0)
         {
            addCurrentOrder();
         }

         double tax = accumulatedSubtotal * TAX_RATE;
         double total = accumulatedSubtotal + tax;
         DecimalFormat rm = new DecimalFormat("0.00");

         String receipt = "=== RECEIPT KOPITIAM PAK JOKO ===\n" +
                          allOrdersText +
                          "--------------------------------\n" +
                          "Jumlah Pesanan: " + orderCount + "\n" +
                          "Subtotal: RM " + rm.format(accumulatedSubtotal) + "\n" +
                          "Cukai (6%): RM " + rm.format(tax) + "\n" +
                          "Jumlah Keseluruhan: RM " + rm.format(total);

         JOptionPane.showMessageDialog(
            this,
            receipt,
            "Ringkasan Pembayaran - Kopitiam Pak Joko",
            JOptionPane.INFORMATION_MESSAGE
         );
      }
      else if (e.getSource() == resetButton)
      {
         food.resetSelection();
         addOn.resetSelection();
         drink.resetSelection();

         allOrdersText = "";
         orderCount = 0;
         accumulatedSubtotal = 0.0;
         orderSummaryArea.setText("");
      }
      else if (e.getSource() == exitButton)
      {
         System.exit(0);
      }
   }

   public static void main(String[] args)
   {
      new OrderCalculatorGUI();
   }
}