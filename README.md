Name: Nelson Owusu Duodu  
Student ID: 22456072  
Link to  repo: https://github.com/Nelson0D/dcit201-assignment1-java-22456072.git
```
Q1 Output:  
Valid deposit: true  
Invalid deposit: false  
Withdrawal with wrong pin: false  
Successful withdrawal: true  
Transfer: true  
Larger withdrawal: true  
Over daily limit: false  
PIN Change: true  
Error: Phone number must and have 10 digits  
Kofi Ampadu (020****567):GHS4600.00  
Kwame Boateng (054****567):GHS0.00  
```

## How to Run Q1:
```
Run using the WalletTest file.
```
## README Q1 Answer:
```
There is not setBalance() because the balance is supposed to change when there is a deposit, and not how the user sees fit.  
There is also no getPin() method because the PIN is a private code used for security purposes, adding such a method exposes the PIN to whoever has access to the right credentials.  
If balance were public, any code could edit it.

```

## Q1 AI Use:
```
An AI tool was used to better understand the try and catch method before using it.
```

## Question 2 Output
```
Details: Reg: GR-1234-56 | Capacity: 15 | Route: Haatso-Madina
Fare for 20KM GHS 21.0
Details: Reg: GR-5678-90 | Capacity: 4 | Has A/C: true
Fare for 20KM GHS 54.0
Details: Reg: GE-1234-89 | Capacity: 30 | Company: InterBus
Fare for 20KM GHS 55.0
Details: Reg: GE-3874-98 | Capacity: 25 | Company: VIP Bus | Has WIFI: true
Fare for 20KM GHS 90.0
```

## How to Run Q2:
```Run using the VehicleTest file.```

## Question 2 README ANSWER: 
```
Vehicle
--Trotro
--Taxi
--IntercityBus
----VipBus
```

## Q2 Compile Error
```
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final

- This happens because getRegistrationNumber() is declared as final in Vehicle class, so subclasses can inherit it but cannot override it.
```

## - Question 3
## Code output
```
Staff ID: EM01 | Name: Kofi  | Role: Salaried | Pay: 3000.0
Staff ID: EM02 | Name: Kwame  | Role: Hourly | Pay: 3300.0
Staff ID: EM03 | Name: Kojo  | Role: Commission | Pay: 2525.0
Staff ID: EM04 | Name: Ameyaw  | Role: Intern | Pay: 1200.0
Total payroll: GHS 10025.0 Default bonus: GHS 300.0 Other bonus: GHS 600.0
Kofi  is on a fixed amount.
Kwame  working hours: 200.0 hours.
Kojo  total sales: 35.0
Ameyaw  is on a fixed amount.
```

## How to Run Q3:
```
Run using the PayrollTest file.
```
## README QUESTION 3 ANSWER
```
Compile-time polymorphism: Payroll class has two calculateBonus() methods with the same name but different parameters. The compiler chooses one of these methods based on the arguments.

Run-time polymorphism: A few of the class override getRole() and calculatePay() methods. Java picks the suitable version while running.

Why the role is correct: The Employee[] array only holds the employee types, so when the getRole() is called, Java retrieves the role for the actual employee type.
```


## - Question 4
## Code output
```
Channel: SMS Recipient: 0201234567 Message: Hello World Cost: 0.05
Channel: SMS Recipient: 0542468024 Message: This is a long message.This is... Cost: 0.1
Failed: invalid recipient
Channel: Email Recipient: kofi@email.com Message: Sending an email this time. Cost: 0.0
Failed: invalid recipient
Total cost: GHS 0.15 SMS sent to 0201234567 scheduled for 2026-10-12 12:00
SMS sent to 0542468024 scheduled for 2026-10-12 12:00
Email sent to kofi@email.com scheduled for 2026-10-12 12:00
```

## How to Run Q4:
```Run using the NotificationTest file.```

## README QUESTION 4 ANSWERS

```
Compile error: Notification is abstract; cannot be instantiated

Notification is declared as abstact, so an object can not be created direcctly from it.

Notification is an abstract class because every lesser notification is a Notification and they share recepients, message, constructors and even the send() method.
Schedule is an interface because it describes an action, which can be implemented.
```

## Q4 AI use;
```An AI tool was used for clarification on use and implementation of the java.util.list```