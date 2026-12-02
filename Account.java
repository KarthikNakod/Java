package transaction;

public class Account{
public int AccNo;
public double balance;

public Account(int AccNo, double balance){
this.AccNo = AccNo;
this.balance = balance;
}

public void deposit(int amt){
if(amt>0){
balance += amt;
System.out.println(amt + " amount deposited");
}
else{
System.out.println("Invalid deposit amount");
}
}

public void withdraw(int amt){
if(amt>0 && amt<=balance){
balance -= amt;
System.out.println(amt + " amount withdrawn");
}
else{
System.out.println("Invalid withdraw amount or Insufficient balance");
}
}

public int getAccountNo(){
return AccNo;
}

public double getBalance(){
return balance;
}
}