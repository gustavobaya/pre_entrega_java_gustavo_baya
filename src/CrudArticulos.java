package src;

import java.util.Scanner;
import java.util.ArrayList;

public class CrudArticulos  {


    static ArrayList<String> articulos = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);




    public static void main (String[] args){
       int opcion;


        System.out.println("\nbucle do...while(que se ejecuta al menos 1 vez):");
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
                    scanner.nextLine();

            switch (opcion) {
                case 1 -> crearArticulo();
                case 2 -> modificarArticulo();
                case 3 -> listarArticulo();
                case 4 -> listarTodos();
                case 5 -> eliminarArticulo();
                case 6 -> System.out.println("gracias por la visita");
                default -> System.out.println("opcion invalida");
            }

    }while (opcion != 6);
}

    private static void mostrarMenu() {
        System.out.println("\n========MENU DE ARTICULOS =====");
        System.out.println("1. crear articulo");
        System.out.println("2. modificar articulo");
        System.out.println("3.listar articulo por posicion");
        System.out.println("4.listar todos los articulos");
        System.out.println("5. eliminar articulo");
        System.out.println("6. Salir");
        System.out.println("Elijan una opcion : ");
    }

    public static void crearArticulo(){
        System.out.println("ingrese el nombre del articulo:");
        String nuevo = scanner.nextLine();

        if (nuevo.trim().isEmpty()){
            System.out.println("Ek nombre puede estar vacio.");
            return; // salimos del metodo si la validacion falla
        }
            articulos.add(nuevo);
            System.out.println("Artuculo agregado correctamente");
    }
        public static void modificarArticulo(){
        if (articulos.isEmpty()){
                System.out.println("no hay articulos para modificar. ");
                return;
            }

            listarTodos();
            System.out.println("ingrese la posicion a modifiar (0 a " + (articulos.size() -1) + "):");
            int pos = scanner.nextInt();
            scanner.nextLine();

            if (pos < 0 || pos >= articulos.size()){
                System.out.println("posicion invalida.");
                return;
            }
            System.out.println("ingrese el nuevo nombre: ");
            String modificado = scanner.nextLine();

            if (modificado.trim().isEmpty()){
                System.out.println("El nombre no pueude estar vacío.");
                return;
            }
            articulos.set(pos, modificado);
            System.out.println("Articulo modificado correctamente.");
        }

        public static void listarArticulo(){
        if (articulos.isEmpty()){
            System.out.println("no hay articulos cargados.");
            return;
        }
            System.out.println("ingrese la posicion a consultar(0 a " + (articulos.size() - 1) + "):");
            int pos = scanner.nextInt();
            scanner.nextLine();

            if (pos < 0 || pos >= articulos.size()){
                System.out.println("posicion invalida-");
                return;
            }
            System.out.println("Articulo en posicion " + pos + ":" + articulos.get(pos));
        }

        public static void listarTodos(){
            if (articulos.isEmpty()){
                System.out.println("no hay articulos cargados.");
                return;
            }
            System.out.println("====== LISTADO DE ARTICULOS =======");

            for ( int i = 0; i< articulos.size(); i++){
                System.out.println("Posicion" + i + ":" + articulos.get(i));
            }
        }

        public static void eliminarArticulo(){
            if (articulos.isEmpty()){
                System.out.println("no hay articulos para eliminar.");
                return;
            }
            listarTodos();
            System.out.println("ingrese la posicion del articulo a elminar (0 a " + (articulos.size() - 1) + "):");
            int pos = scanner.nextInt();
            scanner.nextLine();

            if (pos < 0 || pos >= articulos.size()){
                System.out.println("posicion invalida-");
                return;
            }

            articulos.remove(pos);
            System.out.println(" articulo eliminado");
    }
}