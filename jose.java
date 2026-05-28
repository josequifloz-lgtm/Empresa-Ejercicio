public class main{
    public static void main (String[] args){
        System.out.println();
        Empleado empleado = new Empleado("jose", 2000000);
        System.out.println(empleado.getSalario());
        System.out.println(empleado.calcularSalario());
    }
}


    class Empleado{
        public String nombre;
        private int salario;

        Empleado ( String nombre,int salario){
            this.nombre = nombre;
            this.salario = salario;
        }
    public int getSalario(){
        return this.salario;
    }
    public int calcularSalario(){
        return this.salario=this.salario*12;
    }

    }
