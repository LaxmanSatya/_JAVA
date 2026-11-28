# what is Throwable class

Throwable is the superclass (root class) of all errors and exceptions in Java.
Only objects that are instances of Throwable (or one of its subclasses) can be thrown by the Java Virtual Machine (JVM) or using the throw keyword, and only they can be caught in a catch block.

Hierarchy of Throwable

Throwable sits directly below Object (java.lang.Object → java.lang.Throwable) and splits into two main branches:

Subclass	Purpose	Examples	Should you catch it?
Error	Serious, unrecoverable system or JVM problems.	OutOfMemoryError, StackOverflowError	No. Your program usually cannot recover from these.
Exception	Conditions that a reasonable application might want to catch and handle.	IOException, SQLException, NullPointerException, and custom exceptions like InvalidTransactionException	Yes. You handle or declare these in your code.


Common Methods Provided by Throwable

Because Exception extends Throwable, your custom exception automatically inherits useful methods from it:
• getMessage(): Returns the error message string passed to the constructor.
• printStackTrace(): Prints the exception details and the exact line-by-line method call stack where the error occurred.
• getCause(): Returns the underlying Throwable that caused this exception (used in exception chaining).