package co.unicauca.figures.domain;

/**
 * @author javiersolanop777
 */
public abstract class Figure {

    private double x1;
    private double y1;
    
    /**
     * Metodo para establecer los estados de los atributos
     * 
     * @param prmX1 El valor de x1
     * @param prmY1 El valor de y1
     */
    protected void setFigure(double prmX1, double prmY1)
    {
        x1 = prmX1;
        y1 = prmY1;
    }
    
    // Metodos 'getter' y 'setter':

    public double getX1() {
        return x1;
    }

    public void setX1(double prmX1) {
        this.x1 = prmX1;
    }

    public double getY1() {
        return y1;
    }

    public void setY1(double prmY1) {
        this.y1 = prmY1;
    }
    
    /**
     * Metodo para calcular el area de la figura especializada.
     * 
     * @return El area de la figura
     */
    public abstract double calculateArea();
    
    /**
     * Metodo para calcular el perimetro de la figura especializada.
     * 
     * @return El perimero de la figura
     */
    public abstract double calculatePerimeter();
}
