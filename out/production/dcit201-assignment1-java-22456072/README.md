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
README Q1 Answer:
There is not setBalance() because the balance is supposed to change when there is a deposit, and not how the user sees fit.  
There is also no getPin() method because the PIN is a private code used for security purposes, adding such a method exposes the PIN to whoever has access to the right credentials.  
If balance were public, any code could edit it.

An AI tool was used to better understand the try and catch method before using it.




