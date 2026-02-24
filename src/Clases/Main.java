package Clases;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Medico paciente = new Medico("Penicilina", "Martínez López", "4728391H", "Ninguna",
                "14-9-1982", "Metfomrina", "Carlo", "Cirugía de mensico", "Masculino",
                1.82, 82);

        System.out.println(paciente);

}
}
