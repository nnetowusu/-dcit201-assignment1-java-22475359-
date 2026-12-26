# -dcit201-assignment1-java-22475359-
a) your full name and student ID;
 Nana-Nhyira Ennepa Owusu
 22475359
b) the link to your public repository;
 https://github.com/nnetowusu/-dcit201-assignment1-java-22475359-.git
c) how to run each question;
Each question can be run by cloning the repository onto a local device,opening the code in a Java supported IDE and running the "main" test files of each source root folder.
d) a copy of the output of each question;
# Question 1 output
   Valid deposit? : true | New balance: 8000.0
   Valid deposit? : false | New balance (Balance will not change) : 0.0
   Successful withdrawal? : true | New balance : 7700.0
   Successful withdrawal? : false | New balance (The previous balance will not change) : 7700.0
   Transfers an amount from wallet1 to wallet2: true
   Wallet 1 balance: 6700.0 | Transaction count: 3
   Wallet 2 balance: 1000.0 | Transaction count: 1
   Valid Withdrawal (Amount being withdrawn is larger than current balance)? : false
   Withdrawal under daily limit? : false
   Was PIN changed?: true
   Caught invalid phone number: Phone number must be 10 digits and must start with 0
   ---Final Wallets---
   Kwadwo Asante (020****921): GHS 6700.00
   Adjoa Asante (053****276): GHS 1000.00

# Question 2 output
   Reg: GT-7823-23 | Capacity: 30 | Route: Accra - Cape Coast
   25.0 km fare: GHS 35.00
   Reg: GC-3980-25 | Capacity: 4 | With A/C
   25.0 km fare: GHS 69.00
   Reg: GI-2409-26 | Capacity: 50 | Company: Intercity STC Coaches Limited
   25.0 km fare: GHS 82.50
   Reg: GV-4625-23 | Capacity: 40 | Company: VIP Jeoun Transport | Does not have Wifi
   25.0 km fare: GHS 72.50

# Question 3 output
   ---Staff List---
   Employee{name='Kofi Ntsi', staffId='STF-0-834', monthlySalary=5000.0,role=Salaried}
   Employee{name='Blessing Owusu', staffId='STF-1-786', monthlySalary=2850.0,role=Hourly}
   Employee{name='Herbert Tawia', staffId='STF-2-837', monthlySalary=2700.0,role=Commission}
   Employee{name='Conor McGregor', staffId='STF-3-284', monthlySalary=1200.0,role=Intern}
   ---Total Payroll---
   Total Employee Payroll: GHS 11750.00
   Bonus for Blessing Owusu
   Default Bonus: GHS 285.00
   Custom Bonus: GHS 855.00
   ---Staff Descriptions---
   Kofi Ntsi is on a fixed pay.
   Blessing Owusu is an hourly worker who worked 180.0 hours
   Herbert Tawia is a commissioned staff member with total sales of 35
   Conor McGregor is on a fixed pay.

# Question 4 output
   ---SENDING NOTIFICATIONS---
   [SMS] To: 0241234567 | Your OTP code is 482910. | Cost: 0.05
   [SMS] To: 0559876543 | AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: 0.10
   FAILED [SMS]: Invalid Recipient '233241234567'
   [EMAIL] To: ama@ug.edu.gh | Welcome to the DCIT 201 lab se... | Cost: 0.00
   FAILED [EMAIL]: Invalid Recipient 'invalid-email'
   [PUSH] To: tok_9876543210 | New assignment feedback is ava... | Cost: 0.00
   FAILED [PUSH]: Invalid Recipient 'tok_123'
   Total cost of valid notifications: GHS 0.15
   SCHEDULING VALID SCHEDULABLE NOTIFICATIONS
   SMS scheduled for 0241234567 at 2026-12-20 09:00
   SMS scheduled for 0559876543 at 2026-12-20 09:00
   Email scheduled for ama@ug.edu.gh at 2026-12-20 09:00

e) your answers to the "In your README" part of each question;
# Question 1
There is no setBalance() because it would allow external code to set negative balances and bypass validation rules.
There is no getPin() because returning the raw PIN would mean leaking authentication credentials to anyone who has a wallet reference.
External code could be used to bypass set validation rules if balance is made public.

# Question 2
      Vehicle
/        |       \
(Bus,Trotro,VIP Bus)
         |
      (Taxi)
Error code: java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
Explanation: The "final" modifier prevents subclasses from replacing method identity behavior.
Error code (2): java: registrationNumber has private access in Vehicle

# Question 3
Method overloading in the calculateBonus() method represents the compile-time polymorphism whiles method overriding in calculatePay(),getRole() and toString() represent run-time polymorphism.
Each employee prints the correct role because the array type only constrains the compile-time reference type.Each slot holds an actual subclass instance on the heap, and Employee.toString() delegates to getRole() and calculatePay() rather than reading Employee's private fields directly, so dynamic dispatch resolves the subclass's getRole() at runtime.

# Question 4
Error code: java: Notification is abstract; cannot be instantiated
Explanation: Notification is declared as an abstract class and as such the java compiler forbids direct instantiation with the "new" keyword.

f) a statement on whether you used any AI tool, and how
# I used an AI tool to understand the logic behind some validation requirements, to correct errors in the code and to understand the concepts explored in the "In your README" questions

#Question 1: Encapsulation (Mobile Money Wallet)
A campus start-up wants a simple mobile money wallet. The balance and PIN must not be
read or changed directly from outside the class. Every change must go through methods that
check the rules.
Requirements
1. Write a class MoMoWallet with the private fields ownerName, phoneNumber (final),
   pin, balance, withdrawnToday and transactionCount, and the constant
   public static final double DAILY_LIMIT = 5000.0.
2. Write the constructor MoMoWallet(String ownerName, String phoneNumber,
   String pin). The balance starts at 0. Throw an IllegalArgumentException if
   the phone number is not 10 digits starting with 0, or if the PIN is not exactly 4 digits.
3. boolean deposit(double amount) rejects amounts of 0 or less.
4. boolean withdraw(double amount, String pin) fails if the PIN is wrong, the
   amount is 0 or less, the amount is more than the balance, or the withdrawal would take
   withdrawnToday above DAILY_LIMIT.
5. boolean transfer(MoMoWallet to, double amount, String pin) uses
   your own withdraw() and the receiver's deposit(). Reject a null receiver or a
   transfer to the same wallet. Transfers count towards the daily limit.
6. boolean changePin(String oldPin, String newPin) works only if the old
   PIN is correct and the new PIN is 4 digits.
7. Each successful deposit, withdrawal or transfer counts as one transaction.
8. Provide getters only: getOwnerName(), getPhoneNumber(), getBalance(),
   getTransactionCount() and getMaskedPhone(), which returns the number in
   the form 024****567. There must be no setBalance() and no getPin().
9. Override toString() to return the owner's name, the masked phone number and the
   balance to 2 decimal places, for example Ama Mensah (024****567): GHS
   1200.00.

   Testing
   Write WalletTest.java. Create two wallets and show: a valid and an invalid deposit, a
   withdrawal with a wrong PIN, a successful withdrawal, a transfer between the wallets, a
   withdrawal larger than the balance, a withdrawal that breaks the daily limit, a PIN change,
   and an invalid phone number being caught. Print both wallets at the end.
   In your README
   Explain why the class has no setBalance() and no getPin(), and what could go wrong if
   balance were public.

#Question 2: Inheritance (Transport Fares)
A transport company runs trotros, taxis, intercity buses and VIP buses. All vehicles have a
registration number, a capacity and a base fare, but each type works out its fare differently.
Use inheritance so that the shared code is written once.
Requirements
1. Write a class Vehicle with private final registrationNumber and capacity, a
   protected baseFare, and the constant RATE_PER_KM = 1.50. Add the constructor
   Vehicle(String registrationNumber, int capacity, double
   baseFare), the method public final String getRegistrationNumber(),
   and getCapacity().
2. In Vehicle, calculateFare(double km) returns baseFare + RATE_PER_KM *
   km, and getDetails() returns the registration number and capacity, for example
   Reg: GR-1234-24 | Capacity: 15.
3. Trotro extends Vehicle adds a route. Its fare is baseFare + 0.80 * km. Its
   getDetails() adds the route to the result of super.getDetails().
4. Taxi extends Vehicle always has a capacity of 4, so its constructor is
   Taxi(String reg, double baseFare, boolean airConditioned). Its fare
   is the normal Vehicle fare, increased by 20% if the taxi is air-conditioned. Its
   getDetails() shows whether it has A/C.
5. IntercityBus extends Vehicle adds a company and getCompany(). It
   overrides getDetails() but not calculateFare().
6. VipBus extends IntercityBus adds hasWifi. Its fare is 1.5 times the
   IntercityBus fare. Its getDetails() shows whether it has Wi-Fi.
7. Every constructor in a subclass must call super(...). Use @Override on every
   overriding method. The subclasses must not use the private fields of Vehicle directly.
   
   Testing
   Write VehicleTest.java. Store one of each vehicle type in a Vehicle[] array and, for
   each one, print its details and its fare for a 20 km trip.
   In your README
   Draw the class hierarchy as a simple text diagram. Then try to override
   getRegistrationNumber() in Taxi, paste the compiler error, and explain it

#Question 3: Polymorphism (Staff Payroll)
A department pays four kinds of staff: salaried staff, hourly workers, sales staff on
commission, and interns. The payroll code should loop over a single Employee[] array and
let each object work out its own pay.
Requirements
1. Write a class Employee with private name, staffId and monthlySalary, a
   constructor, and getters for the name and ID. Its calculatePay() returns the monthly
   salary and its getRole() returns "Salaried".
2. Override toString() in Employee to show the staff ID, name, role and pay. Call
   getRole() and calculatePay() here rather than using the fields, so each subclass
   shows its own values.
3. HourlyEmployee has an hourly rate and the hours worked. The first 160 hours are
   paid at the normal rate and any extra hours at 1.5 times the rate. Its role is "Hourly".
4. CommissionEmployee has a base salary, a sales total and a commission rate. Its pay is
   super.calculatePay() plus sales times rate. Its role is "Commission".
5. Intern receives a fixed stipend of GHS 1,200. Pass the stipend to super and override
   only getRole() ("Intern").
6. Write a class Payroll with these static methods:
   a) totalPayroll(Employee[] staff) returns the total pay of all staff;
   b) two overloaded methods, calculateBonus(Employee e) (10% of pay) and
   calculateBonus(Employee e, double percent);
   c) describe(Employee e), which uses pattern matching with instanceof to say
   how many hours an hourly employee worked, how much a commission employee
   sold, or that the person is on a fixed amount.

   Testing
   Write PayrollTest.java. Put one of each type of employee in an Employee[] array,
   print each one, and print the total payroll, both versions of the bonus for one employee, and
   describe() for every employee.
   In your README
   Say which parts of your code show compile-time polymorphism and which show run-time
   polymorphism. Explain why each employee prints the correct role even though the array type
   is Employee[]

#Question 4: Abstraction (Student Notification Service)
The faculty sends notices to students by SMS, email and app push notification. The code that
sends them should depend only on the general idea of a notification, not on how each channel
works.
Requirements
1. Write an abstract class Notification with private final recipient and message
   fields, a constructor and getters. Declare the abstract methods String
   getChannel(), boolean isValidRecipient() and double getCost().
2. In Notification, write public final String send(). If the recipient is
   invalid, it returns a failure message. Otherwise it returns the channel, the recipient, the
   first 30 characters of the message (followed by ... if the message is longer) and the
   cost.
3. Write an interface Schedulable with the method String schedule(String
   dateTime).
4. SmsNotification extends Notification and implements Schedulable. A valid
   recipient is 10 digits starting with 0. The cost is GHS 0.05 for every 160 characters or
   part of 160.
5. EmailNotification extends Notification and implements Schedulable. A
   valid address contains an @ with a . somewhere after it. Email is free.
6. PushNotification extends Notification but is not Schedulable. A valid
   device token starts with tok_ and is at least 12 characters long. Push notifications are
   free.
7. Write a class NotificationService that keeps a List<Notification> and has
   add(), sendAll() (prints each result and returns the total cost of the valid
   notifications), and scheduleAll(String dateTime) (schedules only the valid
   notifications that are Schedulable).
   
   Testing
   Write NotificationTest.java. Add at least one notification of each type, one with an
   invalid recipient, and one SMS longer than 160 characters. Then call sendAll(), print the
   total cost, and call scheduleAll().
   In your README
   Try new Notification(...) in main, paste the compiler error, and explain it. Explain
   why Notification is an abstract class while Schedulable is an interface