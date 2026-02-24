package Clases;

public class Medico {
    private String nombre;
    private String apellidos;
    private String fecha;
    private String dni;
    private String sexo;
    private double altura;
    private int peso;
    private String alergias;
    private String medicinas;
    private String enfermedades;
    private String operaciones;

    public Medico(String alergias, String apellidos, String dni, String enfermedades, String fecha, String medicinas, String nombre, String operaciones, String sexo, double altura, int peso) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fecha = fecha;
        this.dni = dni;
        this.sexo = sexo;
        this.altura = altura;
        this.peso = peso;
        this.alergias = alergias;
        this.medicinas = medicinas;
        this.enfermedades = enfermedades;
        this.operaciones = operaciones;

    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public double getAltura() {return altura; }
    public void setAltura(double altura) {this.altura = altura; }

    public int getPeso() {return peso; }
    public void setPeso(int peso) {this.peso = peso; }

    public String getAlergias() {
        return alergias;
    }
    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getMedicinas() {
        return medicinas;
    }
    public void setMedicinas(String medicinas) {
        this.medicinas = medicinas;
    }

    public String getEnfermedades() {
        return enfermedades;
    }
    public void setEnfermedades(String enfermedades) {
        this.enfermedades = enfermedades;
    }

    public String getOperaciones() {
        return operaciones;
    }
    public void setOperaciones(String operaciones) {
        this.operaciones = operaciones;
    }

    public double imc() {
        return peso / (altura*altura);
    }

    @Override
    public String toString() {
        return "Nombre del paciente: " + nombre + " | Apellidos del paciente: " + apellidos + " | Fecha de nacimiento: "
                + fecha + " | DNI: " + dni + " | Sexo: " + sexo + " | Altura: " + altura + "m | Peso: " + peso +
                "kg | \nAlergias: " + alergias + " | Medicamentos: " + medicinas + " | Enfermedades cronicas: " + enfermedades
                + " | Operaciones quirúrgicas sometidas: " + operaciones + "\nEl IMC del paciente es: " + imc();
    }


}
