## Basic Stream API operations: map, filter, collect.

### 1. Creating a Stream

To use the Stream API, you first need to get a stream from a collection or array.

#### Stream Creation Examples

```java
// From a List
List<String> names = List.of("Anna", "Boris", "Alex", "Alina");
Stream<String> stream = names.stream();

// From an Array
int[] numbers = {1, 2, 3, 4, 5};
IntStream intStream = Arrays.stream(numbers);

// From Individual Values
Stream<String> letters = Stream.of("A", "B", "C");
```

**In Brief:**

- list.stream() — for collections
- Arrays.stream(array) — for arrays
- Stream.of(...) — for individual values

#### Example in the context of our application

Let's say we have a list of users:

```java
List<String> users = List.of("Ivan", "Anna", "Petr", "Alexey");
Stream<String> userStream = users.stream();
```

#### Intermediate and Terminal Operations

Important: operations in the Stream API are divided into two types.

- **Intermediate operations** (e.g., filter, map, distinct) — describe processing steps. They return a new stream, but do not themselves start anything.
- **Terminal operations** (e.g., collect, forEach, count) — start the pipeline and produce a result.

A stream operates lazily: no computation occurs until the terminal operation is called. This is why we often end a collect(...) chain—this is the point where the stream is converted back into a collection or other result.

### 2. The filter operation: filtering elements by a condition

filter is an intermediate operation that passes only those elements that meet a given condition.

#### Signature

```java
Stream<T> filter(Predicate<? super T> predicate);
```

Predicate is a functional interface that takes an element and returns **true** (keep) or **false** (reject).

#### Example: keep only even numbers

```java
List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

List<Integer> evenNumbers = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
    
    System.out.println(evenNumbers); // [2, 4, 6]
```

**What's going on?**

- n -> n % 2 == 0 — lambda expression, checks if a number is divisible by 2.
- filter keeps only even numbers.

#### Example: filtering names starting with "A"

```java
List<String> names = List.of("Anna", "Boris", "Alex", "Alina", "Ivan");

List<String> aNames = names.stream()
    .filter(name -> name.startsWith("A"))
    .collect(Collectors.toList());
    
    System.out.println(aNames); // [Anna, Alex, Alina]
```

**Important:** filter doesn't modify the collection—it creates a new stream containing only the desired elements.

### 3. The map operation: transforming an element into something else

map is a transformation operation. It takes each element of the stream, applies a function to it, and returns a new element.

#### Signature

```java
<R> Stream<R> map(Function<? super T, ? extends R> mapper)
```

Function is an interface that takes an element and returns something (possibly of a different type).

#### Example: get string lengths

```java
List<String> names = List.of("Anna", "Boris", "Alex");

List<Integer> nameLengths = names.stream()
    .map(name -> name.length())
    .collect(Collectors.toList());
    
    System.out.println(nameLengths); // [4, 5, 4]
```

**What's going on?**

- map converts a string to its length (name -> name.length()).
- The result is a stream of numbers.

#### Example: Convert strings to uppercase

```java
List<String> names = List.of("Anna", "Boris", "Alex");

List<String> upperNames = names.stream()
    .map(name -> name.toUpperCase())
    .collect(Collectors.toList());
    
    System.out.println(upperNames); // [ANNA, BORIS, ALEX]
```

### 4. The collect operation: collecting the result back into the collection

collect is a terminal operation, meaning it terminates the stream and collects the result into a collection or other container.

```java
List<String> filtered = names.stream()
    .filter(name -> name.length() > 3)
    .collect(Collectors.toList());
```

#### Signature

```java
<R, A> R collect(Collector<? super T, A, R> collector)
```

Don't be alarmed by the scary signature! In 99% of cases, you use ready-made collectors from the Collectors class.

Collectors is a utility class with a set of "collectors." It tells the stream what form to collect the result into: a list, a set, a string, etc.

**Examples:**

- Collectors.toList() — into a List
- Collectors.toSet() — into a Set
- Collectors.joining(", ") — into a comma-separated string

That is, Collectors are like a set of boxes of different shapes into which you pack the elements of the stream.

#### Example: collect the result into a Set

```java
Set<String> uniqueNames = names.stream()
    .map(String::toLowerCase)
    .collect(Collectors.toSet());
```

#### Example: collect comma-separated strings

```java
String result = names.stream()
    .collect(Collectors.joining(", "));
    
    System.out.println(result); // Anna, Boris, Alex
```

### 5. Chaining Operations: Filtering + Transformation + Result Collection

The Stream API's greatest strength is the ability to chain operations together.

#### Example: Get the lengths of names starting with "A"

```java
List<String> names = List.of("Anna", "Boris", "Alex", "Alina", "Ivan");

List<Integer> aNameLengths = names.stream()
    .filter(name -> name.startsWith("A"))
    .map(String::length)
    .collect(Collectors.toList());
    
    System.out.println(aNameLengths); // [4, 4, 5]
```

**Step by Step:**

1. .stream() — create a stream from a list.
2. .filter(name -> name.startsWith("A")) — keep only names starting with "A".
3. .map(String::length) — convert each name to its length.
4. .collect(Collectors.toList()) — collect the results into a list.

#### Similar imperative code

Here's what the same thing would look like "the old-fashioned way":

```java
List<Integer> result = new ArrayList<>();
    for (String name : names) {
        if (name.startsWith("A")) {
            result.add(name.length());
        }
    }
```

**Compare:** Stream API — one line, reads like "what we do," not "how we do it."

### 6. Practice: a few short problems

Let's practice! All examples can be run in a single file—just change the data.

#### Task 1: Keep only odd numbers and square them

```java
List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7);

List<Integer> oddSquares = numbers.stream()
    .filter(n -> n % 2 != 0)
    .map(n -> n * n)
    .collect(Collectors.toList());
    
    System.out.println(oddSquares); // [1, 9, 25, 49]
```

#### Task 2: Get a list of first letters from a list of strings

```java
List<String> names = List.of("Anna", "Boris", "Alex");

List<Character> initials = names.stream()
    .map(name -> name.charAt(0))
    .collect(Collectors.toList());
    
    System.out.println(initials); // [A, B, A]
```

#### Task 3: Filter strings longer than 3 and collect them in a Set

```java
List<String> words = List.of("cat", "dog", "elephant", "ant", "bear");

Set<String> longWords = words.stream()
    .filter(word -> word.length() > 3)
    .collect(Collectors.toSet());
    
    System.out.println(longWords); // [bear, elephant]
```

### 7. Common errors when working with filter, map, collect

**Error #1: Forgot to collect — no result!**

The Stream API is as lazy as a cat on a windowsill: until you call a terminal operation (for example, collect or forEach), nothing happens. Simply writing users.stream().filter(...).map(...); will do nothing.

**Error #2: Reversing filter and map**

Sometimes beginners map first and then filter. For example, names.stream().map(String::length).filter(len -> len > 3) will yield numbers, not strings. If you need strings longer than 3, filter first, then transform.

**Error #3: Forgetting about immutability**

Stream API operations do not modify the original collection! They return a new result. After List<String> upper = names.stream().map(String::toUpperCase).collect(Collectors.toList()); , the names collection will remain the same.

**Error #4: Attempting to use an external mutable list**

Don't do this:

```java
List<String> result = new ArrayList<>();
names.stream().filter(...).forEach(name -> result.add(name));
```

It's better to use collect — it's safer and shorter.

**Error #5: NullPointerException**

If the collection can contain null elements, calling name.startsWith("A") on null will throw an error. Add a filter on null, if possible:

```java
.filter(name -> name != null && name.startsWith("A"))
```
---

🔥 Task#0_1 Filtering orders by price

You're working on an online store system.

You need to quickly determine which orders are considered "large."

You have a list of order prices:

```java
List<Integer> orders = List.of(120, 450, 90, 700, 300, 50);
```

Your task:

1. Retain only orders over 200.
2. Convert each amount to a string like this:

```
Order: $450
```

1. Collect the results into a list.
2. Display the list.

```java
List<Integer> orders = List.of(120, 450, 90, 700, 300, 50);
List<String> res = orders.stream()
    .filter(el -> el > 200)
    .map(el -> "Order: $" + el)
    .collect(Collectors.toList());
```

---

🔥Task#0_2 Preparing an email newsletter

The marketing system stores a list of users' email addresses.

Before sending the email, you need to:

- keep only Gmail addresses
- convert them to lowercase
- collect them into a Set (without duplicates)

Input data:

```java
List<String> emails = List.of(
    "Anna@gmail.com",
    "BORIS@yahoo.com",
    "alex@gmail.com",
    "anna@gmail.com",
    "test@mail.ru"
    );
```

Print the resulting Set.

```java
Set<String> res = emails.stream()
    .filter(el -> el.endsWith("gmail.com"))
    // .map(el -> el.toLowerCase() + "!")
    .map(String::toLowerCase)
    .collect(Collectors.toSet());

    System.out.println(res);
```

---

💡 Task#0_3 Finding short product codes

The warehouse system stores product codes:

```java
List<String> codes = List.of("A12", "LONG-777", "B7", "XX-9999", "Q1");
```

You need to:

1. Keep only codes ≤ 3 in length.
2. Convert them to uppercase.
3. Collect the results into a list.

---

💡 Task#0_4 Exam Checking System

You have student grades:

```java
List<Integer> grades = List.of(45,82,91,30,76,100,59);
```

You need to:

1. Keep only passing grades (>= 60).
2. Convert each grade to a string:

```
Passed: 82
```

1. Collect the results into a list.

---

🔥 Task#0_5 Clearing the user list

I have a list of names:

```java
List<String> users = List.of(
"Anna",
"",
"Boris",
" ",
"Alex",
"Ivan"
);
```

You need to:

1. Remove empty lines and strings with spaces.
2. Convert the remaining names to uppercase.
3. Collect the result into a list.

```java
List<String> res = users.stream()
    .filter(el -> !el.trim().isEmpty())
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

---

🔥 Task#0_6 Online Store: Expensive Goods

You have a product class:

```java
class Product {
    String name;
    double price;
    
    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}
```

Product list:

```java
List<Product> products = List.of(
    new Product("Laptop", 1200),
    new Product("Mouse", 25),
    new Product("Keyboard", 80),
    new Product("Phone", 900)
    );
```

You need to:

1. Keep only products over 100.
2. Get a list of their names.
3. Sort alphabetically.
4. Collect the results in a List (String).
5.

```java
List<String> res = products.stream() 
    .filter(el -> el.getPrice()>100) 
    .map(el -> el.getName()) 
    .sorted() 
    .collect(Collectors.toList());

    System.out.println(res);
```

---

🔥 Task#0_7 HR system: adult employees

```java
class Employee { 
    String name; 
    int age; 
    
    Employee(String name, int age) { 
        this.name = name; 
        this.age = age; 
    }
}
```

List of employees:

```java
List<Employee> employees = List.of(
    new Employee("Anna", 22),
    new Employee("Boris", 17),
    new Employee("Alex", 30),
    new Employee("Kate", 16)
    );
```

You need to:

1. Keep only adults.
2. Convert each to a string:

```
Anna (22)
```

1. Collect the result into a Set.
2.

```java
Set<String> res = employees.stream()
    .filter(el -> el.age >= 18)
    .map(el -> el.name + "(" + el.age + ")")
    .collect(Collectors.toSet());
```

---

💡 Task#0_8 Order Analysis

```java
class Order {
    String customer;
    int amount;
    
    Order(String customer, int amount) {
        this.customer = customer;
        this.amount = amount;
    }
}
```

Data:

```java
List<Order> orders = List.of(
    new Order("Anna", 500),
    new Order("Boris", 1200),
    new Order("Anna", 700),
    new Order("Ivan", 300)
    );
```

To do:

1. Keep orders over 400.
2. Get customer names.
3. Remove duplicates.
4. Collect the results into a List.

---

💡 Task#0_9 Movie Catalog

```java
class Movie {
    String title;
    double rating;
    
    Movie(String title, double rating) {
        this.title = title;
        this.rating = rating;
    }
}
```

List of movies:

```java
List<Movie> movies = List.of(
    new Movie("Avatar", 8.1),
    new Movie("Batman", 6.5),
    new Movie("Alien", 9.0),
    new Movie("Matrix", 8.7)
    );
```

You need to:

1. Keep movies with a rating >= 8.
2. Get the titles.
3. Convert them to uppercase.
4. Collect them into a list. </aside>

---

🔥 Task#0_10 Banking System

```java
class Account {
    String owner;
    double balance;
    
    Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }
}
```

Data:

```java
List<Account> accounts = List.of(
    new Account("Anna", 1500),
    new Account("Boris", -200),
    new Account("Ivan", 3000),
    new Account("Kate", -50)
    );
```

To do:

1. Keep only accounts with negative balances.
2. Get the owner names.
3. Sort alphabetically.
4. Combine into a List.

---

🔥 Task#0_11 Online course

```java
class Student { 
    String name; 
    int score; 
    
    Student(String name, int score) { 
        this.name = name; 
        this.score = score; 
    }
}
```

Data:

```java
List<Student> students = List.of( 
    new Student("Anna", 90), 
    new Student("Boris", 45), 
    new Student("Alex", 75), 
    new Student("Ivan", 30)
    );
```

You need to:

1. Keep only students with a score **>= 60**
2. Sort them by score **in descending order (from best to worst)**
3. Return a **list of `Student` objects**
4. (Optional) output them to the console

---
