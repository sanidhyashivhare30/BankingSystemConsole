import java.util.*;

class BankAccount {
    private final long number;
    private final String holder;
    private double balance;

    BankAccount(long number,String holder,double balance) {
        if(balance<0) throw new IllegalArgumentException("Opening balance cannot be negative.");
        this.number=number; this.holder=holder; this.balance=balance;
    }
    long getNumber(){return number;}
    void deposit(double amount){
        if(amount<=0) throw new IllegalArgumentException("Amount must be positive.");
        balance+=amount;
    }
    void withdraw(double amount){
        if(amount<=0) throw new IllegalArgumentException("Amount must be positive.");
        if(amount>balance) throw new IllegalArgumentException("Insufficient balance.");
        balance-=amount;
    }
    public String toString(){
        return String.format("Account: %d | Holder: %s | Balance: %.2f",number,holder,balance);
    }
}

public class BankingSystem {
    static final ArrayList<BankAccount> accounts=new ArrayList<>();
    static final Scanner sc=new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1.Create Account\n2.View Accounts\n3.Search Account\n4.Deposit");
            System.out.println("5.Withdraw\n6.Check Balance\n7.Exit");
            int choice=readInt("Choice: ");
            try {
                switch(choice) {
                    case 1->create();
                    case 2->view();
                    case 3->search();
                    case 4->deposit();
                    case 5->withdraw();
                    case 6->balance();
                    case 7->{System.out.println("Thank you!"); return;}
                    default->System.out.println("Invalid choice.");
                }
            } catch(IllegalArgumentException e) {
                System.out.println("Error: "+e.getMessage());
            }
        }
    }
    static void create(){
        long n=readLong("Account number: ");
        if(find(n)!=null){System.out.println("Account already exists.");return;}
        System.out.print("Holder name: "); String name=sc.nextLine().trim();
        double opening=readAmount("Opening balance: ");
        accounts.add(new BankAccount(n,name,opening));
        System.out.println("Account created.");
    }
    static void view(){if(accounts.isEmpty())System.out.println("No accounts.");else accounts.forEach(System.out::println);}
    static void search(){BankAccount a=find(readLong("Account number: "));System.out.println(a==null?"Not found.":a);}
    static BankAccount required(){BankAccount a=find(readLong("Account number: "));if(a==null)throw new IllegalArgumentException("Account not found.");return a;}
    static void deposit(){BankAccount a=required();a.deposit(readAmount("Deposit amount: "));System.out.println(a);}
    static void withdraw(){BankAccount a=required();a.withdraw(readAmount("Withdraw amount: "));System.out.println(a);}
    static void balance(){System.out.println(required());}
    static BankAccount find(long n){for(BankAccount a:accounts)if(a.getNumber()==n)return a;return null;}
    static int readInt(String m){while(true)try{System.out.print(m);return Integer.parseInt(sc.nextLine().trim());}catch(Exception e){System.out.println("Enter a valid integer.");}}
    static long readLong(String m){while(true)try{System.out.print(m);return Long.parseLong(sc.nextLine().trim());}catch(Exception e){System.out.println("Enter a valid number.");}}
    static double readAmount(String m){while(true)try{System.out.print(m);double x=Double.parseDouble(sc.nextLine().trim());if(x>=0&&Double.isFinite(x))return x;}catch(Exception e){}System.out.println("Enter a valid amount.");}
}