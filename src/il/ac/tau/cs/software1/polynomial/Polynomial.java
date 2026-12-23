package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;
	private int degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[] {0.0};
		this.degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
		this.degree = findDegree();
	}

	private int findDegree() {
		int degree = coefficients.length - 1;
		while (degree > 0 && coefficients[degree] == 0.0) {
			degree--;
		}
		return degree;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		return n <= degree ? coefficients[n] : 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > degree) {
			double[] coefficients = new double[n + 1];
			for (int i = 0; i <= degree; i++) {
				coefficients[i] = this.coefficients[i];
			}
			this.coefficients = coefficients;
			degree = n;
		}

		this.coefficients[n] = c;

		if (n == degree && c == 0.0) {
			degree = this.findDegree();
		}

	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		Polynomial sum = new Polynomial();
		for (int i = 0; i <= Math.max(degree, polynomial.getDegree()); i++) {
			sum.setCoefficient(i, this.getCoefficient(i) + polynomial.getCoefficient(i));
		}

		return sum;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] coefficients = this.coefficients.clone();
		for (int i = 0; i <= degree; i++) {
			coefficients[i] *= a;
		}
		return new Polynomial(coefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double y = 0.0;
		for (int i = 0; i <= degree; i++) {
			y += coefficients[i] * Math.pow(x, i);
		}

		return y;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		Polynomial derivative = new Polynomial();
		for (int i = 1; i <= degree; i++) {
			derivative.setCoefficient(i - 1, coefficients[i] * i);
		}

		return derivative;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial derivative = this.getFirstDerivation();
		return derivative.computePolynomial(x) == 0.0 && 
			derivative.getFirstDerivation().computePolynomial(x) != 0.0;
	}
}
