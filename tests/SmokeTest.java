import com.amar.challenge.day01.*;
import com.amar.challenge.day02.*;
import com.amar.challenge.day03.*;
import com.amar.challenge.day04.*;
import java.math.BigDecimal;
public class SmokeTest {
    private static void check(boolean b) { if (!b) throw new AssertionError("Test failed"); }
    public static void main(String[] args) throws Exception {
        check(new Developer(1,"A",30000).calculateSalary()==35000);
        check(new Manager(2,"B",50000).calculateSalary()==60000);
        int[] calls={0}; Payment p = amount -> calls[0]++;
        PaymentService payments=new PaymentService(); payments.processPayment(p,100); payments.processPayment(p,-1); payments.processPayment(p,Double.NaN); check(calls[0]==1);
        StudentService s=new StudentService(); check(s.addStudent(new Student(1,"A","CSE",85))); check(!s.addStudent(new Student(1,"B","IT",80))); check(s.addStudent(new Student(2,"B","IT",90))); check(s.sortByMarks().get(0).getId()==2); check(s.updateStudent(1,"C","IT",95)); check(s.searchStudent(1).getName().equals("C")); check(s.deleteStudent(2)); check(s.searchStudent(2)==null);
        try { new Student(3,"A","CSE",101); throw new AssertionError(); } catch (IllegalArgumentException expected) {}
        BankAccount b=new BankAccount(); b.deposit(new BigDecimal("5000")); check(b.getBalance().compareTo(new BigDecimal("15000"))==0);
        try { b.withdraw(new BigDecimal("20000")); throw new AssertionError(); } catch (InsufficientBalanceException expected) {}
        try { b.deposit(new BigDecimal("-1")); throw new AssertionError(); } catch (InvalidAmountException expected) {}
        b.withdraw(new BigDecimal("15000")); check(b.getBalance().signum()==0); check(b.getHistory().size()==2);
        var products = java.util.List.of(new com.amar.challenge.day06.Product(1,"A","IT",300), new com.amar.challenge.day06.Product(2,"B","IT",100));
        var productService = new com.amar.challenge.day06.ProductService();
        check(productService.filter(products, item -> item.getPrice() > 200).size()==1);
        check(productService.sortByPrice(products).get(0).getId()==2);
        check(products.get(0).getId()==1);
        var booking = new com.amar.challenge.day07.TicketBooking();
        var t1 = new com.amar.challenge.day07.BookingThread(booking,"A",7);
        var t2 = new com.amar.challenge.day07.BookingThread(booking,"B",7);
        t1.start(); t2.start(); t1.join(); t2.join();
        check(booking.getAvailableTickets()==3);
        booking.bookTicket("Invalid",-1); check(booking.getAvailableTickets()==3);
        System.out.println("All smoke tests passed.");
    }
}
