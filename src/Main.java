import com.smartbank.InterestCalculator;
import com.smartbank.models.*;
import com.smartbank.transactions.*;
import com.smartbank.utils.*;
import java.util.Scanner;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to " + Constants.BANK_NAME + " (IFSC: " + Constants.IFSC_CODE + ")");
        System.out.println();
        Utils.printMessages("Starting SmartBank prototype...", "Demo of accounts, transactions, logging, streams...");
        System.out.println();

        SavingsAccount acc1 = new SavingsAccount("SAV001", "Reuben", 900000.0);
        acc1.printAccountDetails();
        acc1.calculateMonthlyInterest();
        acc1.applyCashback("Standard");
        System.out.println();

        CurrentAccount acc2 = new CurrentAccount("CUR001", "Melissa", 230000.0);
        acc2.printAccountDetails();
        acc2.calculateMonthlyInterest();
        acc2.applyCashback("Custom",0.3);
        System.out.println();

        UPITransaction upi1 = new UPITransaction();
        UPITransaction upi2 = new UPITransaction();
        CardTransaction card1 = new CardTransaction();

        System.out.println("---- Transaction Log ---- \n ");
        upi1.process(250.0);
        upi2.process(1200.0);
        card1.process(499.99);

        System.out.println("\n ---- Refund Log ---- \n ");

        boolean r1 = upi1.refund(100.0);
        boolean r2 = upi2.refund(1500.0);
        boolean r3 = card1.refund(100.0);
        System.out.println();

        for (AccountType t : AccountType.values()) {
            System.out.println("AccountType: " + t + " (Rate: " + t.getInterestRate() + "%)");
        }
        System.out.println();

        AccountType at = AccountType.SAVINGS;
        switch (at) {
            case SAVINGS:
                System.out.println("Savings: Earn interest, limited withdrawals. \n");
                break;
            case CURRENT:
                System.out.println("Current: Low/no interest, unlimited transactions.\n");
                break;
            case LOAN:
                System.out.println("Loan: Borrow with interest.\n");
                break;
            default:
                System.out.println("Unknown account type.\n");
        }


        List<TransactionProcessor> transactions = Arrays.asList(upi1, upi2, card1, new CardTransaction(), new UPITransaction());

        List<String> refundedClassNames = transactions.stream()
                .filter(tp -> {
                    try {
                        return tp.refund(10.0);
                    } catch (Exception e) {
                        return false;
                    }
                })
                .map(tp -> tp.getClass().getSimpleName())
                .collect(Collectors.toList());

        System.out.println("Classes that successfully refunded (attempted 10.0): " + refundedClassNames);
        System.out.println();

        long upiCount = transactions.stream().filter(t -> t instanceof UPITransaction).count();
        System.out.println("Number of UPITransaction instances: " + upiCount);

        List<String> sortedNames = transactions.stream()
                .map(tp -> tp.getClass().getSimpleName())
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Transaction class names (sorted): " + sortedNames);

        System.out.println("Bank: " + Constants.BANK_NAME + " (IFSC: " + Constants.IFSC_CODE + ")");
        System.out.println();

        System.out.println("----Interest Calculator----\n");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Principal Amount : ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Number of Years: ");
        int years = sc.nextInt();
        System.out.println();

        InterestCalculator simpleInterest = (p, r, t) -> (p * r * t) / 100;
        double simpleInterestCalculated = simpleInterest.calculate(principal,rate,years);
        System.out.println("Simple Interest Calculated : " + simpleInterestCalculated);

        InterestCalculator compoundInterest = (p, r, t) -> p * (Math.pow(1 + r / 100, t) - 1);
        double compoundInterestCalculated = compoundInterest.calculate(principal,rate,years);
        System.out.println("Compound Interest Calculated : " + compoundInterestCalculated + "\n");


        System.out.println("Logging Out....");
    }
}
