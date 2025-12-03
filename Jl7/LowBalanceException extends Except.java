class LowBalanceException extends Exception {
LowBalanceException(String msg) {
super(msg);
}
}

class BankBalanceException {

public static void main(String[] args) {
double balance = 300;
try {
if (balance < 500)
throw new LowBalanceException("Balance too low!");
} catch (LowBalanceException e) {
System.out.println(e.getMessage());
}
}
}