package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[]{0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		int lastNotZero = coefficients.length - 1;
		while (lastNotZero > 0 && coefficients[lastNotZero] == 0) {
			lastNotZero--;
		}
		this.coefficients = new double[lastNotZero + 1];
		for (int i=0; i<=lastNotZero;i++){
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// returns the degree of the polynomial (Question 1)
		return this.coefficients.length-1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// returns the coefficient of x^n for every n ≥ 0
		if (n < 0 || n>= this.coefficients.length){
			return 0.0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= this.coefficients.length) {
			if (c == 0) {
				return;
			}
		
			double[] newCoefficients = new double[n+1];
			for (int i=0; i<this.coefficients.length;i++){
				newCoefficients[i] = this.coefficients[i];
			}
			this.coefficients = newCoefficients;
		}
		this.coefficients[n] = c;

		int lastNotZero = this.coefficients.length - 1;
		while (lastNotZero > 0 && this.coefficients[lastNotZero] == 0) {
        lastNotZero--;
		}
		if (lastNotZero < this.coefficients.length - 1) {
			double[] newCoefficients = new double[lastNotZero + 1];
			for (int i = 0; i <= lastNotZero; i++) {
				newCoefficients[i] = this.coefficients[i];
			}
			this.coefficients = newCoefficients;
		}
    }

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// returns the sum of this polynomial and the given one
		int maxDegree = Math.max(this.getDegree(), polynomial.getDegree());
		double[] newCoefficients = new double[maxDegree + 1];
		for (int i=0; i<newCoefficients.length; i++){
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// returns this polynomial, multiplied by the number a.
		double[] newCoefficients = new double[this.coefficients.length];
		for (int i=0; i<newCoefficients.length; i++){
			newCoefficients[i] = this.coefficients[i] * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		//  returns the value of the polynomial for the given x.
		double result = 0.0;
		for (int i = 0; i<this.coefficients.length; i++){
			result += this.coefficients[i] * Math.pow(x, i);
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// returns the first derivative of this polynomial, asa new polynomial
		if (this.coefficients.length == 1){
			return new Polynomial();
		}
		double[] newCoefficients = new double[this.coefficients.length - 1];
		for (int i = 1; i<this.coefficients.length; i++){
			newCoefficients[i-1] = this.coefficients[i] * i;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// which checks whether x is an extremum point (a local minimum or a local maximum) of the polynomial
		Polynomial firstDerivative = this.getFirstDerivation();
		Polynomial secondDerivative = firstDerivative.getFirstDerivation();
		if (firstDerivative.computePolynomial(x) == 0 && secondDerivative.computePolynomial(x) != 0){
			return true;
		}
		return false;
	}
}
