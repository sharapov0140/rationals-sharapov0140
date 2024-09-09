//package com.cooksys.ftd.assignments.objects;
//
//public class Main {
//    public static void main(String[] args) {
//        // Basic creation and toString() test
//        IRational r1 = new Rational(1, 2);
//        IRational r2 = new SimplifiedRational(2, 4);
//        System.out.println("r1 = " + r1);
//        System.out.println("r2 = " + r2);
//
//        // Addition test
//        System.out.println("r1 + r2 = " + r1.add(r2));
//
//        // Subtraction test
//        System.out.println("r1 - r2 = " + r1.sub(r2));
//
//        // Multiplication test
//        System.out.println("r1 * r2 = " + r1.mul(r2));
//
//        // Division test
//        System.out.println("r1 / r2 = " + r1.div(r2));
//
//        // Negation test
//        System.out.println("Negation of r1 = " + r1.negate());
//
//        // Inversion test
//        System.out.println("Inversion of r1 = " + r1.invert());
//
////        // Test with negative numbers
////        IRational r3 = new Rational(-3, 4);
////        IRational r4 = new SimplifiedRational(6, -8);
////        System.out.println("r3 = " + r3);
////        System.out.println("r4 = " + r4);
////        System.out.println("r3 + r4 = " + r3.add(r4));
////
////        // Test simplification
////        IRational r5 = new SimplifiedRational(75, 100);
////        System.out.println("Simplified 75/100 = " + r5);
////
////        // Test equality
////        System.out.println("r1 equals r2? " + r1.equals(r2));
////        System.out.println("r3 equals r4? " + r3.equals(r4));
////
////        // Test with zero numerator
////        IRational r6 = new SimplifiedRational(0, 5);
////        System.out.println("r6 (zero numerator) = " + r6);
////
////        // Test division by zero (should throw an exception)
////        try {
////            IRational r7 = new Rational(1, 0);
////        } catch (IllegalArgumentException e) {
////            System.out.println("Caught exception for division by zero: " + e.getMessage());
////        }
////
////
////        try {
////            r6.invert();
////        } catch (IllegalStateException e) {
////            System.out.println("Caught exception for inverting zero: " + e.getMessage());
////        }
////    }
//}
