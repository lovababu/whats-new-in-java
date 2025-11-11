## JDK 21 new features

### Runtime.exec and ProcessBuilder Logging of Command Arguments  
Processes started by Runtime.exec and ProcessBuilder can be enabled to log the command, arguments, directory, stack trace, and process id.  
Logging of the information is enabled when the logging level of the System#getLogger(String) named java.lang.ProcessBuilder is System.Logger.Level.DEBUG 
or Logger.Level.TRACE. When enabled for Level.DEBUG, only the process id, directory, command, and stack trace are logged. When enabled for Level.TRACE, the command arguments are included with the process id, directory, command, and stack trace.

### System.exit() and Runtime.exit() Logging  
Calls to java.lang.System.exit() and Runtime.exit() are logged to the logger named java.lang.Runtime with a logging level of System.Logger.DEBUG.

### Math.clamp() and StrictMath.clamp() Methods  
The methods Math.clamp() and StrictMath.clamp() are added to conveniently clamp the numeric value between the specified minimum and maximum values.

A clamp function restricts a value to within a range. It ensures a given value doesn’t fall outside specific lower and upper boundaries.

Refer org/avol/jdk21/math/MathEx.java

### New String indexOf(int,int,int) and indexOf(String,int,int) Methods to Support a Range of Indices  
Two new methods indexOf(int ch, int beginIndex, int endIndex) and indexOf(String str, int beginIndex, int endIndex) are added 
to java.lang.String to support forward searches of character ch, and of String str, respectively, and limited to the specified 
range of indices.

Refer org/avol/jdk21/string/StringEx.java

### Unicode Emoji Properties
The following six new methods are added to java.lang.Character for obtaining Emoji character properties, which are defined in the Unicode Emoji Technical Standard (UTS #51) :  

isEmoji(int codePoint)  
isEmojiPresentation(int codePoint)  
isEmojiModifier(int codePoint)  
isEmojiModifierBase(int codePoint)  
isEmojiComponent(int codePoint)  
isExtendedPictographic(int codePoint)  

### New splitWithDelimiters() Methods Added to String and java.util.regex.Pattern  

Unlike the split() methods, these new splitWithDelimiters(regx, limit) methods in java.lang.String and java.util.regex.Pattern return an alternation of strings 
and matching delimiters, rather than just the strings.  

Refer org/avol/jdk21/string/StringSplitEx.java

### The java.net.http.HttpClient Is Now AutoCloseable  
The following methods have been added to the API:  

void close(): closes the client gracefully, waiting for submitted requests to complete.  
void shutdown(): initiates a graceful shutdown, then returns immediately without waiting for the client to terminate.  
void shutdownNow(): initiates an immediate shutdown, trying to interrupt active operations, and returns immediately without waiting for the client to terminate.  
boolean awaitTermination(Duration duration): waits for the client to terminate, within the given duration; returns true if the client is terminated, false otherwise.  
boolean isTerminated(): returns true if the client is terminated.  
The instances returned by HttpClient.newHttpClient(), and the instances built from HttpClient.newBuilder(), provide a best effort implementation for these methods.  

Refer org/avol/jdk21/httpclient/HttpClientEx.java

### New StringBuilder and StringBuffer repeat Methods  
The methods public StringBuilder repeat(int codePoint, int count) and public StringBuilder repeat(CharSequence cs, int count) have been added to java.lang.StringBuilder 
and java.lang.StringBuffer to simplify the appending of multiple copies of characters or strings.  

### Sequenced Collections  
The Sequenced Collection API introduces several new interfaces into the collections framework, providing enhancements to many existing collections classes.  

List, Set and Map extending from SequencedCollection class, hence new methods added to collections.  
-reversed(), addfirst(), addLast(), getFirst(), getLast()  

Refer org/avol/jdk21/collections/SequencedCollectionEx.java

### Record Pattern
Enhance the Java programming language with record patterns to deconstruct record values.   
Record patterns and type patterns can be nested to enable a powerful, declarative, and composable form of data navigation and processing.

https://openjdk.org/jeps/440

```
 if (obj instanceof Point(int x, int y)) {  //Point(int x, int y) is record pattern.
    System.out.println(x+y);
 }
```

### Pattern Matching for switch  
Enhance the Java programming language with pattern matching for switch expressions and statements.

https://openjdk.org/jeps/441

### Virtual Threads
Project loom.

Virtual threads are lightweight threads that reduce the effort of writing, maintaining, and debugging high throughput concurrent applications.
A thread is the smallest unit of processing that can be scheduled. It runs concurrently with and largely independently of other such units.
It is an instance of java.lang.Thread, there are two kinds of threads, Platform threads and Virtual Threads.

**Platform Thread** is implemented as a thin wrapper around an operating system(OS) thread. Platform thread runs java code on its underlying OS thread, 
and the Platform thread captures its OS thread for the platform thread's entire lifetime.
OS threads are limited depends on system cpu configuration, hence Platform threads also limited.

**Virtual Thread** is also an instance of java.lang.Thread, however a virtual thread is not tied to a specific OS thread.
A virtual Thread still run code on an OS thread. However, when code running in a virtual thread calls a blocking I/O operation, the Java runtime 
suspends the virtual thread until it can be resumed.  
The OS thread associated with the Suspended virtual thread is now free to perform operations for other virtual threads.
Virtual threads are suitable for running tasks that spend most of the time blocked, often waiting for I/O operations 
completed. However, they are not intended for long-running CPU intensive operations.  

_The Operating System schedules when a Platform Thread to run. However, The Java Runtime schedules when a Virtual Thread is run._      
Virtual thread mounted in Platform thread which is called carrier. When virtual thread perform any IO blocking operation, it will be unmounted from Platform thread.  

Virtual threads can be pinned to its carrier (Platform thread), in this case a Virtual thread cannot be unmounted during blocking operations, 
fallowing situations virtual threads cannot be unmounted,  
- The virtual thread runs code inside a synchronized block or method.
- The virtual thread runs a native method or a foreign function.  
so to be cautious when running virtual threads within synchronized block or dealing with Foreign memory APIs.  

**Why?**  
Use virtual threads in high-throughput concurrent applications, especially those that consist of a thread number of concurrent tasks that spend much of their time in waiting.
Virtual threads are not faster threads; they do not run code faster than platform threads, but they provide scale (higher throughput).

**How?**
The `Thread` and `Thread.Builder` APIs provide ways to create both platform and virtual threads.  
The `java.util.concurrent.Executors` class also define methods to create `ExecutorService` that starts a new virtual thread for each task.  

    `Thread vt = Thread.ofVirtual().start( () -> System.out.println("Hello Virtual Thread"));  
     vt.join();
    `
`Thread.Builder` let you create thread with common properties like name. `Thread.Builder.OfPlatform` sub-interface to create Platform Thread, and 
`Thread.Builder.OfVirtual` sub-interface to create virtual thread.  

**Create and Run virtual threads using Executors framework.**
Executors framework in java to manage threads creation and execution. `Executors.newVirtualThreadPerTaskExecutor()` method returns `ExecutorService`.   

    `
    try (ExecutorService myExecutor = Executors.newVirtualThreadPerTaskExecutor()) {
    Future<?> future = myExecutor.submit(() -> System.out.println("Running thread"));
    future.get();
    System.out.println("Task completed");
    // ...
    `

Debugging Virtual threads,
- JDK Flight recorder emit events related to virtual threads (jdk.VirtualThreadStart, jdk.VirtualThreadEnd, 
jdk.VirtualThreadSubmitFailed, and jdk.VirtualThreadPinned)
- 
https://www.youtube.com/watch?v=13EtTQbfW_E

### Preview Features

## Scoped Variables - PREVIEW feature.
Design flaws with ThreadLocal variables,
- Unconstrained Mutability: Every thread local variable is mutable, this might create a problem when multiple components within thread update the shared state.
- Unbounded Lifetime: Java runtime retains a thread local variable for the lifetime of the thread or until code in the thread calls the thread local object's remove method, this may cause long-term memory leak.
- Expensive Inheritance: The overhead of thread-local variables maybe worse when using large numbers of threads because thread local variables of a parent thread can be inherited by child threads.

**Scoped variable are going to address above challenges,**  
Introduce scoped values, values that may be safely and efficiently shared to methods without using method parameters.
They are preferred to thread-local variables, especially when using large numbers of virtual threads.
- Ease of use — Provide a programming model to share data both within a thread and with child threads, to simplify reasoning about data flow.
- Comprehensibility — Make the lifetime of shared data visible from the syntactic structure of code.
- Robustness — Ensure that data shared by a caller can be retrieved only by legitimate callees.
- Performance — Allow shared data to be immutable so as to allow sharing by a large number of threads, and to enable runtime optimizations.


    `final static ScopedValue<...> V = ScopedValue.newInstance();

    // In some method
    ScopedValue.where(V, <value>)
    .run(() -> { ... V.get() ... call methods ... });
    
    // In a method called directly or indirectly from the lambda expression
    ... V.get() ...
    `


#### Foreign Functions and Memory APIs.
Introduce an API by which Java programs can interoperate with code and data outside the Java runtime. 
By efficiently invoking foreign functions (i.e., code outside the JVM), and by safely accessing foreign memory (i.e., memory not managed by the JVM), 
the API enables Java programs to call native libraries and process native data without the brittleness and danger of JNI.  

#### String Templates
String Templates removed from JDK 23, its no longer supported by JDK.

