public class Polynomial {
    private double[] coefficients;
    public Polynomial(){
        this.coefficients = new double[]{0.0};
    }
    public Polynomial(double[] coefficients){
        this.coefficients = new double[coefficients.length];
        for(int i = 0; i < coefficients.length; i++){
            this.coefficients[i] = coefficients[i];
        }
    }
    public Polynomial add(Polynomial other){
        int maxLength = Math.max(this.coefficients.length, other.coefficients.length);
        double[] resultCoeff = new double[maxLength];
        for(int i = 0; i < maxLength; i++){
            double a;
            double b;
            if (i < this.coefficients.length){
                a = this.coefficients[i];
            }
            else{
                a = 0.0;
            }
            if (i < other.coefficients.length){
                b = other.coefficients[i];
            }
            else{
                b = 0.0;
            }
            resultCoeff[i] = a + b;
        }
        return new Polynomial(resultCoeff);
    }
    public double evaluate(double x){
        double result = 0.0;
        for(int i = 0; i < this.coefficients.length; i++){
            result += this.coefficients[i] * Math.pow(x, i);
        }
        return result;
    }
    public boolean hasRoot(double root){
        return this.evaluate(root) == 0.0;
    }
}