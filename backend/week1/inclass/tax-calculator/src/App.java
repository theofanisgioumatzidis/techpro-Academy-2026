public class App {
    public static void main(String[] args) {
        int income = 31000;
        double tax = 0;
        int reducedIncome = income;
        if (reducedIncome <= 20000) {
            tax += reducedIncome * 10 / 100;
        } else {
            tax += 20000*10/100;
            reducedIncome -= 20000;
            if (reducedIncome <= 30000) {
                tax += reducedIncome * 20 / 100;
            } else {
                tax += 30000*20/100;
                reducedIncome -= 30000;
                tax += reducedIncome*35/100;

            }
        }

        System.out.println(tax);
    }
    
}
