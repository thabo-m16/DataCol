/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datacol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Predicate;
public class DataCol {

    public static void main(String[] args) {
        Collection<String> col = new ArrayList<>();
        col.add("Thabo");
        col.add("Miya");
        col.add("Simphiwe");
        
        Collection<String> mol = new ArrayList<>();
        mol.add("Thabo");
        mol.add("Miya");
        mol.add("Simphiwe");
        mol.add("amagama");
        
        System.out.println("------------------------------------");
        
        System.out.println("Size of col: " + col.size() + "\nIs it empty? " + col.isEmpty());
        System.out.println("Size of mol: " + mol.size() + "\nIs it empty? " + mol.isEmpty());
        
        col.addAll(mol);
        int num = 1;
        Iterator<String> iterate = col.iterator();
        while(iterate.hasNext()){
            String name = iterate.next();
            System.out.print(num + ". " + name + "\n");
            if(name.equals("Thabo")){//A concurrentmodification exception is thrown if a collection is modified during a iteation.
                iterate.remove();
            }
            
            num++;
        }
        
        Predicate<String> isNull = Objects::isNull; //Using the Objects class makes it easier to work with null value
        Predicate<String> isEmpty = String::isEmpty; //The String primitive type is tolerant to the null version of this type which is inverted commas that have no string values
        Predicate<String> isNullOrEmpty = isNull.or(isEmpty);
        
        col.add(null);
        col.add("");
        
        System.out.println("Before Null is removed: " + col);
        col.removeIf(isNullOrEmpty);
        System.out.println("After Null is removed: " + col);
        
        String[] arr = col.toArray(String[]::new);
        for(String n: arr){
            System.out.print(n + "\n");
        }
    }
}
