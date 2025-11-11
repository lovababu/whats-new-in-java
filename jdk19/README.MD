## Whats new in Jdk 19

### Unicode 14.0 support
This release upgrades Unicode support to 14.0
https://unicode.org/versions/Unicode14.0.0/

Added additional 838 (total 144,697) new characters, 5(total 159) scripts and 37 new emojis.

### New system properties  
`stdout.encoding` and `stderr.encoding` introduced, and these properties are being used by system.out and system.err.  
The default values of these system properties depend on the platform.   
The values take on the value of the native.encoding property when the platform does not provide streams for the console.   
The properties can be overridden on the launcher's command line option (with -D) to set them to UTF-8 where required.

### Additional Date-Time Formats

FormatStyle.FULL/LONG/MEDIUM/SHORT are available.   
Now the users can specify their own flexible style with this new DateTimeFormatter.ofLocalizedPattern(String requestedTemplate) method. 

Refer org/avol/jdk19/datatime/DateTimeEx.java  

### New Methods to Create Preallocated HashMaps and HashSets

New static factory methods have been introduced to allow creation of HashMap and related instances that are preallocated to accommodate an expected number of mappings or elements.  

     HashMap.newHashMap
     LinkedHashMap.newLinkedHashMap
     WeakHashMap.newWeakHashMap
     HashSet.newHashSet
     LinkedHashSet.newLinkedHashSet

Refer org/avol/jdk19/collections/CollectionsEx.java

### Add a -providerPath Option to jarsigner  
https://bugs.openjdk.org/browse/JDK-8281175
















   