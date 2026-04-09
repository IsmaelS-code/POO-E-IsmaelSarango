public class triangulo{
    public int id;
    private int numlados ;
    public int numvertices ;
    public String color;
    public double area;
    public double perimetro;
    public String tipo ;
    public double base;
    public double altura;
    public double lado1;
    public double lado2;
    public double lado3;

    // metodos
    public void calcularArea(){
        area = base * altura 
    }
    public void calcularPerietro(){
        perimetro = lado1 + lado2 + lado3
    }
    public  double calcularAngulos(){
        double angulo1 = Math.toDegrees(Math.acos((Math.pow(lado2, 2) + Math.pow(lado3, 2) - Math.pow(lado1, 2)) / (2 * lado2 * lado3)));
        double angulo2 = Math.toDegrees(Math.acos((Math.pow(lado1, 2) + Math.pow(lado3, 2) - Math.pow(lado2, 2)) / (2 * lado1 * lado3)));
        double angulo3 = 180 - (angulo1 + angulo2);
    }
    

}