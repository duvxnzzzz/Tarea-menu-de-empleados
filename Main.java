import java.util.Scanner;

public class Main {
  
    public static String[] nombre = new String[100];
    public static float[] sueldo = new float[100];
    public static String[] cargo = new String[100];
    
    // Contador para ver cuantos usuarios hay
    public static int contadorEmpleados = 0;
    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;

        do {
            //menu de incio
            System.out.println("MENU PRINCIPAL DE EMPLEADOS");
            System.out.println("| 1. Crear Empleado                       |");
            System.out.println("| 2. Ver Empleado                         |");
            System.out.println("| 3. Editar Empleado                      |");
            System.out.println("| 4. Borrar Empleado                      |");
            System.out.println("| 5. Salir                                |");
            System.out.println("-------------------------------------------");
            System.out.print("Seleccione una opcion: ");
            //aqui lo que meta el usuario se guarda en esa variable
            opcion = entrada.nextInt();
            entrada.nextLine(); 
            //el switch de todas las opciones que puede coger el usuario
            switch (opcion) {
                case 1:
                    crearEmpleado();
                    break;
                case 2:
                    verEmpleados();
                    break;
                case 3:
                    editarEmpleado();
                    break;
                case 4:
                    borrarEmpleado();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("\nOpcion invalida");
            }
        } while (opcion != 5);
        
        entrada.close();
    }

    
    

    // crear empleado
    public static void crearEmpleado() {
        System.out.println("CREAR EMPLEADO");
        if (contadorEmpleados < 100) {
            System.out.println("Empleado numero " + (contadorEmpleados + 1));
            System.out.print("Escriba el nombre ");
            nombre[contadorEmpleados] = entrada.nextLine();
            System.out.print("Escriba el cargo ");
            cargo[contadorEmpleados] = entrada.nextLine();
            System.out.print("Escriba el sueldo ");
            sueldo[contadorEmpleados] = entrada.nextFloat();
            entrada.nextLine(); 

            contadorEmpleados++; // suma el contador para el que sigue 
            System.out.println("\nEl empleado ha sido creado");
        } else {
            System.out.println("se paso del limite.");
        }
    }

    // ver cuantos hay
    public static void verEmpleados() {
        System.out.println("LISTA DE EMPLEADOS");
        if (contadorEmpleados == 0) {
            System.out.println("No hay empleados registrados.");
            return;
        }
    //esa i es como en el phyton for i, se usa para enumerar los empleados
        for (int i = 0; i < contadorEmpleados; i++) {
            if (nombre[i] != null) { // Solo muestra empleados activos
                System.out.println("numero [" + i + "]");
                System.out.println("  Nombre: " + nombre[i]);
                System.out.println("  Cargo:  " + cargo[i]);
                System.out.println("  Sueldo: $" + sueldo[i]);
                System.out.println("---------------------------------------");
            }
        }
    }

    // 3. editar empleadp
    public static void editarEmpleado() {
        System.out.println("EDITAR EMPLEADO");
        if (contadorEmpleados == 0) {
            System.out.println("No hay empleados registrados para editar.");
            return;
        }

        System.out.print("Ingrese el numero del empleado a editar (0 a " + (contadorEmpleados - 1) + "): ");
        int numeroemp = entrada.nextInt();
        entrada.nextLine(); 

        if (numeroemp >= 0 && numeroemp < contadorEmpleados && nombre[numeroemp] != null) {
            System.out.println("Editando a: " + nombre[numeroemp]);
            System.out.print("Nuevo nombre: ");
            nombre[numeroemp] = entrada.nextLine();
            System.out.print("Nuevo cargo: ");
            cargo[numeroemp] = entrada.nextLine();
            System.out.print("Nuevo sueldo: ");
            sueldo[numeroemp] = entrada.nextFloat();
            entrada.nextLine(); 

            System.out.println("\nLos datos han sido actualizados");
        } else {
            System.out.println("El numero no es valido o empleado eliminado.");
        }
    }

    // 4. borrar empleado
    public static void borrarEmpleado() {
        System.out.println("BORRAR EMPLEADO");
        if (contadorEmpleados == 0) {
            System.out.println("No hay empleados registrados para borrar.");
            return;
        }

        System.out.print("Ingrese el numero del empleado a borrar (0 a " + (contadorEmpleados - 1) + "): ");
        int numeroemp = entrada.nextInt();
        entrada.nextLine(); 

        if (numeroemp >= 0 && numeroemp < contadorEmpleados && nombre[numeroemp] != null) {
            nombre[numeroemp] = null;
            cargo[numeroemp] = null;
            sueldo[numeroemp] = 0;
            System.out.println("\nEl empleado ha sido borrado");
        } else {
            System.out.println("El numero no es valido o el empleado ya fue borrado.");
        }
    }
}