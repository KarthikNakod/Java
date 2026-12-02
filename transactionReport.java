package report;
import transaction.Account;

public class transactionReport{
public void generateReport(Account acc){
System.out.println("----Transaction Report----");
System.out.println("Account Number :"+acc.getAccountNo());
System.out.println("Account Balance :"+acc.getBalance());
}
}