# This project is designed to demo java 25 features
It includes only two things:
* Flexible constructor bodies
* Pattern matching

## Flexible constructor bodies
Was introduced in [JEP 482](https://openjdk.org/jeps/482) in Java 23, Java 25 is the first LTS version which has that feature.

### Some history why it was done like this
The problem which this feature solves, lays when first version of Java was developed.

Here is the Java similar example:

```java
class Base {
    public Base() {
        someMethod();
    }

    public void someMethod() {
        System.out.println("I'm a based method");
    }
}

class Child extends Base {
    @Override
    public void someMethod() {
        System.out.println("I'm a child method");
    }
}
public class Main {
    public static void main() {
        Base base = new Child();
        System.out.println("Invoking some method from base");
        base.someMethod();
    }
}
```

<details>
Java did that differently, and polymorphism in constructors works 🎉
</details>

However, there are another set of problems with it:
```java
//TODO this should a poll, a poll should be created before running this and showing the results
// since not many people know the exact answer
class Base {
    public Base() {
        someMethod();
    }

    public void someMethod() {
        System.out.println("I'm a based method");
    }
}

class Child extends Base {
    private final String name;

    public Child(String name) {
        this.name = name;
    }
    
    @Override
    public void someMethod() {
        System.out.printf("I'm a child method, my name is: %s\n", name);
    }
}
public class Main {
    public static void main() {
        Base base = new Child();
        System.out.println("Invoking some method from base");
        base.someMethod();
    }
}
```

<details>
The <b>name</b> will be null, so polymorphism works kind of, but not really.
In this example there is implicit super call which is placed before name is assigned.
</details>

Intuitively, this is the first thing which every developer does, is this:

```java
class Child extends Base {
    private final String name;

    public Child(String name) {
        this.name = name;
        super();
    }
    
    @Override
    public void someMethod() {
        System.out.printf("I'm a child method, my name is: %s\n", name);
    }
}
```

<details>
<p>
    But this code won't compile prior Java 23.
    You will get a compile error stating that the <b>super()</b> must be the first statement in the constructor,<br>
    which is really sad, because all we want to do here is initialize our own fields before invoking parent constructor, to make this scuffed example work.
</p>

<p>
    This compile error is even stranger, since we are ALLOWED to call "instance methods" from a constructor, and because of that we may get such bug, but we aren't allowed to fix that.
</p>

<p>
    You may also say that sometimes this is "a bad design", that we call instance methods from a constructor.
    But I will say that it is sometimes pretty, and much better than alternative solutions.
</p>
</details>

Note, that you could also use `this()` in the same way, as you can use `super()`. Here is the example:

```java
public class Entity {
    private String name;

    public Entity(String name) {
        this.name = name;
    }

    public Entity(String firstName, String lastName) {
        if (firstName.isBlank() || lastName.isBlank()) {
            throw new IllegalStateException("Cannot create entity with blank first name or blank last name");
        }
        this(firstName + " " + lastName);
    }

    static void main() {
        Entity entity = new Entity("", "1");
        System.out.println(entity);
    }
}
```
<hr>

### Summary
TODO write here summary, tell about "prolugue", "epilog" in the constructor, and tell which restrictions are applied there.
Maybe even add some code which cannot be compiled and violates some restriction (and you can even create a poll based on that)


## Pattern matching

### Sealed types
This is going to be a quick introduction to sealed types, in case if you don't know if they exist.
Was introduced as final feature in Java 17.
Here is the links to the JEPs: 
* [JEP 360(First preview)](https://openjdk.org/jeps/360)
* [JEP 397(Second Preview)](https://openjdk.org/jeps/397)
* [JEP 409(Final)](https://openjdk.org/jeps/409)

<hr>

<details>
With this feature, you can limit the inheritance of your classes by explicitly allowing some classes to extend your class.

Any type which extends your type must be:
* explicitly permitted using `permits` clause in the parent class
* the child type should be `final` or should be also marked as `sealed`

By doing this, the compiler will for sure now what is going to implement/extend some class/interface, and this could become very useful when we look at it further.

Some small example:
```java
sealed interface Shape permits Circle, Square {
}

class Circle implements Shape {
}

class Square implements Shape {
}

```

Note, that JVM will protect you from any unwanted implementations even if you are trying to generate bytecode on the fly,
or somehow added new implementation to the classpath without explicitly specifying it in `permits` clause.
</details>


### Introduction to pattern matching

Now imagine a problem, that you have some kind of complex hierarchy of classes.
And you want to do something with those classes, like in our example with "shapes" it could be calculating the surface area of a Shape, or something like that

#### What do most people do in this case?

<details>
Well most people are adding the new method into parent class, if "entities" should have some "common feature".
In our case we could add the method to calculate "surface area" right into the `Shape` interface.

This is actually the most classical example when you look for "SOLID" principles, most probably for "O" - (Open Closed).

And in this case, the compiler will tell you that you added a method and "forgot to implement it" somewhere, which is kind of nice thing to be honest.
</details>

#### What could possibly go wrong with that approach?

<details>
The answer is, if you keep adding new things to your classes, just to do something "else", you may get very chunky classes.

* And if you for example don't need something, you may have now "dead code", because you need to delete those "not needed anymore methods" from all the classes. And this is a problem, for example "dead code" could be additional thing to test (you'll have "low code coverage" because of it).
* Or it might bloat the code review, when you are going to delete it from all the places, it will be huge chunk to review, which is also a problem.
* And most importantly, you may accidentally violate **I** (_Interface Segregation_) principle from **SOLID** and **S** (_Single Responsibility_)
* And because of the previous one, the class might be harder to read and understand (because you have too much stuff in one place). And it's hard to distinguish what is related to "domain", and what is just some kind of operations.

</details>

#### If it goes wrong, then how to solve that?
<details>

I know that there is at least one way to solve it, the "Visitor Pattern", [quick explanation](https://youtu.be/UQP5XqMqtqQ?si=bWmqcwarjT0mXyyY) which I've watched.

Probably you are familiar with the pros of the visitor pattern, I'm going to list here cons:
* There is a chance that you may forget to implement `accept` method (which accepts the visitor and dispatches the object to the right method in the visitor)
* Could be too complex for small projects (because you have to go through several classes), a lot of "boilerplate" code because of that, visit methods, `accept` method, interfaces
* There is a coupling between the visitor and your domain objects (because of `accept` method in them), although maybe it's not that big of an issue


We can even compare the two implementations (written by Gemini).
##### Classical visitor pattern
```java
interface ItemElement {
    /**
     * accept method
     * In 99.9% of the cases you will have the exact same implementation in each class, but you cannot abstract this method,
     * the project won't compile (because there is no "abstract" type in the {@link ShoppingCartVisitor} 
     * @param visitor the visitor
     * @return returns the result of the {@link ShoppingCartVisitor#visit} method
     */
    int accept(ShoppingCartVisitor visitor);
}

record Book(int price, String isbn) implements ItemElement {
    @Override
    public int accept(ShoppingCartVisitor visitor) {
        return visitor.visit(this);
    }
}

record Fruit(int pricePerKg, int weight) implements ItemElement {
    @Override
    public int accept(ShoppingCartVisitor visitor) {
        return visitor.visit(this);
    }
}

interface ShoppingCartVisitor {
    int visit(Book book);
    int visit(Fruit fruit);
}

class ShoppingCartVisitorImpl implements ShoppingCartVisitor {

    @Override
    public int visit(Book book) {
        int cost = book.price();
        System.out.println("Book ISBN: " + book.price() + " cost = " + cost);
        return cost;
    }

    @Override
    public int visit(Fruit fruit) {
        int cost = fruit.pricePerKg() * fruit.weight();
        System.out.println(fruit.weight() + "kg of fruit cost = " + cost);
        return cost;
    }
}
```

##### The fancy example of it using pattern matching
```java
// 1. Define a sealed hierarchy
sealed interface ItemElement permits Book, Fruit {}

// 2. Use Records for concise data
record Book(int price, String isbn) implements ItemElement {}
record Fruit(int pricePerKg, int weight) implements ItemElement {}

public class ShoppingCartModern {
    public static void main(String[] args) {
        ItemElement[] items = { new Book(20, "123"), new Fruit(10, 2) };

        int total = 0;
        for (var item : items) {
            // 3. The logic is centralized and exhaustive
            total += calculatePrice(item);
        }
        System.out.println("Total: " + total);
    }

    static int calculatePrice(ItemElement item) {
        return switch (item) {
            case Book b -> b.price();
            case Fruit f -> f.pricePerKg() * f.weight();
            // if you add a default branch here, you're doomed yourself, now compiler won't tell you that you forgot to update your logic 
        };
    }
}
```

This example looks cleaner, at least for me.

But if you add too many cases in one switch it will look ugly.
But the same thing with visitor by the way, if you put too many visit methods in Visitor interface, you will have the exact same ugliness.
</details>


#### Additional fancy things with switch pattern matching
Imagine that you want to write something like this:
```java
    static int calculatePrice(ItemElement item) {
        return switch (item) {
            case Book b -> {
                if(b.discount() > 0){
                    return b.price() / b.discount();
                }
                yield b.price();
            }
            case Fruit f -> f.pricePerKg() * f.weight();
            // if you add a default branch here, you're doomed yourself, now compiler won't tell you that you forgot to update your logic 
        };
    }
```
##### Is there a better way to do that?
<details>
Well there is, the new keyword `when`.

The syntaxis is like this:
`case Something s when <CONDITION>`
instead of `<CONDITION>` you can put any boolean expression, and you can also use there your matched type via variable `s`.


</details>

TODO:
* read this section about pattern matching, review it
* add links to the JEPs for pattern matching for `switch` and `instanceof`, including non-final JEPs, and mark the final ones and tell in which version of the jdk it is available
* tell about record decompositions add JEPs to that
* Find other interesting JEPs which are related to this topic and link them here (including those which might be final in Future JDKs)
* extract all the examples in this readme into the project (as .java files)
* make the tasks or questions more interractive, most probably I should give the challenge somehow, because I'm still showing stuff, not "asking" stuff
* tell about "unnamed pattern" (_, underscore) for pattern matching
* add more detaisl about `when` keyword
* create the polls with answers and send it so it could be used during the meeting
* shorten the problem statement for pattern matching
* add summary for pattern matching
* add the example which can be coded for pattern matching, like with interface which returns the type for Enum and then you switch on that enum, and after that they should rewrite it with new fancy pattern matching and sealed types
* add the example for flexible constructors, in the poll format, or maybe as the example which could
* add in the final presentation only those things which are really important
* improve introduction to flexible constructor bodies and what kind of problem they solve
* somehow make the talk includes all the things and it is within 30 minutes(most probably choose the most important things)
* after all the improvements try mock demo of it with the timer set to 30 minutes, to make sure that you tell about most important stuff within that time


## Links to talks which were used as references:
* https://youtu.be/3k2bIMFeIp8?si=bV7zoTLil8FIw87E
* https://www.youtube.com/watch?v=V_mzFdFTk6I


