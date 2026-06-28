package h_w3;

import java.util.ArrayList;

public class ex_2 {
    
    public static ArrayList<Products> TextConverter(String s) throws InvalidFormatException, InvalidPriceException {
        ArrayList<Products> productsList = new ArrayList<>();
        
        if (s != null && s.endsWith("~~~")) {
            s = s.substring(0, s.length() - 3);
        }
        
        int current = 0;
        String[] parts = s.split("#");
        
        for (String p : parts) {
            if (p.isEmpty()) continue; 
            
            String[] small = p.split("\\*");
            if (small.length != 4) {
                throw new InvalidFormatException("not valid format", current);
            }
            
            try {
                int id = Integer.parseInt(small[0].trim());
                String name = small[1].trim();
                String department = small[2].trim();
                double price = Double.parseDouble(small[3].trim());
                
                if (price < 0) {
                    throw new InvalidPriceException("price must be positive", current);
                }
                
                productsList.add(new Products(id, name, department, price));
            } catch (NumberFormatException e) {
                throw new InvalidFormatException("code or price not valid numbers", current);
            }
            
            current += p.length() + 1;
        }
        return productsList;
    }

    public static void main(String[] args) {
        String sampleText = "101*חלב*מחלבה*5.90#202*לחם*מאפייה*8.50#~~~";

        try {
            ArrayList<Products> results = TextConverter(sampleText);
            
            System.out.println("convert text successed the products are:");
            for (Products p : results) {
                System.out.println(p);
            }
        } catch (Exception e) {
            System.err.println("שגיאה בעיבוד הנתונים: " + e.getMessage());
        }
    }
}