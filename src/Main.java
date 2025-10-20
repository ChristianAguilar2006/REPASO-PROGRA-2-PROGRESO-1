import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        int anioAcutual=2025;

        String nombre= JOptionPane.showInputDialog("INGRESE EL NOMBRE");
        String apelldio= JOptionPane.showInputDialog("INGRESE EL APELLDIO");
        String sexo= JOptionPane.showInputDialog("INGRESE EL sexo");
        int edad=(Integer.parseInt(JOptionPane.showInputDialog("INGRESE LA EDAD")));

        int dia=(Integer.parseInt(JOptionPane.showInputDialog("INGRESE dia")));

        int mes=(Integer.parseInt(JOptionPane.showInputDialog("INGRESE LA mes")));

        int anio=(Integer.parseInt(JOptionPane.showInputDialog("INGRESE LA anio")));

        double altura = (Double.parseDouble(JOptionPane.showInputDialog("INGRESE LA altura")));

        int peso=(Integer.parseInt(JOptionPane.showInputDialog("INGRESE el peso")));
        PerfeilMedico perfeilMedico=new PerfeilMedico(nombre,apelldio,sexo,dia,mes,anio,altura,peso);

        int edadPaciente=perfeilMedico.calcularEdad(anioAcutual,perfeilMedico.getAnioFecha());
        int frecuenciaMaxima=perfeilMedico.calculoFrecuenciaMaxima(edadPaciente);
        double rangoFrecuencia=perfeilMedico.calcularrango(frecuenciaMaxima);
        double masaCorporal=perfeilMedico.calculoIndice(altura,peso);

        perfeilMedico.MOSTRAR(edadPaciente,frecuenciaMaxima,rangoFrecuencia,masaCorporal);




    }
}