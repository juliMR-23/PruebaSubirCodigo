import biblioteca.Autor;
import biblioteca.Libro;
import biblioteca.LibroxUsuarios;
import biblioteca.Usuario;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void lanzarMenu(){
        System.out.println("------Ingrese la opción--------");
        System.out.println("1. Ingresar autor");
        System.out.println("2. Ingresar libro");
        System.out.println("3. Ingresar usuario");
        System.out.println("4. Ingresar prestamo");
        System.out.println("5. Listar usuarios");
        System.out.println("6. Listar libros disponibles");
        System.out.println("7. Listar autores");
        System.out.println("8. Mostrar todos libros de cada autor");
        System.out.println("9.Salir");
    }
    public static void main(String[] args) {
        ArrayList<Autor> autores = new ArrayList<>();
        ArrayList<Libro> libros = new ArrayList<>();
        ArrayList<Usuario> usuarios = new ArrayList<>();
        ArrayList<LibroxUsuarios> prestamos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        System.out.println("\n=============Bienvenido a la biblioteca==============\n");

        boolean salir = false;
        while(!salir){
            lanzarMenu();
            opcion = Integer.parseInt(sc.nextLine());
            switch(opcion){
                case 1:
                    System.out.println("===============Nuevo autor===============");
                    System.out.println("Ingrese el nombre del autor: ");
                    String nombre = sc.nextLine();
                    System.out.println("Ingrese el nombre del país: ");
                    String pais = sc.nextLine();
                    Autor autor = new Autor(nombre, pais);
                    autores.add(autor);
                    break;

                case 2:
                    System.out.println("===============Nuevo libro===============");
                    System.out.println("Ingrese el codigo del autor");
                    long codigo = Long.parseLong(sc.nextLine());
                    Autor w=null;
                    for(int i=0; i<autores.size(); i++){
                        if(autores.get(i).getId()==codigo){
                            w = autores.get(i);
                            break;
                        }
                    }
                    if(w==null){
                        System.out.println("El codigo del autor no existe");
                        System.out.println("Busque bien torpe");
                        break; // usar break dentro del if en vez de usar else
                    }
                    System.out.println("Ingrese el codigo del libro");
                    long idLibro = Long.parseLong(sc.nextLine());
                    for(int i=0; i<libros.size(); i++){
                        while(idLibro == libros.get(i).getId()){
                            System.out.println("Este id ya existe, ingrese uno distinto:");
                            idLibro = Long.parseLong(sc.nextLine()); i=0;
                        }
                    }
                    System.out.println("Ingrese el nombre del libro: ");
                    String nombreLibro = sc.nextLine();
                    System.out.println("Ingrese el genero del libro: ");
                    String genero = sc.nextLine();
                    System.out.println("Ingrese el año de publicación: ");
                    int annoPublicacion = Integer.parseInt(sc.nextLine());
                    boolean disponible = true;
                    Libro z=new Libro(idLibro,nombreLibro,
                            genero,annoPublicacion,disponible,w);
                    libros.add(z);

                    break;
                case 3:
                    System.out.println("===============Nuevo usuario===============");
                    System.out.println("Ingrese el id del usuario: ");
                    long idUsuario = Long.parseLong(sc.nextLine());
                    for(int i=0; i<usuarios.size(); i++){
                        while(idUsuario == usuarios.get(i).getId()){
                            System.out.println("Este id ya existe, ingrese uno distinto: ");
                            idUsuario = Long.parseLong(sc.nextLine()); i=0;
                        }
                    }
                    System.out.println("Ingrese el nombre del usuario: ");
                    String nombreUsuario = sc.nextLine();
                    System.out.println("Ingrese el correo del usuario: ");
                    String correo = sc.nextLine();
                    System.out.println("Ingrese el telefono del usuario: ");
                    String telefono = sc.nextLine();
                    Usuario us=new Usuario(idUsuario,
                            nombreUsuario,correo,telefono);
                    usuarios.add(us);
                    break;
                case 4:
                    System.out.println("===============Nuevo préstamo===============");
                    //ToDo verificar que existan el id del libro y el id del usuario
                    System.out.println("Ingrese el id del libro: ");
                    idLibro = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese la cedula del usuario: ");
                    long idUs=Long.parseLong(sc.nextLine());
                    Libro l=null;
                    Usuario u=null;
                    for(int i=0; i<libros.size(); i++){
                        if(libros.get(i).getId()==idLibro){
                            l=libros.get(i);
                            break;
                        }
                    }
                    for(int i=0; i<usuarios.size(); i++){
                        if(usuarios.get(i).getId()==idUs){
                            u=usuarios.get(i);
                            break;
                        }
                    }
                    if(u==null || l==null){
                        System.out.println("El usuario o el libro no existen");
                        break;
                    }
                    if(!l.isDisponible()){
                        System.out.println("El libro no se encuentra disponible");
                    }
                    System.out.println("Ingrese el codigo del prestamo");
                    long idPrestamo = Long.parseLong(sc.nextLine());
                    for(int i=0; i<prestamos.size(); i++){
                        while(idPrestamo == prestamos.get(i).getCodigo()){
                            System.out.println("Este id ya existe, ingrese uno distinto: ");
                            idPrestamo = Long.parseLong(sc.nextLine()); i=0;
                        }
                    }
                    String fecha = DateTimeFormatter.ofPattern("dd/MM/yyyy").
                            format(LocalDate.now());
                    LibroxUsuarios prestamo=new LibroxUsuarios(idPrestamo,fecha,l,u);
                    prestamos.add(prestamo);
                    break;

                case 5:
                    System.out.println("===============Usuarios===============");
                    for(int i=0; i<usuarios.size(); i++){
                        System.out.println("Usuario: "+usuarios.get(i).getNombre()+
                                "\nCódigo"+usuarios.get(i).getId());
                    }
                    break;

                case 6:
                    System.out.println("=============Libros disponibles=============");
                    for(int i=0; i<libros.size(); i++){
                        if(libros.get(i).isDisponible()){
                            System.out.println(libros.get(i).getTitulo());
                            System.out.println(libros.get(i).getAutor().getNombre());
                        }
                    }
                    break;

                case 7:
                    System.out.println("===============Autores===============");
                    for(int i=0;i<autores.size();i++){
                        System.out.println("Autor: "+autores.get(i).getNombre()+
                                "\nCódigo "+autores.get(i).getId());
                    }
                    break;

                case 8:
                    System.out.println("===============Libros por autor===============");
                    for(int i=0;i<autores.size();i++){
                        System.out.println("-------"+autores.get(i).getNombre()+"-------");
                        for(int j=0;j<autores.get(i).getLibros().size();j++){
                            System.out.println("Título: "+autores.get(i).getLibros().get(j).getTitulo());
                            System.out.println("Año: "+autores.get(i).getLibros().get(j).getAnno());
                            System.out.println("Disponible: "+autores.get(i).getLibros().get(j).isDisponible()+"\n");
                        }
                    }
                    break;

                case 9:
                    salir = true;
                    System.out.println("Suerte mi perrito\nMi veci");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Opción no valida");
                    break;
            }
        }
    }
}