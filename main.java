import transaction.Account;
import report.transactionReport;

class Main{
public static void main(String[] args){
Account a = new Account(101, 10000);
transactionReport t = new transactionReport();

System.out.println("Initial Balance :"+a.getBalance());

a.deposit(5000);
a.withdraw(2000);

t.generateReport(a);
}
}