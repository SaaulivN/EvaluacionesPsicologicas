
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Coleccion {
    private ArrayList<Instrumento> instrumentos;

    public Coleccion() {
        this.instrumentos = new ArrayList<>();
    }

    public void agregarInstrumento(Instrumento instrumento) {
        instrumentos.add(instrumento);
    }

    public ArrayList<Instrumento> getInstrumentos() {
        return instrumentos;
    }

    public boolean eliminarPorClave (int clave) {
        return instrumentos.stream()
                .filter(i -> i.getClave() == clave)
                .findFirst()
                .map(i -> {
                    instrumentos.remove(i);
                    System.out.println("Instrumento eliminado con exito.");
                    return true;
                })
                .orElse(false);
    }

    public void buscarPorAutor (String autor) {
        List<Instrumento> encontrados = instrumentos.stream()
                .filter(i -> i.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron instrumentos del autor: " + autor);
        } else {
            encontrados.forEach(System.out::println);
        }
    }

    public void buscarPorTipo (Tipo tipo) {
        List<Instrumento> encontrados = instrumentos.stream()
                .filter(i -> i.getTipo() == tipo)
                .collect(Collectors.toList());
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron instrumentos del tipo: " + tipo);
        } else {
            encontrados.forEach(System.out::println);
        }
    }

    public void buscarPorFinalidad(Finalidad finalidad) {
        List<Instrumento> encontrados = instrumentos.stream()
                .filter(i -> i.getFinalidad() == finalidad)
                .collect(Collectors.toList());
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron instrumentos con finalidad: " + finalidad);
        } else {
            encontrados.forEach(System.out::println);
        }
    }

    public void buscarPorValidezYConfiabilidad(boolean validez, int minConfiabilidad) {
        List<Instrumento> encontrados = instrumentos.stream()
                .filter(i -> i.isValidado() == validez)
                .filter(i -> i.getConfiabilidad() >= minConfiabilidad)
                .collect(Collectors.toList());
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron instrumentos con validez=" + validez + " y confiabilidad>=" + minConfiabilidad);
        } else {
            encontrados.forEach(System.out::println);
        }
    }

    public void buscarPorCondicionYValidados(Tipo condicion, boolean validados) {
        List<Instrumento> encontrados = instrumentos.stream()
                .filter(i -> i.getTipo() == condicion)
                .filter(i -> i.isValidado() == validados)
                .collect(Collectors.toList());
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron instrumentos para condicion=" + condicion + " y validados=" + validados);
        } else {
            encontrados.forEach(System.out::println);
        }
    }

    public void buscarPorForma (Forma forma) {
        List<Instrumento> encontrados = instrumentos.stream()
                .filter(i -> i.getForma() == forma)
                .collect(Collectors.toList());
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron instrumentos de la forma: " + forma);
        } else {
            encontrados.forEach(System.out::println);
        }
    }

    public void mostrarValidados() {
        List<Instrumento> validados = instrumentos.stream()
                .filter(Instrumento::isValidado)
                .collect(Collectors.toList());
        if (validados.isEmpty()) {
            System.out.println("No se encontraron instrumentos validados.");
        } else {
            validados.forEach(System.out::println);
        }
    }

    public void ordenarPorClave() {
        instrumentos.sort((i1, i2) -> Integer.compare(i1.getClave(), i2.getClave()));
    }

    public void ordenarPorAutor() {
        instrumentos.sort((i1, i2) -> i1.getAutor().compareTo(i2.getAutor()));
    }


}
