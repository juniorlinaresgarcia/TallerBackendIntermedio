package principiossolid.segregacioninterfaz.incorrecto;

class UsuarioBasico implements Reporte {
    public void generarPDF() { /* innecesario */ }
    public void generarExcel() { /* innecesario */ }
    public void visualizar() {
        System.out.println("Visualizando reporte");
    }
}