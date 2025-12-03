class BankAccount {
double balance;
static String bankCode = "ICICI123";
void withdraw() {
double bal = 80000; // local variable
double withdrawAmt = 9000;
balance = bal;
if (withdrawAmt <= balance) {
balance -= withdrawAmt;
System.out.println("Withdrawal successful. Remaining Balance: " +balance + ", Bank Code: " + bankCode);
} else {
System.out.println("Insufficient Balance! Current Balance: " +balance);
}
}
public static void main(String[] args) {
BankAccount ba = new BankAccount();
ba.withdraw();
}
}