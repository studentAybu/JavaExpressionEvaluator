public abstract class Expression{


    public abstract double evaluate() ;
    
    public abstract PrecedenceLevel getPrecedence(); // Yeni eklenen metod

}