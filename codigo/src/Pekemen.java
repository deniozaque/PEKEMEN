import java.util.Random;

public class Pekemen {
    // constantes
    private static final String RESET = "\u001B[0m";
    private static final String ROJO = "\u001B[31m";
    private static final String VERDE = "\u001B[32m";
    private static final String AMARILLO = "\u001B[33m";
    private static final String CIAN = "\u001B[36m";
    private static final String BLANCO = "\u001B[37m";
    private static final String FUEGO = "fuego";
    private static final String AGUA = "agua";
    private static final String PLANTA = "planta";
    private static final String NORMAL = "normal";
    private static final double CRITICO = 1.1;

    // Atributos
    private String nombre, tipo;
    private int numero, nivel, danho, experienciaTiene, experienciaDa;
    private double vida, vidaMaxima;

    // Constructor
    public Pekemen(int numero, String nombre, String tipo, double vida, int nivel, int danho, int experienciaTiene,
            int experienciaDa) {
        this.numero = numero;
        this.nombre = nombre;
        this.tipo = tipo;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.nivel = nivel;
        this.danho = danho;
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
    public Pekemen clonar() {
        Pekemen copia = new Pekemen(this.numero, this.nombre, this.tipo, this.vidaMaxima,
                this.nivel, this.danho, this.experienciaTiene, this.experienciaDa);
        copia.setVida(this.vida);
        return copia;
    }

    public static String colorTipo(String tipo) {
        if (tipo.equals(FUEGO)) {
            return ROJO;
        } else if (tipo.equals(AGUA)) {
            return CIAN;
        } else if (tipo.equals(PLANTA)) {
            return VERDE;
        } else {
            return BLANCO;
        }
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }

    public void recibirDano(double danho) {
        this.vida = Math.max(0, this.vida - danho);
    }

    public void curar() {
        this.vida += 20;
    }

    public void restaurarVida() {
        this.vida = this.vidaMaxima;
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

    public double ventajaTipo(Pekemen rival) {
        String tipo_jugador = this.getTipo();
        String tipo_rival = rival.getTipo();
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

    public double calcularDanho(double ventaja, Random ram) {
        double potencia, danho_echo;
        if (ram.nextInt(100) < 10) {
            potencia = (ram.nextDouble(this.danho) + 1) * 10;
            danho_echo = potencia * ventaja * CRITICO;
            System.out.printf("%s¡GOLPE CRÍTICO!%s%n", AMARILLO, RESET);
        } else {
            potencia = (ram.nextDouble(this.danho) + 1) * 10;
            danho_echo = potencia * ventaja;
        }
        return danho_echo;
    }

    public double atacar(Pekemen objetivo, double ventaja, Random ram) {
        double danho_echo = calcularDanho(ventaja, ram);
        objetivo.recibirDano(danho_echo);
        return danho_echo;
    }

    public void ganarExperiencia(int exp) {
        this.experienciaTiene += exp;
        if (this.experienciaTiene >= 100 && this.nivel < 5) {
            this.nivel++;
            this.experienciaTiene -= 100;
            System.out.printf("%s¡%s ha subido al nivel %d!%s%n",
                    AMARILLO, this.nombre, this.nivel, RESET);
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
