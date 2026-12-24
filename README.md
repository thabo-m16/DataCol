# DataCol
There are two main categories of interfaces in the Collections Framework: collections and maps.
1. Collections are about storing objects and iterating over them. The Collection interface is the root interface of this category. In fact, the Collection interface extends the Iterable interface, but this interface is not part of the Collections Framework.
2. A Map stores an object along with a key, which represents that object, just as a primary key represents an object in a database, if you are familiar with this concept. Sometimes you will hear that maps store key/value pairs, which exactly describes what a map does. The Map interface is the root interface of this category.
   NB
   Vector and Stack. The Vector class has been retrofitted to implement the List interface. If you are using a vector in a non-concurrent environment, then you can safely replace it with ArrayList. The Stack class extends Vector and should be replaced by ArrayDeque in non-concurrent environments.
The Vector class uses the Enumeration interface to model its iterator. This interface should not be used anymore: the preferred interface is now the Iterator interface.
Hashtable: This class has been retrofitted to implement the Map interface. If you are using instances of this class in a non-concurrent environment, then you can safely replace its use with HashMap. In a concurrent environment, ConcurrentHashMap can be used as a replacement.

 - An object that implements Iterable is an object that you can iterate over.
 - A List stores the first added value to the first index which helps with iterating data.
 - A set does not duplicate values. Set does not implement a List because it does not have indexes.

The Set interface has itself two extensions: SortedSet and NavigableSet.

The SortedSet interface maintains its elements sorted in ascending order. Once again, how this is enforced is the responsibility of the implementation, as you will see later.

To be able to sort them, a SortedSet needs to compare your elements. How can it achieve that? Well, there are two standard mechanisms defined in the Java language for that.

Your elements may implement the Comparable interface, and provide a compareTo() method
You give a Comparator to the SortedSet so that it can compare them.
Even if your elements are Comparable, you can still provide a Comparator when building a SortedSet. This may prove useful if you need to sort your elements in an order that is different from the one implemented in the compareTo() method.

What is the difference between sorting and ordering? A List keeps its elements in the order they have been added, and a SortedSet keeps them sorted. Sorting elements means that the first element you get while traversing a set will be the lowest one, in the sense of a given comparison logic. Ordering elements means that the order in which you added them in a list is kept throughout the life of this list. So the first element you get while traversing a list is the first that has been added to it.

The SortedSet adds several operations to Set. Here is what you can do with a SortedSet.

You can get the lowest element of the set with the first() and getFirst() methods.
You can get the largest element of the set with the last() and getLast() methods.
You can extract a headSet and a tailSet of all the elements less than, or greater than or equal than a given element.
Iterating over the elements of a SortedSet will be made from the lowest element to the greatest.

The NavigableSet does not change the behavior of a SortedSet. It adds several very useful operations on SortedSet, among them the possibility to iterate over the elements in the descending order.

 add() has some exceptions:
 - UnsupportedOperationException.
 - NullPointerException
 - ClassCastException
 - IllegalArgumentException.

Methods that handle elements of a collection:
retainAll(). contains(), removeAll() - This operation retains only the elements from this collection that are contained in the other collection; 

Methods that handle the collection itself:
size() - Returns the number of elements in a collection
isEmpty() - Tells you if the given collection is empty or not.
clear() - deletes the contents within the collection.

FILTERING OUT ELEMENTS OF A COLLECTION WITH A PREDICATE:
Java SE 8 added a new feature the Collection interface: the possibility to filter out elements of a collection with a predicate.

Suppose you have a List<String> and you need to remove all the null strings, the empty strings and the strings longer than 5 characters. In Java SE 7 and earlier, you can use the Iterator.remove() method to do that, calling it in an if statement. You will see this pattern along with the Iterator interface. With removeIf(), your code becomes much simpler:
