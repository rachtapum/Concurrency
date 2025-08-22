import java.util.ArrayList;
public class BankTest {
    public static void main(String[] args) {
        BankAccount A = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        int Num_depositor = 3;
        int Num_Withdraw = 3;
        int value = 100;
        int round = 10000;
        for (int i = 0; i < Num_depositor; i++) {
            Thread A1 = new Thread(new Depositor(A, value, round));
            t.add(A1);
        }
          for (int i = 0; i < Num_Withdraw; i++) {
            Thread A2 = new Thread(new Withdrawer(A, value, round));
            t.add(A2);
        }
        for(Thread thread : t){
            thread.start();
        }
        try {
            for(Thread thread : t){
                thread.join();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Expected value: "+(Num_depositor - Num_Withdraw)* value * round);
        System.out.println("Real value : "+A.getBalance());
    }
}