# PART 1
## Q1
Prediction:
``` 
true
false
true 
```

Reason: 
s1 and s2 reference to the same object thus it returns true, meanwhile s3 creates a separate object altogether. So comparing s1 and s3 returns false. But the s1.equals(s3) returns true as we are comparing the characters and not the object reference.

Actual output:
```
true
false
true 
```
Right, because `==` compares object references while `.equals()` compares string contents.

## Q2
Prediction: 3.0

Reason: 
both total and count are integers so dividing them undergoes integer division. Hence it returns 3 but since we change the type of average to double we get 3.0 instead of 3.
To fix this: we need to change type to double
double average = (double) total/count;
This would give 3.5

Actual output (after fix):
```
3.5
```
Right, because we need to change the type before performing operations otherwise it would to default to the initial assignment.

## Q3
Prediction:
``` 
500
500
```

Reason: 
x and y reference since (`Account y=x`) to the same object so changing y to 500 changes x to 500 as well. When we reassign `y = new Account();`, it assigns y to a new object and thus x doesn't change value this time

Actual output:
```
500
500
```
Right, because `=` references to the same object  while `new` creates a new object reference.

## Q4
Prediction:
``` 
A
C
1
```

Reason: 
try block is accessed first so `A` is printed but before printing `1`, java enters the finally block before returning and exiting hence `C` is printed followed by `1` from `return 1`

Actual output:
```
A
C
1
```
Right, because try -> finally -> return is the order followed by java.

## Q5
Prediction:
``` 
L2 start
L3 start
Caught in main
Done
```

Reason: 
First, we enter level2() which prints `L2 start` then we access level3() from it and perform 5/0 which leads to ArithmeticException which immediately abortslevel3() , and escapes out of level2(), and is `caught in main`. After handling it, `Done` prints.

Actual output:
```
L2 start
L3 start
Caught in main
Done
```
Right, because if `level2` had its own `try/catch` around `level3();`: The exception would be caught in `level2`, so `L2 end` would execute, `Caught in main` would not print, and `Done` would still print.

## Q6
Prediction:
``` 
a. Checked
b. Unchecked
c. Checked
d. Unchecked
```

Reason: 
- a. Checked because network failures are outside our control, so the code should be forced to handle or retry them.
- b. Unchecked because passing `null` is a programmer mistake that should be fixed in code rather than caught everywhere.
- c. Checked because a full train is a normal booking condition that the app needs to handle and show to the user.
- d. Unchecked because accessing seat 120 out of 100 is an out of boundary error caused by a logic bug.

## Q7
Prediction: Doesnt compile

Reason: 
a is declared as an Animal, so Java only lets us call methods that exist in Animal. Since fetch() is only in Dog, a.fetch() won't compile. If we delete that line, a.sound() prints Woof because a actually holds a Dog object at runtime.
To call fetch() safely, check if a is a Dog first by:
```
if (a instanceof Dog d) {
    d.fetch();
}
```

Actual output(after fixing):
```
Woof
```
Right, because reference type decides what compiles and the actual object type decides which overridden method runs.

# PART 2
## A1. Electricity bill
- Because the rates work in slabs, so only the units inside each range get that range's rate (For 350 units: the first 100 are free, the next 100 are Rs 2.25 and only the remaining are Rs 4.50). My code subtracts the previous slab limit so each unit is only charged once in its own bracket
- When we need to reuse the bill value later like adding taxes

## A2. Marks analysis
- They did integer division without changign to `double` first, which dropped the `.86` before storing it in the `double` variable.
- Yes, because of `m != highest`, it returns 60. 60 is the better answer when we want the second highest distinct score rather than a duplicate of the top mark.
-  Each swap fixes two elements at once from front and back. If the loop runs all the way to the end, it swaps every pair a second time and puts the array right back to its original order.

# PART 3
- Since phone is used to identify who the customer is, letting it change later would mess up their past bookings and make them impossible to find when checking tickets.
- It counts 2 because ticketsFor uses `.equals()`, which checks if the phone numbers match. Using `==` would only check if they are the exact same object in memory, so it would only count 1.
- Collections like `HashSet` use `hashCode()` first to quickly find where an object is stored, and only then check `equals()`. Without overriding both, Java might treat the same customer as two different people.
- A plain Ticket doesn't have a real type or price, so making it abstract ensures only actual tickets like Regular, Premium, Recliner, or Student can be created.
- A seat already being taken is a normal thing that can happen during booking, so Java requires handling it with a checked exception. Passing a seat number that doesn't exist is just a mistake in the input/code, so unchecked makes more sense.
- Only RegularTicket needs to be changed. Since StudentTicket uses super.price() to get the regular price and perform operations

# PART 4

- This helps us keep main clean and stable. In real team, this can be used to test multiple features on different branches async without breaking the deployed or stable code on `main`

- 3 on my test branch and 2 on main branch. This will becom 4 on test branch after committing Part 4 answers
```
└─ ❯ git log --oneline
feb2c4d (HEAD -> test-saijyoti, origin/test-saijyoti) Part 3: movie ticket booking
0b54841 Part 2: bill and marks
00b0c29 Part 1: predictions and reasoning
bc74335 (origin/main, origin/HEAD, main) initial commit with README.md
f1340a8 Initial commit
```
