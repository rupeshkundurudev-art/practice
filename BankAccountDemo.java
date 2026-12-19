class AccountCreation {
	String AccountHolderName;
	double Balance;
	
	void accountCreate(String name) {
		this.AccountHolderName = name;
		System.out.println("Hi" + AccountHolderName + "your account is created successfully!!");
	}
	void deposit(double amount) {
		this.Balance += amount; 
		System.out.println("deposited successfully. your blance :" + Balance );
	}
	
}
public class BankAccountDemo {
	public static void main() {
		AccountCreation account = new AccountCreation();
		account.Balance = 1500;
		account.accountCreate("Rupesh");
		account.deposit(1000);			
	}
}