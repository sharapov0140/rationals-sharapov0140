package com.cooksys.ftd.assignments.objects;

import com.cooksys.ftd.assignments.objects.util.MissingImplementationException;

public class Rational implements IRational {
    /**
     * Constructor for rational values of the type:
     * <p>
     * `numerator / denominator`
     * <p>
     * No simplification of the numerator/denominator pair should occur in this method.
     *
     * @param numerator   the numerator of the rational value
     * @param denominator the denominator of the rational value
     * @throws IllegalArgumentException if the given denominator is 0
     */
    private int numerator;
    private int denominator;

    public Rational(int numerator, int denominator) throws IllegalArgumentException {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    /**
     * @return the numerator of this rational number
     */
    @Override
    public int getNumerator() {
        return numerator;
    }

    /**
     * @return the denominator of this rational number
     */
    @Override
    public int getDenominator() {
        return denominator;
    }
    /**
     * Specializable constructor to take advantage of shared code between Rational and SimplifiedRational
     * <p>
     * Essentially, this method allows us to implement most of IRational methods directly in the interface while
     * preserving the underlying type
     *
     * @param numerator the numerator of the rational value to construct
     * @param denominator the denominator of the rational value to construct
     * @return the constructed rational value
     * @throws IllegalArgumentException if the given denominator is 0
     */
//    1. Construct method:
//            * Implemented it to return a new instance of the class it's in (Rational or SimplifiedRational).
//            * Used polymorphism to preserve the underlying type.
    @Override
    public Rational construct(int numerator, int denominator) throws IllegalArgumentException {
        return new Rational(numerator, denominator);
    }


    /**
     * @param obj the object to check this against for equality
     * @return true if the given obj is a rational value and its
     * numerator and denominator are equal to this rational value's numerator and denominator,
     * false otherwise
     */
    @Override
    public boolean equals(Object obj) { // the purpose of this method is to check if the rational numbers are the same
        if (this == obj) return true;
        if (!(obj instanceof Rational)) return false;
        Rational that = (Rational) obj;
        return this.numerator == that.numerator && this.denominator == that.denominator; // if the numerator and denominator are the same, then the rational numbers are the same
    }


    /**
     * If this is positive, the string should be of the form `numerator/denominator`
     * <p>
     * If this is negative, the string should be of the form `-numerator/denominator`
     *
     * @return a string representation of this rational value
     */
//    7. Implementing toString():
//            * Used a conditional statement to determine if the fraction is negative.
//            * Always put the negative sign at the front for negative fractions.
    @Override
    public String toString() {
        if ((numerator < 0 && denominator < 0) || (numerator >= 0 && denominator > 0)) {
            return Math.abs(numerator) + "/" + Math.abs(denominator); // if the numerator is positive, the whole number is positive
        } else {
            return "-" + Math.abs(numerator) + "/" + Math.abs(denominator); // if the numerator is negative, the whole number is negative
        }
    }
}
