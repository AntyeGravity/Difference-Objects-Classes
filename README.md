# Difference-Objects-Classes

## The Difference Between a Class and an Object

An object is a specific instance of a class. That definition sounded more complicated to me than it needed to be. What helped me understand it was thinking about an appointment calendar. In that program, `Appointment` is the class, and one specific entry, like my Monday appointment at 3:30, is an object.

I think of the class as a blank appointment form. It tells the program what information every appointment should have: a date, a start time, an end time, and a description. The blank form doesn’t tell me where I need to be on Monday. If it did, I’d have bigger problems than learning Java. I have to fill in the details for my actual appointment. That filled-out entry is the object.

Let’s say I also add saxophone practice for Tuesday at 6:00. Now I have two objects made from the same class. Both entries have a start time, but the times are different. If the program asks the Monday appointment when it starts, it gets 3:30. If it asks the saxophone practice entry the same question, it gets 6:00. The class defines how an appointment answers that question, but each object answers with its own information.

The part that made it click for me was counting the entries. If I put six appointments on my calendar, I have six objects. I don’t need six classes, because all six entries follow the same basic setup. And if I move saxophone practice to 7:00, only that entry changes. My Monday appointment stays at 3:30, which is good because I’d rather not explain that my saxophone made me late. That’s the difference in plain English: the class lays out what an appointment looks like, and the object is one actual appointment entry.

## Run the example

Open the project folder in your Java IDE and run `Main.java`, or compile and run it with a JDK:

```sh
javac Appointment.java Main.java
java Main
```
