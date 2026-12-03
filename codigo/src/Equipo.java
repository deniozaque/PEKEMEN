public class Equipo {
    private Pekemen pekemenUno, pekemenDos, pekemenTres, pekemenCuatro, pekemenCinco, pekemenSeis;

    public Equipo(Pekemen pekemenUno, Pekemen pekemenDos, Pekemen pekemenTres, Pekemen pekemenCuatro,
            Pekemen pekemenCinco, Pekemen pekemenSeis) {
        this.pekemenUno = pekemenUno;
        this.pekemenDos = pekemenDos;
        this.pekemenTres = pekemenTres;
        this.pekemenCuatro = pekemenCuatro;
        this.pekemenCinco = pekemenCinco;
        this.pekemenSeis = pekemenSeis;
    }

    // get y set
    public Pekemen getPekemenUno() {
        return pekemenUno;
    }

    public void setPekemenUno(Pekemen pekemenUno) {
        this.pekemenUno = pekemenUno;
    }

    public Pekemen getPekemenDos() {
        return pekemenDos;
    }

    public void setPekemenDos(Pekemen pekemenDos) {
        this.pekemenDos = pekemenDos;
    }

    public Pekemen getPekemenTres() {
        return pekemenTres;
    }

    public void setPekemenTres(Pekemen pekemenTres) {
        this.pekemenTres = pekemenTres;
    }

    public Pekemen getPekemenCuatro() {
        return pekemenCuatro;
    }

    public void setPekemenCuatro(Pekemen pekemenCuatro) {
        this.pekemenCuatro = pekemenCuatro;
    }

    public Pekemen getPekemenCinco() {
        return pekemenCinco;
    }

    public void setPekemenCinco(Pekemen pekemenCinco) {
        this.pekemenCinco = pekemenCinco;
    }

    public Pekemen getPekemenSeis() {
        return pekemenSeis;
    }

    public void setPekemenSeis(Pekemen pekemenSeis) {
        this.pekemenSeis = pekemenSeis;
    }
    // propio

    // to String
    @Override
    public String toString() {
        return "equipoJugador [pekemenUno=" + pekemenUno + ", pekemenDos=" + pekemenDos + ", pekemenTres=" + pekemenTres
                + ", pekemenCuatro=" + pekemenCuatro + ", pekemenCinco=" + pekemenCinco + ", pekemenSeis=" + pekemenSeis
                + "]";
    }

}