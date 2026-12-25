// Nana-Nhyira Ennepa Owusu(22475359)
public class WalletTest {
    public static void main(String[] args){
        // Testing
    MoMoWallet wallet1 = new MoMoWallet("Kwadwo Asante","0202394921","2956");
    MoMoWallet wallet2 = new MoMoWallet("Adjoa Asante","0537342276","0921");

    boolean validDeposit = wallet1.deposit(8000.0);
        System.out.println("Valid deposit? : " +validDeposit+ " | New balance: " + wallet1.getBalance());
    boolean invalidDeposit = wallet2.deposit(-500.0);
        System.out.println("Valid deposit? : "+invalidDeposit+ " | New balance (Balance will not change) : "+ wallet2.getBalance());

    boolean validWithdrawal = wallet1.withdraw(300.0, "2956");
        System.out.println("Successful withdrawal? : "+validWithdrawal+ " | New balance : " + wallet1.getBalance());
    boolean invalidWithdrawal = wallet1.withdraw(2000.0,"1234");
        System.out.println("Successful withdrawal? : "+invalidWithdrawal+ " | New balance (The previous balance will not change) : " + wallet1.getBalance());

    boolean transferBtnWallets = wallet1.transfer(wallet2,1000.0,"2956");
        System.out.println("Transfers an amount from wallet1 to wallet2: " + transferBtnWallets);
        System.out.println("Wallet 1 balance: "+wallet1.getBalance()+ " | Transaction count: " +wallet1.getTransactionCount());
        System.out.println("Wallet 2 balance: "+wallet2.getBalance()+ " | Transaction count: " +wallet2.getTransactionCount());

    boolean withdrawalOverBalance = wallet2.withdraw(2000.0,"0921");
        System.out.println("Valid Withdrawal (Amount being withdrawn is larger than current balance)? : "+withdrawalOverBalance);

    boolean withdrawalOverDailyLimit = wallet1.withdraw(5000.0,"2956");
        System.out.println("Withdrawal under daily limit? : "+withdrawalOverDailyLimit);

    boolean pinChanged = wallet2.changePin("0921","2028");
        System.out.println("Was PIN changed?: "+pinChanged);

    try{
        new MoMoWallet("Kwamena Lorde","26987","1234");
        System.out.println("ERROR: Invalid phone number");
    } catch(IllegalArgumentException e){
        System.out.println("Caught invalid phone number: " + e.getMessage());
    }
        System.out.println("---Final Wallets---");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }



}
