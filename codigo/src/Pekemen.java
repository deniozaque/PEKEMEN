import java.util.Random;

public class Pekemen {
    private String nombre, tipo;
    private int numero, nivel, danho, experienciaTiene, experienciaDa;
    private Double vida;

    // constantes
    private static final String RESET = "\u001B[0m";
    private static final String NEGRITA = "\u001B[1m";
    private static final String ROJO = "\u001B[31m";
    private static final String VERDE = "\u001B[32m";
    private static final String AMARILLO = "\u001B[33m";
    private static final String AZUL = "\u001B[34m";
    private static final String MORADO = "\u001B[35m";
    private static final String CIAN = "\u001B[36m";
    private static final String BLANCO = "\u001B[37m";
    private static final String FUEGO = "fuego";
    private static final String AGUA = "agua";
    private static final String PLANTA = "planta";
    private static final String NORMAL = "normal";
    private static final double CRITICO = 1.1;

    // Constructor
    public Pekemen(int numero, String nombre, String tipo, Double vida, int nivel, int daño, int experienciaTiene,
            int experienciaDa) {
        this.numero = numero;
        this.nombre = nombre;
        this.tipo = tipo;
        this.vida = vida;
        this.nivel = nivel;
        this.danho = daño;
        this.experienciaTiene = experienciaTiene;
        this.experienciaDa = experienciaDa;
    }

    // get y set
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getVida() {
        return vida;
    }

    public void setVida(double vida) {
        this.vida = vida;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getDanho() {
        return danho;
    }

    public void setDanho(int daño) {
        this.danho = daño;
    }

    public int getExperienciaTiene() {
        return experienciaTiene;
    }

    public void setExperienciaTiene(int experienciaTiene) {
        this.experienciaTiene = experienciaTiene;
    }

    public int getExperienciaDa() {
        return experienciaDa;
    }

    public void setExperienciaDa(int experienciaDa) {
        this.experienciaDa = experienciaDa;
    }

    // Propio
    public boolean estaVivo() {
        return this.vida > 0;
    }

    public void recibirDano(int danho) {
        this.vida -= danho;
    }

    public void curar() {
        this.vida += 10;
    }

    public String barraVida() {
        double vida = this.getVida();
        int bloques = Math.max(0, (int) Math.ceil(vida / 10.0));
        String color = VERDE;
        if (vida <= 20) {
            color = ROJO;
        } else if (vida <= 40) {
            color = AMARILLO;
        }
        return "[" + color + "#".repeat(bloques) + RESET + "]";
    }

    public double ventajaTipo(Pekemen pekemen) {
        String tipo_jugador = this.getTipo();
        String tipo_rival = pekemen.getTipo();
        double ventaja;
        if ((tipo_jugador.equals(FUEGO) && tipo_rival.equals(PLANTA))
                || (tipo_jugador.equals(PLANTA) && tipo_rival.equals(AGUA))
                || ((tipo_jugador.equals(AGUA) && tipo_rival.equals(FUEGO)))) {
            ventaja = 1.25;
        } else if ((tipo_jugador.equals(PLANTA) && tipo_rival.equals(FUEGO))
                || (tipo_jugador.equals(FUEGO) && tipo_rival.equals(AGUA))
                || ((tipo_jugador.equals(AGUA) && tipo_rival.equals(PLANTA)))) {
            ventaja = 0.75;
        } else if (tipo_jugador.equals(tipo_rival) || tipo_jugador.equals(NORMAL) || tipo_rival.equals(NORMAL)) {
            ventaja = 1.0;
        } else {
            ventaja = 1.0;
        }
        return ventaja;
    }

    public void atacar(Pekemen pekemen, double ventaja, Random ram) {
        int fuerza_maxima = pekemen.getDanho();
        double potencia, danho_echo;
        if (ram.nextInt(100) < 10) {
            potencia = (ram.nextDouble(fuerza_maxima) + 1) * 10;
            danho_echo = potencia * ventaja * CRITICO;
            System.out.printf("%s¡GOLPE CRÍTICO!%s%n", AMARILLO, RESET);
        } else {
            potencia = (ram.nextDouble(fuerza_maxima) + 1) * 10;
            danho_echo = potencia * ventaja;
        }
        this.vida -= danho_echo;
    }

    public void ganarExperiencia(int exp) {
        this.experienciaTiene += exp;
        if (this.experienciaTiene >= 100) {
            this.nivel++;
            this.experienciaTiene = 0;
        }
    }

    // to String
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pekemen{");
        sb.append("nombre=").append(nombre);
        sb.append(", tipo=").append(tipo);
        sb.append(", numero=").append(numero);
        sb.append(", vida=").append(vida);
        sb.append(", da\u00f1o=").append(danho);
        sb.append(", experienciaTiene=").append(experienciaTiene);
        sb.append(", experienciaDa=").append(experienciaDa);
        sb.append('}');
        return sb.toString();
    }

}
