/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.estudiante;

/**
 *
 * @author USUARIO
 */

public class ESTUDIANTE {

    private final String cedula;

    private final String nombre;
    private final String apellido;
    private final double n1;
    private final double n2;
    private final double n3;

    // Constructor
    public ESTUDIANTE(String c, String nom, String ape, double a, double b, double c3) {

        cedula = c;
        nombre = nom;
        apellido = ape;
        n1 = a;
        n2 = b;
        n3 = c3;
    }

    // Método para calcular promedio
    public double calcularPromedio() {

        return (n1 + n2 + n3) / 3;
    }

    // Método para verificar estado
    public String estado() {

        if (calcularPromedio() >= 7) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    // Método para mostrar datos
    public void mostrar() {

        System.out.println("Cedula: " + cedula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Promedio: " + calcularPromedio());
        System.out.println("Estado: " + estado());
    }

    // Método principal
    public static void main(String[] args) {

        ESTUDIANTE e1 = new ESTUDIANTE("0101", "Juan", "Perez", 8, 9, 7);

        e1.mostrar();
    }
}