package util;
import model.Pekemen;

public class Listado {
    // Índices del catálogo
    private static final int NUMERO = 0;
    private static final int NOMBRE = 1;
    private static final int TIPO = 2;
    private static final int VIDA = 3;
    private static final int NIVEL = 4;
    private static final int DANHO = 5;
    private static final int EXPERIENCIA = 6;
    private static final int EXP_DA = 7;

    // Catálogo de pekemens
    // numero, nombre, tipo, vida, nivel, daño maximo, experiencia que tiene, experiencia que da
    private static final String[][] LISTA_PEKEMENS = {
            { "1", "Peplet", Constantes.AGUA, "40", "0", "2", "0", "40" },
            { "2", "Prenplet", Constantes.AGUA, "70", "0", "4", "0", "60" },
            { "3", "Enpeleen", Constantes.AGUA, "100", "0", "6", "0", "75" },

            { "4", "Terteg", Constantes.PLANTA, "40", "0", "2", "0", "40" },
            { "5", "Tercel", Constantes.PLANTA, "70", "0", "4", "0", "60" },
            { "6", "Terterra", Constantes.PLANTA, "100", "0", "6", "0", "75" },

            { "7", "Chemchemp", Constantes.FUEGO, "40", "0", "2", "0", "40" },
            { "8", "Menferme", Constantes.FUEGO, "70", "0", "4", "0", "60" },
            { "9", "Enfermet", Constantes.FUEGO, "100", "0", "6", "0", "75" },

            { "10", "Bedef", Constantes.NORMAL, "30", "0", "2", "0", "20" },

            { "11", "Shex", Constantes.NORMAL, "30", "0", "2", "0", "30" },
            { "12", "Lexe", Constantes.NORMAL, "65", "0", "4", "0", "50" },
            { "13", "Lexrrey", Constantes.NORMAL, "85", "0", "6", "0", "60" },

            { "14", "Tepexes", Constantes.AGUA, "35", "0", "3", "0", "35" },
            { "15", "Mereene", Constantes.AGUA, "70", "0", "5", "0", "50" },

            { "16", "Slegme", Constantes.FUEGO, "40", "0", "4", "0", "40" },
            { "17", "Megcerge", Constantes.FUEGO, "75", "0", "5", "0", "65" },

            { "18", "Cecnee", Constantes.PLANTA, "45", "0", "5", "0", "45" },
            { "19", "Cecterne", Constantes.PLANTA, "100", "0", "6", "0", "55" }
    };

    public static Pekemen selecionerPekemen(String[] datos) {
        int numero = Integer.parseInt(datos[NUMERO]);
        String nombre = datos[NOMBRE];
        String tipo = datos[TIPO];
        double vida = Double.parseDouble(datos[VIDA]);
        int nivel = Integer.parseInt(datos[NIVEL]);
        int danho = Integer.parseInt(datos[DANHO]);
        int experienciaTiene = Integer.parseInt(datos[EXPERIENCIA]);
        int experienciaDa = Integer.parseInt(datos[EXP_DA]);
        return new Pekemen(numero, nombre, tipo, vida, nivel, danho, experienciaTiene, experienciaDa);
    }

    public static Pekemen[] crearCatalogo() {
        Pekemen[] catalogo = new Pekemen[LISTA_PEKEMENS.length];
        for (int i = 0; i < LISTA_PEKEMENS.length; i++) {
            catalogo[i] = selecionerPekemen(LISTA_PEKEMENS[i]);
        }
        return catalogo;
    }
}
