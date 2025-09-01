package biblioteca;

public class LibroxUsuarios {//Se puede llamar Prestamo
    private long codigo;
    private String date;
    private Libro libro;
    private Usuario usuario;
    public LibroxUsuarios() {}
    public LibroxUsuarios(long codigo,
                          String date,
                          Libro libro, Usuario usuario) {
        this.codigo = codigo;
        this.date = date;
        this.libro = libro;
        this.usuario = usuario;
        this.libro.prestamo.add(this);
        this.libro.setDisponible(false);
        this.usuario.prestamos.add(this);
    }

    public long getCodigo() {
        return codigo;
    }
}