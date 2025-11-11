package org.avol.jdk17.serializationfilter;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Objects;
import java.util.function.BinaryOperator;

public class SerializationFilters {

    public static void main(String[] args) {
        var filters = ObjectInputFilter.Config.createFilter("org.avol.jdk17.serializationfilter.SomeTrustProjo;!*");
        ObjectInputFilter.Config.setSerialFilter(filters);

        SomeTrustPojo trustPojo = new SomeTrustPojo();
        trustPojo.setId(1);
        trustPojo.setName("I am trusted");

        SomeUnTrustPojo unTrustPojo = new SomeUnTrustPojo();
        unTrustPojo.setId(2);
        unTrustPojo.setName("I am not trusted");
        unTrustPojo.setPassword("<hack>,,,</hack>");

        try {
            FileOutputStream fileOut = new FileOutputStream("./serialized.txt");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(trustPojo);
            out.close();
            fileOut.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        try {
            // Create a FilterInThread filter factory and set
            var filterInThread = new FilterInThread();
            ObjectInputFilter.Config.setSerialFilterFactory(filterInThread);

            // Create a filter to allow example.* classes and reject all others
            filterInThread.doWithSerialFilter(filters, () -> {
                ObjectInputStream in = null;
                try {
                    in = new ObjectInputStream(new FileInputStream("./serialized.txt"));
                    byte[] bytes = in.readAllBytes();
                    in.close();
                    if (bytes.length > 0) {
                        ByteArrayInputStream inStream = new ByteArrayInputStream(bytes);
                        ObjectInputStream is = new ObjectInputStream(inStream);
                        var o = is.readObject();
                        System.out.println(o);
                    }
                } catch (IOException | ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    static class FilterInThread implements BinaryOperator<ObjectInputFilter> {

        // ThreadLocal to hold the serial filter to be applied
        private final ThreadLocal<ObjectInputFilter> filterThreadLocal = new ThreadLocal<>();

        // Construct a FilterInThread deserialization filter factory.
        public FilterInThread() {}

        /**
         * The filter factory, which is invoked every time a new ObjectInputStream
         * is created.  If a per-stream filter is already set then it returns a
         * filter that combines the results of invoking each filter.
         *
         * @param curr the current filter on the stream
         * @param next a per stream filter
         * @return the selected filter
         */
        public ObjectInputFilter apply(ObjectInputFilter curr, ObjectInputFilter next) {
            if (curr == null) {
                // Called from the OIS constructor or perhaps OIS.setObjectInputFilter with no current filter
                var filter = filterThreadLocal.get();
                if (filter != null) {
                    // Prepend a filter to assert that all classes have been Allowed or Rejected
                    filter = ObjectInputFilter.rejectUndecidedClass(filter);
                }
                if (next != null) {
                    // Prepend the next filter to the thread filter, if any
                    // Initially this is the static JVM-wide filter passed from the OIS constructor
                    // Append the filter to reject all UNDECIDED results
                    filter = ObjectInputFilter.merge(next, filter);
                    filter = ObjectInputFilter.rejectUndecidedClass(filter);
                }
                return filter;
            } else {
                // Called from OIS.setObjectInputFilter with a current filter and a stream-specific filter.
                // The curr filter already incorporates the thread filter and static JVM-wide filter
                // and rejection of undecided classes
                // If there is a stream-specific filter prepend it and a filter to recheck for undecided
                if (next != null) {
                    next = ObjectInputFilter.merge(next, curr);
                    next = ObjectInputFilter.rejectUndecidedClass(next);
                    return next;
                }
                return curr;
            }
        }

        /**
         * Apply the filter and invoke the runnable.
         *
         * @param filter the serial filter to apply to every deserialization in the thread
         * @param runnable a Runnable to invoke
         */
        public void doWithSerialFilter(ObjectInputFilter filter, Runnable runnable) {
            var prevFilter = filterThreadLocal.get();
            try {
                filterThreadLocal.set(filter);
                runnable.run();
            } finally {
                filterThreadLocal.set(prevFilter);
            }
        }
    }
}
