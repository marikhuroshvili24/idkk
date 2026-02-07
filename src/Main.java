import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Social Security Number: ");
        String ssn = sc.nextLine();

        System.out.print("Enter Yearly Gross Income: ");
        double income = sc.nextDouble();

        sc.close();

        Taxpayer taxpayer = new Taxpayer();
        taxpayer.setSocialSecurityNumber(ssn);
        taxpayer.setYearlyGrossIncome(income);

        System.out.println("Taxpayer Information:");
        System.out.println(taxpayer.toString());
    }
}
