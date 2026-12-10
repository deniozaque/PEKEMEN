package model;
import java.util.Arrays;
import util.Constantes;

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
                System.out.printf("  %d. %s%-10s%s | Tipo: %s%-6s%s | Vida: %-5.0f | Nivel: %-2d | Exp: %d/100%n",
                        (i + 1),
                        Constantes.NEGRITA, this.pekemens[i].getNombre(), Constantes.RESET,
                        Pekemen.colorTipo(tipo), tipo, Constantes.RESET,
                        this.pekemens[i].getVida(),
                        this.pekemens[i].getNivel(),
                        this.pekemens[i].getExperienciaTiene());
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

    // to String
    @Override
    public String toString() {
        return "Equipo [pekemens=" + Arrays.toString(pekemens) + "]";
    }

}