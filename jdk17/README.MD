## Whats new in Jdk 17

### Sealed classes and Interfaces.
A sealed class or interface can be extended or implemented only by those classes and interfaces permitted to do so.  
**New keywords**: sealed and non-Sealed, permits  
**Pattern matching** support with Switch clause.  
**Reflection API** support to return sealed classes   
- Class<?>[] getPermittedSubclasses()
- boolean isSealed()

Refer SealedClassesDemo.java

### PseudoRandomNumberGenerators (PRNG)
introduced new package java.util.random with multiple random number generators and algorithms.  

Refer PRNGDemo.java

### java.io.Console#charset() method to return console charset.

System.console().charset() returns : IBM437
System.defaultCharset()    returns : windows-1252










   