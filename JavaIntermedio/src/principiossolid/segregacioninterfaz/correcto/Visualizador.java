package principiossolid.segregacioninterfaz.correcto;

interface Visualizador {
    void visualizar();
}

interface ExportadorPDF {
    void generarPDF();
}

interface ExportadorExcel {
    void generarExcel();
}

class UsuarioBasico implements Visualizador {
    public void visualizar() {
        System.out.println("Visualizando reporte");
    }
}

class UsuarioAvanzado implements Visualizador, ExportadorPDF, ExportadorExcel {
    public void visualizar() {
        System.out.println("Visualizando reporte");
    }

    public void generarPDF() {
        System.out.println("Exportando a PDF");
    }

    public void generarExcel() {
        System.out.println("Exportando a Excel");
    }
}