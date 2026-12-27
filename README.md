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
## README Q1 Answer:
There is not setBalance() because the balance is supposed to change when there is a deposit, and not how the user sees fit.  
There is also no getPin() method because the PIN is a private code used for security purposes, adding such a method exposes the PIN to whoever has access to the right credentials.  
If balance were public, any code could edit it.

An AI tool was used to better understand the try and catch method before using it.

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

