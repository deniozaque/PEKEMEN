package model;
import java.io.BufferedReader;
import java.util.Arrays;
import util.Constantes;
import util.LectorConsola;

public class Equipo {
    // Atributos
    private Pekemen[] pekemens;

    // Constructor
    public Equipo() {
        this.pekemens = new Pekemen[6];
    }

    public Equipo(Pekemen inicial) {
        this.pekemens = new Pekemen[6];
        this.pekemens[0] = inicial;
    }

    // get y set
    public Pekemen getPekemen(int posicion) {
        return pekemens[posicion];
    }

    public void setPekemen(int posicion, Pekemen pekemen) {
        this.pekemens[posicion] = pekemen;
    }

    public Pekemen[] getPekemens() {
        return pekemens;
    }

    // propio
    public boolean tenerVivos() {
        for (int i = 0; i < this.pekemens.length; i++) {
            if (this.pekemens[i] != null && this.pekemens[i].estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public int siguienteRival() {
        for (int i = 0; i < this.pekemens.length; i++) {
            if (this.pekemens[i] != null && this.pekemens[i].estaVivo()) {
                return i;
            }
        }
        return -1;
    }

    public boolean hayDisponibles(int posicion) {
        for (int i = 0; i < this.pekemens.length; i++) {
            if (i != posicion && this.pekemens[i] != null && this.pekemens[i].estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public boolean hayHueco() {
        for (int i = 0; i < this.pekemens.length; i++) {
            if (this.pekemens[i] == null) {
                return true;
            }
        }
        return false;
    }

    public boolean agregarPekemen(Pekemen nuevo) {
        for (int i = 0; i < this.pekemens.length; i++) {
            if (this.pekemens[i] == null) {
                this.pekemens[i] = nuevo;
                return true;
            }
        }
        return false;
    }

    public void curarEquipo() {
        for (int i = 0; i < this.pekemens.length; i++) {
            if (this.pekemens[i] != null) {
                this.pekemens[i].restaurarVida();
            }
        }
    }

    public void mostrar() {
        System.out.printf("%n%s%s--- TU EQUIPO ---%s%n", Constantes.NEGRITA, Constantes.CIAN, Constantes.RESET);
        for (int i = 0; i < this.pekemens.length; i++) {
            if (this.pekemens[i] != null) {
                String tipo = this.pekemens[i].getTipo();
                if (this.pekemens[i].getNivel() != 5){
                    System.out.printf("  %d. %s%-10s%s | Tipo: %s%-6s%s | Vida: %-5.0f | Nivel: %-2d | Exp: %d/100%n",
                            (i + 1),
                            Constantes.NEGRITA, this.pekemens[i].getNombre(), Constantes.RESET,
                            Pekemen.colorTipo(tipo), tipo, Constantes.RESET,
                            this.pekemens[i].getVida(),
                            this.pekemens[i].getNivel(),
                            this.pekemens[i].getExperienciaTiene());
                }else if (this.pekemens[i].getNivel() == 5)
                    System.out.printf("  %d. %s%-10s%s | Tipo: %s%-6s%s | Vida: %-5.0f | Nivel: %-2d | Exp: %d/100%n",
                            (i + 1),
                            Constantes.NEGRITA, this.pekemens[i].getNombre(), Constantes.RESET,
                            Pekemen.colorTipo(tipo), tipo, Constantes.RESET,
                            this.pekemens[i].getVida(),
                            this.pekemens[i].getNivel(),
                            0);
            }
        }
        System.out.printf("%s-----------------%s%n", Constantes.CIAN, Constantes.RESET);
    }

    public void repartirExperiencia(int exp_ganada, Pekemen[] catalogo) {
        System.out.printf("%s¡Has derrotado al Pekemen salvaje! Tu equipo gana +%d EXP.%s%n", Constantes.VERDE, exp_ganada, Constantes.RESET);
        for (int i = 0; i < this.pekemens.length; i++) {
            if (this.pekemens[i] != null) {
                int nivelAnterior = this.pekemens[i].getNivel();
                this.pekemens[i].ganarExperiencia(exp_ganada);
                int num = this.pekemens[i].getNumero();

                if (nivelAnterior < 5 && this.pekemens[i].getNivel() == 5) {
                    if (num != 3 && num != 6 && num != 9 && num != 10
                            && num != 13 && num != 15 && num != 17 && num != 19) {
                        System.out.printf("%s¡ENHORABUENA! %s ha evolucionado a %s!%s%n",
                                Constantes.MORADO, this.pekemens[i].getNombre(), catalogo[num].getNombre(), Constantes.RESET);
                        this.pekemens[i] = catalogo[num].clonar();
                        this.pekemens[i].setNivel(0);
                    }
                }
            }
        }
    }

    public static Equipo elegirPekemen(Pekemen[] catalogo, BufferedReader save) throws Exception {
        boolean salir = false;
        Equipo tusPekemens = new Equipo();
        String eleccionPekemen;
        do {
            mostrarTitulo("ELIGE TU PEKEMEN INICIAL");
            System.out.printf("  %s1.%s %-10s | Tipo: %s%-6s%s | Vida: %-4.0f | Daño máx: %d%n",
                    Constantes.CIAN, Constantes.RESET, catalogo[0].getNombre(), Pekemen.colorTipo(catalogo[0].getTipo()),
                    catalogo[0].getTipo(), Constantes.RESET, catalogo[0].getVida(), catalogo[0].getDanho());
            System.out.printf("  %s2.%s %-10s | Tipo: %s%-6s%s | Vida: %-4.0f | Daño máx: %d%n",
                    Constantes.VERDE, Constantes.RESET, catalogo[3].getNombre(), Pekemen.colorTipo(catalogo[3].getTipo()),
                    catalogo[3].getTipo(), Constantes.RESET, catalogo[3].getVida(), catalogo[3].getDanho());
            System.out.printf("  %s3.%s %-10s | Tipo: %s%-6s%s | Vida: %-4.0f | Daño máx: %d%n",
                    Constantes.ROJO, Constantes.RESET, catalogo[6].getNombre(), Pekemen.colorTipo(catalogo[6].getTipo()),
                    catalogo[6].getTipo(), Constantes.RESET, catalogo[6].getVida(), catalogo[6].getDanho());
            System.out.printf("%s---------------------------------------------%s%n", Constantes.CIAN, Constantes.RESET);
            eleccionPekemen = LectorConsola.pedirTexto(
                    String.format("%sTu elección (1-3):%s ", Constantes.NEGRITA, Constantes.RESET), save);
            switch (eleccionPekemen) {
                case "1":
                    tusPekemens = new Equipo(catalogo[0].clonar());
                    salir = true;
                    break;
                case "2":
                    tusPekemens = new Equipo(catalogo[3].clonar());
                    salir = true;
                    break;
                case "3":
                    tusPekemens = new Equipo(catalogo[6].clonar());
                    salir = true;
                    break;
                default:
                    System.out.printf("%sEscoge entre el 1 y el 3.%s%n", Constantes.ROJO, Constantes.RESET);
            }
        } while (salir == false);
        System.out.printf("%s¡Has elegido a %s!%s%n", Constantes.VERDE, tusPekemens.getPekemen(0).getNombre(), Constantes.RESET);
        return tusPekemens;
    }

    public static void mostrarTitulo(String titulo) {
        System.out.printf("%n%s%s=============================================%s%n", Constantes.NEGRITA, Constantes.CIAN, Constantes.RESET);
        System.out.printf("%s%s  %s%s%n", Constantes.NEGRITA, Constantes.AMARILLO, titulo, Constantes.RESET);
        System.out.printf("%s%s=============================================%s%n", Constantes.NEGRITA, Constantes.CIAN, Constantes.RESET);
    }

    public static Equipo rival(int contadorLider, Pekemen[] catalogo, int pekemenRival) {
        Equipo resultado = new Equipo();
        if (contadorLider == 1) {
            if (pekemenRival == 1) {
                resultado.setPekemen(0, catalogo[0].clonar());
            } else if (pekemenRival == 2) {
                resultado.setPekemen(0, catalogo[3].clonar());
            } else if (pekemenRival == 3) {
                resultado.setPekemen(0, catalogo[6].clonar());
            } else {
                System.out.printf("%sError en pekemen del rival.%s%n", Constantes.ROJO, Constantes.RESET);
            }
        } else if (contadorLider == 2) {
            resultado.setPekemen(0, catalogo[13].clonar());
            resultado.setPekemen(1, catalogo[0].clonar());
            resultado.setPekemen(2, catalogo[14].clonar());
        } else if (contadorLider == 3) {
            resultado.setPekemen(0, catalogo[7].clonar());
            resultado.setPekemen(1, catalogo[15].clonar());
            resultado.setPekemen(2, catalogo[16].clonar());
        } else if (contadorLider == 4) {
            resultado.setPekemen(0, catalogo[5].clonar());
            resultado.setPekemen(1, catalogo[17].clonar());
            resultado.setPekemen(2, catalogo[18].clonar());
        } else if (contadorLider == 5) {
            resultado.setPekemen(0, catalogo[9].clonar());
            resultado.setPekemen(1, catalogo[12].clonar());
            resultado.setPekemen(2, catalogo[14].clonar());
            resultado.setPekemen(3, catalogo[16].clonar());
            resultado.setPekemen(4, catalogo[18].clonar());
            resultado.setPekemen(5, catalogo[(pekemenRival * 3 - 1)].clonar());
        }
        return resultado;
    }

    // to String
    @Override
    public String toString() {
        return "Equipo [pekemens=" + Arrays.toString(pekemens) + "]";
    }

}