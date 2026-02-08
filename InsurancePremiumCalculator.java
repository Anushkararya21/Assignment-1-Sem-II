import java.util.Scanner;

public class InsurancePremiumCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String buildingType = sc.next();   
        double amount = sc.nextDouble();   
        int claims = sc.nextInt();         

        double premium = 0;
        double processingCharge = 0;
        double discount = 0;

        if (buildingType.equalsIgnoreCase("Domestic")) {

           
            if (amount < 100000) {
                premium = amount * 0.003;
            } 
	    else {
                premium = amount * 0.0025;
            }

            processingCharge = 50;
            double total = premium + processingCharge;

            
            if (claims == 0) {
                discount = total * 0.10;
            }

            total = total - discount;
            System.out.printf("%.2f", total);
        }

        else if (buildingType.equalsIgnoreCase("Commercial")) {

           
            if (amount < 250000) {
                premium = amount * 0.005;
            } 
	    else {
                premium = amount * 0.0075;
            }

            processingCharge = 80;
            double total = premium + processingCharge;

            
            if (claims == 0) {
                discount = total * 0.15;
            }

            total = total - discount;
            System.out.printf("%.2f", total);
        }

        sc.close();
    }
}
