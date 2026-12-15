 //      +----------------+
 //      |   Iterable     |  <-- Interface implemented by collection
 //      |  iterator()    |
 //      +--------+-------+
 //               |
 //               v
 //      +----------------+
 //      |   Iterator     |  <-- Returned by iterator()
 //      | hasNext()      |
 //      | next()         |
 //      | remove()       |
 //      +--------+-------+
 //               |
 //               v
 //       ----------------
 //      |   for-each    |  <-- Compiler transforms for-each loop
 //      |  loop uses    |      into calls to iterator.hasNext() & next()
 //      ----------------
 //               |
 //               v
 //      +----------------+
 //      |  spliterator   |  <-- Default method in Iterable
 //      | Uses iterator()|
 //      | to create a    |
 //      | Spliterator for|
 //      | streams / parallel|
 //      +---------------































public class useful {
    
}
