# Language Preview features

# Primitive Types in Patterns, InstanceOf, and switch
Enhance pattern matching by allowing primitive type patterns in all pattern contexts, and extend instanceof and switch to work with all primitive types.

# Module Import Declarations
Enhance the Java programming language with the ability to succinctly import all of the packages exported by a module. This simplifies the reuse of modular libraries, but does not require the importing code to be in a module itself.

# Flexible Constructor Bodies
In constructors in the Java programming language, allow statements to appear before an explicit constructor invocation, i.e., super(..) or this(..). The statements cannot reference the instance under construction, but they can initialize its fields. Initializing fields before invoking another constructor makes a class more reliable when methods are overridden. 

# Implicitly Declared Classes and Instance Main Methods
Evolve the Java programming language so that beginners can write their first programs without needing to understand language features designed for large programs.

# Stream Gatherers 
Enhance the Stream API to support custom intermediate operations. This will allow stream pipelines to transform data in ways that are not easily achievable with the existing built-in intermediate operations.

# Structured Concurrency 
Simplify concurrent programming by introducing an API for structured concurrency. Structured concurrency treats groups of related tasks running in different threads as a single unit of work, thereby streamlining error handling and cancellation, improving reliability, and enhancing observability.

# Scoped Values
Introduce scoped values, which enable a method to share immutable data both with its callees within a thread, and with child threads. Scoped values are easier to reason about than thread-local variables. They also have lower space and time costs, especially when used together with virtual threads (JEP 444) and structured concurrency (JEP 480).

# Vector API (incubator)
Introduced an API to express vector computations that reliably compile at runtime to optimal vector instructions on supported CPU architecture, thus achieving performance superior to equivalent scalar compuations.

# Graal JIT now available as part of Oracle JDK
The oracle GraalVM JIT compiler is now included among the JITs available as part of the oracle JDK.

# Default Garbage collector
Generational ZGC is the default garbage collector in JDK 23. It is a generational garbage collector that is designed to provide low latency and high throughput for applications with large heaps.

# Markdown documentation comments.
Enable java doc documentation comments in markdown format rather than solely in a mixture of HTML and JavaDoc@-tags.

# Parallel GC Full GC Algorithm
Parallel GC uses the same Full GC algorithm found in serial GC and G1 GC full GCs.



