import javax.swing.*;

public class PerfeilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int diaFecha;
    private int mesFecha;
    private int anioFecha;
    private double altura;
    private int peso;

    public PerfeilMedico(String nombre, String apellido, String sexo, int diaFecha, int mesFecha, int anioFecha, double altura, int peso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.diaFecha = diaFecha;
        this.mesFecha = mesFecha;
        this.anioFecha = anioFecha;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getDiaFecha() {
        return diaFecha;
    }

    public void setDiaFecha(int diaFecha) {
        this.diaFecha = diaFecha;
    }

    public int getMesFecha() {
        return mesFecha;
    }

    public void setMesFecha(int mesFecha) {
        this.mesFecha = mesFecha;
    }

    public int getAnioFecha() {
        return anioFecha;
    }

    public void setAnioFecha(int anioFecha) {
        this.anioFecha = anioFecha;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public int calcularEdad(int anioAcutual,int fechaNacieminto){
        return anioAcutual-fechaNacieminto;
    }
    public int calculoFrecuenciaMaxima(int edadPaciente){
        return 220-edadPaciente;
    }
    public double calcularrango(int frecuenciaMaxima){
        double frecuenciaMin=frecuenciaMaxima*0.5;
        double frecuenciaMax=frecuenciaMaxima*0.85;
        return  frecuenciaMin;
    }
    public double calculoIndice(double altura,int peso){
        return peso/Math.pow(altura,2);
    }

    public void MOSTRAR(int edad,int frecuenciaMaxima,double rango,double masa){

        String mensaje = "NOMBRE: " + this.nombre +
                "\nAPELLIDO: " + this.apellido +
                "\nSEXO: " + this.sexo +
                "\nALTURA: " + this.altura +
                "\nPESO: " + this.peso +
                "\nEDAD: " + edad +
                "\nFRECUENCIA MÁXIMA: " + frecuenciaMaxima +
                "\n" + rango +
                "\nIMC: " + masa;
        JOptionPane.showMessageDialog(null, mensaje, "Perfil del Paciente", JOptionPane.INFORMATION_MESSAGE);



    }


}
