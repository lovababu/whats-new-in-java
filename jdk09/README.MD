# Java 9 Features.

## Java Modules.
Multi-module java projects, and dynamically load modules in other module.
Refer [Java9Module Demo](https://github.com/lovababu/java9modules)  

## Collections.
### Immutable collection objects using static method of(...)  
Till jdk8, we have to use Collections.unmodifiableXXX() method to create Immutable Collection objects.  
From jdk9 onwards, verbosity of code reduced and use XXX.of() method to create immutable Collection object.   
Ex. List.of(), Set.of(), Map.of() -- all these methods return immutable collection objects.

## Diamond Operator.
### Anonymous Class Diamond Operator to specify Generic data type.  
Till Jdk8, we cannot declare anonymous class with Generics using Diamond operator, it leads into compilation issue.
From Jdk9 onwards, we can declare anonymous class with diamond operator.

## Try with resources.
We can refer object created outside the try block in try block to safely close the resource.

## Streams.
takeWhile(), dropWhile() and ofNullable() methods introduced in streams.

## Private methods in Interface.
### Method can be marked as private in interface.
Till Jdk8, we cannot define either variable or method with private access modifier.
From Jdk9 onwards, we can declare a method with private access modifier in interface and provide common implementation, 
which can be referred by default methods in same interface.

## NIO.
java.concurrent.Flow interface, and other classes to support pub/sub messaging.  
- SubmissionPublisher class introduced for pub sub model
- Flow.Subscriber interface to implement subscriber
## Completable feature complete with timeout.  
Till Jdk8, we don't have option to pass timeout to feature.complete() method.  
From Jdk9 onwards, we have future.completeOnTimeout() method completed before the given timeout.  

## Executor with delay time.
### CompletableFeature.delayedExecutor()
Till Jdk8, the task submitted to executor will execute immediate after submission.  
From Jdk9 onwards, we can create delayed executor to wait the executor to trigger submitted tasks.  

## Optional class with new methods.
From Jdk9 onwards, introduced new methods Optional.or() and Optional.stream()



