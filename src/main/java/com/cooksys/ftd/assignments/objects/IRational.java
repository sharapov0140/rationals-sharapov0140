package com.cooksys.ftd.assignments.objects;

import com.cooksys.ftd.assignments.objects.util.MissingImplementationException;

interface IRational {

	/**
	 * @return the numerator of this rational number
	 */
	int getNumerator();

	/**
	 * @return the denominator of this rational number
	 */
	int getDenominator();

	/**
	 * Specializable constructor to take advantage of shared code between
	 * Rational and SimplifiedRational
	 * <p>
	 * Essentially, this method allows us to implement most of IRational methods
	 * directly in the interface while preserving the underlying type
	 *
	 * @param numerator
	 *            the numerator of the rational value to construct
	 * @param denominator
	 *            the denominator of the rational value to construct
	 * @return the constructed rational value
	 * @throws IllegalArgumentException
	 *             if the given denominator is 0
	 */
	IRational construct(int numerator, int denominator) throws IllegalArgumentException;// here we are tyring to create a new rational number with the given numerator and denominator so we could use it in the other methods

	/**
	 * negation of rational values
	 * <p>
	 * definition: `negate(n / d) = -n / d`
	 *
	 * @return the negation of this
	 */
	default IRational negate() {

		return construct(getNumerator() * -1, getDenominator()); // here we are trying to negate the numerator of the rational number so we could get the negation of the rational number, by negating we mean multiplying the numerator by -1. it will always

	}


	/**
	 * inversion of rational values
	 * <p>
	 * definition: `invert(n / d) = d / n`
	 *
	 * @return the inversion of this
	 * @throws IllegalStateException
	 *             if the numerator of this rational value is 0
	 */
	default IRational invert() throws IllegalStateException {
		if (getNumerator() == 0) {
			throw new IllegalStateException("Can't invert a rational number with 0");
		}
		return construct(getDenominator(), getNumerator());
	}



	/**
	 * addition of rational values
	 * <p>
	 * definition: `(n1 / d1) + (n2 / d2) = ((n1 * d2) + (n2 * d1)) / (d1 * d2)`
	 *
	 * @param that
	 *            the value to add to this
	 * @return the sum of this and that
	 * @throws IllegalArgumentException
	 *             if that is null
	 */
	default IRational add(IRational that) throws IllegalArgumentException {
		if (that == null) {
			throw new IllegalArgumentException("Can't add null to a rational number");
		}
		int newNumerator = (this.getNumerator() * that.getDenominator()) + (that.getNumerator() * this.getDenominator());
		int newDenominator = this.getDenominator() * that.getDenominator();
		return construct(newNumerator, newDenominator);
	}

	/**
	 * subtraction of rational values
	 * <p>
	 * definition: `(n1 / d1) - (n2 / d2) = ((n1 * d2) - (n2 * d1)) / (d1 * d2)`
	 *
	 * @param that
	 *            the value to subtract from this
	 * @return the difference between this and that
	 * @throws IllegalArgumentException
	 *             if that is null
	 */
	default IRational sub(IRational that) throws IllegalArgumentException {
		if (that == null) {
			throw new IllegalArgumentException("Cannot subtract null from a rational number");
		}
		int newNumerator = (this.getNumerator() * that.getDenominator()) - (that.getNumerator() * this.getDenominator());
		int newDenominator = this.getDenominator() * that.getDenominator();
		return construct(newNumerator, newDenominator);
	}

	/**
	 * multiplication of rational values
	 * <p>
	 * definition: `(n1 / d1) * (n2 / d2) = (n1 * n2) / (d1 * d2)`
	 *
	 * @param that
	 *            the value to multiply this by
	 * @return the product of this and that
	 * @throws IllegalArgumentException
	 *             if that is null
	 */
	default IRational mul(IRational that) throws IllegalArgumentException {
		if (that == null) {
			throw new IllegalArgumentException("Cannot multiply by null");
		}
		int newNumerator = this.getNumerator() * that.getNumerator();
		int newDenominator = this.getDenominator() * that.getDenominator();
		return construct(newNumerator, newDenominator);
	}

	/**
	 * division of rational values
	 * <p>
	 * definition: `(n1 / d1) / (n2 / d2) = (n1 * d2) / (d1 * n2)`
	 *
	 * @param that
	 *            the value to divide this by
	 * @return the ratio of this to that
	 * @throws IllegalArgumentException
	 *             if that is null or if the numerator of that is 0
	 */
	default IRational div(IRational that) throws IllegalArgumentException {
		if (that == null) {
			throw new IllegalArgumentException("Cannot divide by null");
		}
		if (that.getNumerator() == 0) {
			throw new IllegalArgumentException("Cannot divide by zero");
		}
		int newNumerator = this.getNumerator() * that.getDenominator(); // the purpose of this is to multiply the numerator of the first rational
		int newDenominator = this.getDenominator() * that.getNumerator(); //multiply the denominator of the first rational by the numerator of the second rational so we could get the denominator of the new rational
		return construct(newNumerator, newDenominator);
	}
}
