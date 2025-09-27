import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
public class Polynomial {
    double[] coefficients;
    int[] exponents;
    public Polynomial(){
        this.coefficients = new double[]{0.0};
        this.exponents = new int[]{0};
    }
    public Polynomial(double[] coefficients, int[] exponents){
        this.coefficients = new double[coefficients.length];
        this.exponents = new int[exponents.length];
        for(int i = 0; i < coefficients.length; i++){
            this.coefficients[i] = coefficients[i];
        }
        for(int j = 0; j < exponents.length; j++){
            this.exponents[j] = exponents[j];
        }
    }
    public Polynomial(File file){
        try{
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            br.close();
            if (line == null || line.trim().isEmpty()) {
                this.coefficients = new double[]{0.0};
                this.exponents = new int[]{0};
                return;
            }
            line = line.replace("-", "+-");
            String[] terms = line.split("\\+");
            int count = 0;
            for(String term : terms){
                if(term != null || !term.trim().isEmpty()){
                    count++;
                }
            }
            this.coefficients = new double[count];
            this.exponents = new int[count];
            int index = 0;
            for(String term : terms) {
                if (term.isEmpty()) {
                    continue;
                }
                double coeff;
                int exponent;
                if (term.contains("x")) {
                    int pos = term.indexOf("x");
                    String coeffstr = term.substring(0, pos);
                    String exponentstr = term.substring(pos + 1);
                    if (coeffstr.equals("") || coeffstr.equals("+")) {
                        coeff = 1.0;
                    } else if (coeffstr.equals("-")) {
                        coeff = -1.0;
                    } else {
                        coeff = Double.parseDouble(coeffstr);
                    }
                    if (exponentstr.equals("")) {
                        exponent = 1;
                    }
                    else{
                        exponent = Integer.parseInt(exponentstr);
                    }
                } else {
                    coeff = Double.parseDouble(term);
                    exponent = 0;
                }
                this.coefficients[index] = coeff;
                this.exponents[index] = exponent;
                index++;
            }
        } catch (java.lang.Exception e) {
            System.err.println(e.getMessage());
            this.coefficients = new double[]{0.0};
            this.exponents = new int[]{0};
        }
    }
    public Polynomial add(Polynomial other){
        int i = 0; int j = 0; int k = 0;
        int maxLength = this.coefficients.length + other.coefficients.length;
        double[] Coeff = new double[maxLength];
        int[] Exponent = new int[maxLength];
        while(i < this.coefficients.length && j < other.coefficients.length){
            if (this.exponents[i] == other.exponents[j]){
                double sum = this.coefficients[i] + other.coefficients[j];
                if(sum != 0){
                    Coeff[k] = sum;
                    Exponent[k] = this.exponents[i];
                    k++;
                }
                i++;
                j++;
            }
            else if(this.exponents[i] < other.exponents[j]){
                Coeff[k] = this.coefficients[i];
                Exponent[k] = this.exponents[i];
                i++;
                k++;
            }
            else{
                Coeff[k] = other.coefficients[j];
                Exponent[k] = other.exponents[j];
                k++;
                j++;
            }
        }
        while(i < this.coefficients.length){
            Coeff[k] = this.coefficients[i];
            Exponent[k] = this.exponents[i];
            i++;
            k++;
        }
        while(j < other.coefficients.length){
            Coeff[k] = other.coefficients[j];
            Exponent[k] = other.exponents[j];
            k++;
            j++;
        }
        double[] resultCoeff = new double[k];
        int[] resultExponent = new int[k];
        for (int id = 0; id < k; id++){
            resultCoeff[id] = Coeff[id];
            resultExponent[id] = Exponent[id];
        }
        return new Polynomial(resultCoeff, resultExponent);
    }
    public double evaluate(double x){
        double result = 0.0;
        for(int i = 0; i < this.coefficients.length; i++){
            result += this.coefficients[i] * Math.pow(x, this.exponents[i]);
        }
        return result;
    }
    public boolean hasRoot(double root){
        return evaluate(root) == 0.0;
    }
    public Polynomial multiply(Polynomial other){
        Polynomial result = new Polynomial();
        for(int i = 0; i < this.coefficients.length; i++){
            double a = this.coefficients[i];
            int b = this.exponents[i];
            double[] resultCoeff = new double[other.coefficients.length];
            int[] resultExponent = new int[other.exponents.length];
            for(int j = 0; j < other.coefficients.length; j++){
                resultCoeff[j] = a * other.coefficients[j];
                resultExponent[j] = b + other.exponents[j];
            }
            Polynomial multi = new Polynomial(resultCoeff, resultExponent);
            result = result.add(multi);
        }
        return result;
    }
    public void saveToFile(String filename){
        try{
            String polyString = "";
            for(int i = 0; i < this.coefficients.length; i++){
                double coeff = this.coefficients[i];
                int exponent = this.exponents[i];
                if(coeff == 0.0){
                    continue;
                }
                if(i>0 && coeff >0){
                    polyString += "+";
                }
                if(exponent == 0){
                    polyString += (int)coeff;
                }
                else{
                    if (coeff == 1){
                        polyString += "x";
                    }
                    else if (coeff == -1){
                        polyString += "-x";
                    }
                    else{
                        polyString += (int)coeff + "x";
                    }
                    polyString += exponent;
                }
            }
            FileWriter fw = new FileWriter(filename);
            fw.write(polyString);
            fw.close();
            System.out.println("Successfully wrote to the file " + filename);
        }
        catch(java.lang.Exception e){
            System.err.println(e.getMessage());
        }
    }
}