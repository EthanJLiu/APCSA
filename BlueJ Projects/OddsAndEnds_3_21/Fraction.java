
public class Fraction
{
    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator)
    {
        this.numerator = numerator;
        this.denominator = denominator;
        this.reduce(); // Hooray!  Fractions automatically reduce themselves.
    }
    
    public Fraction(int numerator) {
        this.numerator = numerator;
        this.denominator = 1;
    }
    
    public Fraction add(Fraction a) {
        int newDenominator = this.denominator * a.denominator;
        int newNumerator = this.numerator * a.denominator + a.numerator * this.denominator;
        Fraction newFrac = new Fraction(newNumerator, newDenominator);
        newFrac.reduce();
        return newFrac;
    }
    
    public Fraction divide(Fraction a) {
        Fraction newFrac =(this.multiply(a.reciprocal()));
        newFrac.reduce();
        return newFrac;
    }
    
    public Fraction reciprocal() {
        return new Fraction(this.denominator, this.numerator);
    }
    
    public Fraction multiply(Fraction a) {
        int newNum = this.numerator * a.numerator;
        int newDenom = this.denominator * a.denominator;
        Fraction newFrac = new Fraction(newNum, newDenom);
        newFrac.reduce();
        return newFrac;
    }
    
    public Fraction cubed() {
        Fraction newFrac = this.multiply(this.multiply(this));
        newFrac.reduce();
        return newFrac;
    }
    
    public String toString() {
        if(this.denominator == 1)
            return this.numerator +"";
        else
            return this.numerator + "/" + this.denominator;
    }
    
    public String mixedNumber() {
        if(this.numerator > this.denominator) {
            int coeff = this.numerator/this.denominator;
            return coeff + " " + (this.numerator - coeff*this.denominator) + "/" + this.denominator;
        } else {
            return this.toString();
        }
    }

    /**  This method automatically reduces the fraction, using
     *   a "greatest common factor" method discovered by Euclid.
     *   (How cool and historic!)
     */
    private void reduce()
    {
        int gcf = numerator;
        int temp = denominator;
        while (temp != 0) 
        {
            if (gcf > temp)
                gcf -= temp;
            else
                temp -= gcf;
        }        
        numerator /= gcf;
        denominator /= gcf;        
    }
    
    

}