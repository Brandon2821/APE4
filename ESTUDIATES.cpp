#include <iostream>
using namespace std;

class Estudiante {
private:
    string cedula, nombre, apellido;
    float n1, n2, n3;

public:
    Estudiante(string c, string nom, string ape, float a, float b, float c3) {
        cedula = c;
        nombre = nom;
        apellido = ape;
        n1 = a;
        n2 = b;
        n3 = c3;
    }

    float calcularPromedio() {
        return (n1 + n2 + n3) / 3;
    }

    string estado() {
        if (calcularPromedio() >= 7)
            return "Aprobado";
        else
            return "Reprobado";
    }

    void mostrar() {
        cout << nombre << " " << apellido << endl;
        cout << "Promedio: " << calcularPromedio() << endl;
        cout << "Estado: " << estado() << endl;
    }
};

int main() {
    Estudiante e1("0101", "Juan", "Perez", 8, 9, 7);
    e1.mostrar();
    return 0;
}
