package com.arnoldnorabuena;

/**
 * Hello world!
 */
public class App {
    // Método nativo (no implementado en Java)
    public native void saludar();

    // Cargar la librería nativa
    static {
        try {
            // Extraer el recurso desde el JAR
            String dllName = "natives/app.dll";
            try (var input = App.class.getClassLoader().getResourceAsStream(dllName)) {
                if (input == null) {
                    throw new RuntimeException("No se encontró el recurso: " + dllName);
                }

                // Crear archivo temporal
                java.io.File temp = java.io.File.createTempFile("app", ".dll");
                temp.deleteOnExit();

                try (var out = new java.io.FileOutputStream(temp)) {
                    input.transferTo(out);
                }

                // Cargar la DLL desde el archivo temporal
                System.load(temp.getAbsolutePath());

            }
        } catch (Exception e) {
            throw new RuntimeException("No se pudo cargar la librería nativa", e);
        }

//        System.loadLibrary("app"); // sin "lib" ni extensión
    }

    public static void main(String[] args) {
        new App().saludar();
    }
}
