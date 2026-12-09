/*
Autor: Jorge
Fecha: 2026/27
Descripción: El juego Pekemen trata de que el jugador elige un elemento para enfrentarse a la máquina en una batalla individual o en un modo historia. Durante el combate, puedes atacar y otras opciones.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;

public class App {

    // Constantes
    public static final int NUMERO = 0;
    public static final int NOMBRE = 1;
    public static final int TIPO = 2;
    public static final int VIDA = 3;
    public static final int NIVEL = 4;
    public static final int DANHO = 5;
    public static final int EXPERIENCIA = 6;
    public static final int EXP_DA = 7;

    // funciones
    private static void mostrarInicioCombate(boolean historia, int contadorLider, Pekemen jugador, Pekemen rival,
            double ventajaJugador) {
        String tituloCombate = historia
                ? "COMBATE CONTRA LÍDER " + contadorLider + "/5"
                : "COMBATE SINGULAR";
        mostrarTitulo(tituloCombate);

        String textoVentaja = ventajaJugador > 1.0 ? Constantes.VERDE + "x1.25 (¡Ventaja!)" + Constantes.RESET
                : (ventajaJugador < 1.0 ? Constantes.ROJO + "x0.75 (Desventaja)" + Constantes.RESET
                        : Constantes.BLANCO + "x1.00 (Neutral)" + Constantes.RESET);
        System.out.printf("  Tu Pekemen : %s%s%s [%s%s%s]%n",
                Constantes.NEGRITA, jugador.getNombre(), Constantes.RESET,
                Pekemen.colorTipo(jugador.getTipo()), jugador.getTipo(), Constantes.RESET);
        System.out.printf("  Rival      : %s%s%s [%s%s%s]%n",
                Constantes.NEGRITA, rival.getNombre(), Constantes.RESET,
                Pekemen.colorTipo(rival.getTipo()), rival.getTipo(), Constantes.RESET);
        System.out.printf("  Efectividad: %s%n", textoVentaja);
    }

    private static int aplicarEstadosRival(Pekemen rival, boolean quemar, boolean envenenar, int contadorAhogar) {
        if (quemar) {
            rival.recibirDano(15);
            System.out.printf("%s%s sufre 15 de daño por quemadura.%s%n",
                    Constantes.ROJO, rival.getNombre(), Constantes.RESET);
        } else if (envenenar) {
            rival.recibirDano(25);
            System.out.printf("%s%s sufre 25 de daño por veneno.%s%n",
                    Constantes.VERDE, rival.getNombre(), Constantes.RESET);
        } else if (contadorAhogar >= 0 && contadorAhogar <= 2) {
            contadorAhogar++;
            System.out.printf("%s%s se está ahogando (turno %d/3).%s%n",
                    Constantes.CIAN, rival.getNombre(), contadorAhogar, Constantes.RESET);
        } else if (contadorAhogar == 3) {
            System.out.printf("%s¡El rival se ha ahogado!%s%n", Constantes.CIAN, Constantes.RESET);
            rival.setVida(0);
        }
        return contadorAhogar;
    }

    private static boolean turnoMaquina(Pekemen rival, Pekemen jugador, boolean pocionRival, boolean quemar,
            String eleccion, double ventajaRival, Random ram) {
        if ((rival.getVida() >= 40 && ram.nextInt(100) < 20 && pocionRival)
                || (rival.getVida() < 60 && ram.nextInt(100) < 60 && pocionRival)) {
            pocionRival = false;
            rival.curar();
            System.out.printf("%sEl rival (%s) usa una poción (+20 de vida).%s%n",
                    Constantes.AMARILLO, rival.getNombre(), Constantes.RESET);
        } else if (rival.getVida() <= 10 && ram.nextInt(100) < 90 && !eleccion.equals("5")) {
            jugador.setVida(0);
            rival.setVida(rival.getVida() / 2);
            System.out.printf("%s¡El rival (%s) ha explotado y te debilita al instante!%s%n",
                    Constantes.ROJO, rival.getNombre(), Constantes.RESET);
        } else if (!eleccion.equals("5")) {
            double danhoEcho = rival.calcularDanho(ventajaRival, ram);
            double danhoRival = quemar ? Math.max(0, danhoEcho - 10) : danhoEcho;
            jugador.recibirDano(danhoRival);
            System.out.printf("%sEl rival (%s) te ataca y causa %.2f de daño.%s%n",
                    Constantes.ROJO, rival.getNombre(), danhoRival, Constantes.RESET);
        } else {
            System.out.printf("%s¡Has bloqueado el ataque de %s!%s%n",
                    Constantes.CIAN, rival.getNombre(), Constantes.RESET);
        }
        return pocionRival;
    }

    private static int siguientePekemenJugador(Equipo tusPekemens, int posicion, BufferedReader save) throws Exception {
        int posTrasMuerte = posicion;
        while (posTrasMuerte == posicion) {
            posTrasMuerte = cambiarPekemen(tusPekemens, posicion, save);
            if (posTrasMuerte == posicion) {
                System.out.printf(
                        "%sDebes elegir un Pekemen con vida para continuar el combate.%s%n",
                        Constantes.AMARILLO, Constantes.RESET);
            }
        }
        return posTrasMuerte;
    }

    private static boolean combate(BufferedReader save, Random ram, Equipo tusPekemens, Equipo pekemensRival,
            boolean historia, int contadorLider) throws Exception {
        int posicion = 0;
        int posicionRival = 0;
        boolean pocionJugador = true;
        boolean pocionRival = true;
        int contadorAhogar = -1;
        boolean quemar = false;
        boolean envenenar = false;
        boolean perder = false;
        double danhoEcho;

        Pekemen jugador = tusPekemens.getPekemen(posicion);
        Pekemen rival = pekemensRival.getPekemen(posicionRival);
        double ventajaJugador = jugador.ventajaTipo(rival);
        double ventajaRival = rival.ventajaTipo(jugador);

        mostrarInicioCombate(historia, contadorLider, jugador, rival, ventajaJugador);

        do {
            String eleccion = ataqueJugador(jugador, rival, pocionJugador, quemar, envenenar, contadorAhogar, save);
            switch (eleccion) {
                case "1":
                    danhoEcho = jugador.atacar(rival, ventajaJugador, ram);
                    System.out.printf("%sHas atacado a %s causando %.2f de daño.%s%n",
                            Constantes.CIAN, rival.getNombre(), danhoEcho, Constantes.RESET);
                    break;
                case "2":
                    if (pocionJugador) {
                        System.out.printf("%sHas usado tu poción (+20 de vida).%s%n", Constantes.VERDE, Constantes.RESET);
                        jugador.curar();
                        pocionJugador = false;
                    } else {
                        System.out.printf("%sNo te has podido curar porque no tienes pociones.%s%n",
                                Constantes.ROJO, Constantes.RESET);
                    }
                    break;
                case "3":
                    rival.setVida(0);
                    jugador.setVida(jugador.getVida() / 2);
                    System.out.printf(
                            "%s¡Has explotado! Derribas a %s sacrificando la mitad de tu vida.%s%n",
                            Constantes.ROJO, rival.getNombre(), Constantes.RESET);
                    break;
                case "4":
                    if (ram.nextInt(100) < 40) {
                        danhoEcho = jugador.calcularDanho(ventajaJugador, ram) * 2;
                        rival.recibirDano(danhoEcho);
                        System.out.printf("%s¡Ataque fuerte acertado! Causas %.2f de daño a %s.%s%n",
                                Constantes.AMARILLO, danhoEcho, rival.getNombre(), Constantes.RESET);
                    } else {
                        System.out.printf("%s¡Ha fallado el ataque fuerte!%s%n", Constantes.ROJO, Constantes.RESET);
                    }
                    break;
                case "5":
                    System.out.printf("%sTe has protegido durante este turno.%s%n", Constantes.CIAN, Constantes.RESET);
                    break;
                case "6":
                    if (jugador.getTipo().equals(Constantes.FUEGO) && !rival.getTipo().equals(Constantes.FUEGO)) {
                        System.out.printf("%s¡Has quemado a %s!%s%n", Constantes.ROJO, rival.getNombre(), Constantes.RESET);
                        quemar = true;
                    } else if (jugador.getTipo().equals(Constantes.PLANTA) && !rival.getTipo().equals(Constantes.PLANTA)) {
                        System.out.printf("%s¡Has envenenado a %s!%s%n", Constantes.VERDE, rival.getNombre(), Constantes.RESET);
                        envenenar = true;
                    } else if (jugador.getTipo().equals(Constantes.AGUA) && !rival.getTipo().equals(Constantes.AGUA)) {
                        System.out.printf("%s¡Has comenzado a ahogar a %s!%s%n",
                                Constantes.CIAN, rival.getNombre(), Constantes.RESET);
                        contadorAhogar = 0;
                    } else {
                        System.out.printf("%sEl efecto especial no tuvo efecto sobre %s.%s%n",
                                Constantes.AMARILLO, rival.getNombre(), Constantes.RESET);
                    }
                    break;
                case "7":
                    if (!tusPekemens.hayDisponibles(posicion)) {
                        System.out.printf(
                                "%sNo tienes otros Pekemens disponibles con vida para cambiar.%s%n",
                                Constantes.ROJO, Constantes.RESET);
                    } else {
                        int nuevaPos = cambiarPekemen(tusPekemens, posicion, save);
                        if (nuevaPos != posicion) {
                            posicion = nuevaPos;
                            jugador = tusPekemens.getPekemen(posicion);
                            quemar = false;
                            envenenar = false;
                            contadorAhogar = -1;
                            ventajaJugador = jugador.ventajaTipo(rival);
                            ventajaRival = rival.ventajaTipo(jugador);
                        }
                    }
                    break;

                default:
                    System.out.printf("%sPor favor, elige una opción válida del 1 al 7.%s%n", Constantes.ROJO, Constantes.RESET);
            }

            contadorAhogar = aplicarEstadosRival(rival, quemar, envenenar, contadorAhogar);

            if (rival.estaVivo()) {
                pocionRival = turnoMaquina(rival, jugador, pocionRival, quemar, eleccion, ventajaRival, ram);
            }

            if (!jugador.estaVivo()) {
                System.out.printf("%n%s¡Tu %s ha sido derrotado!%s%n",
                        Constantes.ROJO, jugador.getNombre(), Constantes.RESET);
                if (!tusPekemens.tenerVivos()) {
                    perder = true;
                } else {
                    posicion = siguientePekemenJugador(tusPekemens, posicion, save);
                    jugador = tusPekemens.getPekemen(posicion);
                    quemar = false;
                    envenenar = false;
                    contadorAhogar = -1;
                    ventajaJugador = jugador.ventajaTipo(rival);
                    ventajaRival = rival.ventajaTipo(jugador);
                }
            } else if (!rival.estaVivo()) {
                System.out.printf("%n%s¡El %s del rival ha sido derrotado!%s%n",
                        Constantes.VERDE, rival.getNombre(), Constantes.RESET);
                if (!pekemensRival.tenerVivos()) {
                    perder = true;
                } else {
                    posicionRival = pekemensRival.siguienteRival();
                    rival = pekemensRival.getPekemen(posicionRival);
                    pocionRival = true;
                    quemar = false;
                    envenenar = false;
                    contadorAhogar = -1;
                    ventajaJugador = jugador.ventajaTipo(rival);
                    ventajaRival = rival.ventajaTipo(jugador);

                    System.out.printf("%s¡El rival envía a %s [%s%s%s]!%s%n",
                            Constantes.AMARILLO, rival.getNombre(), Pekemen.colorTipo(rival.getTipo()),
                            rival.getTipo(), Constantes.RESET + Constantes.AMARILLO, Constantes.RESET);
                }
            }
        } while (!perder);

        return tusPekemens.tenerVivos();
    }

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

    public static Pekemen[] crearCatalogo(String[][] listaPekemens) {
        Pekemen[] catalogo = new Pekemen[listaPekemens.length];
        for (int i = 0; i < listaPekemens.length; i++) {
            catalogo[i] = selecionerPekemen(listaPekemens[i]);
        }
        return catalogo;
    }

    public static void mostrarTitulo(String titulo) {
        System.out.printf("%n%s%s=============================================%s%n", Constantes.NEGRITA, Constantes.CIAN, Constantes.RESET);
        System.out.printf("%s%s  %s%s%n", Constantes.NEGRITA, Constantes.AMARILLO, titulo, Constantes.RESET);
        System.out.printf("%s%s=============================================%s%n", Constantes.NEGRITA, Constantes.CIAN, Constantes.RESET);
    }

    public static void manual(BufferedReader save) throws Exception {
        String opcion, opcionModo;

        do {
            mostrarTitulo("MANUAL DE PEKEMEN");
            System.out.printf("¿De qué quieres preguntar?%n");
            System.out.printf("  %s1.%s Modo historia%n", Constantes.CIAN, Constantes.RESET);
            System.out.printf("  %s2.%s Modo un combate%n", Constantes.CIAN, Constantes.RESET);
            System.out.printf("  %s3.%s Salir%n", Constantes.ROJO, Constantes.RESET);
            opcion = LectorConsola.pedirTexto(
                    String.format("%sElección:%s ", Constantes.NEGRITA, Constantes.RESET), save);
            switch (opcion) {
                case "1":
                    System.out.printf(
                            "%n%s[Modo historia]%s%nPrimero escoges a tu inicial entre 3. Este modo son 5 combates; entre combate y combate puedes atrapar o derrotar pekemens salvajes.%n",
                            Constantes.AMARILLO, Constantes.RESET);
                    break;
                case "2":
                    System.out.printf(
                            "%n%s[Modo un combate]%s%nPrimero escoges a tu inicial entre 3. Este modo es 1 combate rápido.%n",
                            Constantes.AMARILLO, Constantes.RESET);
                    break;
                case "3":
                    break;
                default:
                    System.out.printf("%sOpción no válida. Elige entre 1, 2 o 3.%s%n", Constantes.ROJO, Constantes.RESET);
            }
            if (opcion.equals("1") || opcion.equals("2")) {
                System.out.printf("%n¿Quieres saber más?%n");
                System.out.printf("  %s1.%s Ataques%n", Constantes.CIAN, Constantes.RESET);
                System.out.printf("  %s2.%s Combates contra salvajes%n", Constantes.CIAN, Constantes.RESET);
                System.out.printf("  %s3.%s Volver%n", Constantes.ROJO, Constantes.RESET);
                opcionModo = LectorConsola.pedirTexto(
                        String.format("%sElección:%s ", Constantes.NEGRITA, Constantes.RESET), save);
                switch (opcionModo) {
                    case "1":
                        System.out.printf("%n%s--- ATAQUES DISPONIBLES ---%s%n", Constantes.NEGRITA, Constantes.RESET);
                        System.out.printf(
                                "  %s1. Atacar:%s Ataque estándar basado en la fuerza del Pekemen y ventajas de tipo (10%% de crítico).%n",
                                Constantes.AMARILLO, Constantes.RESET);
                        System.out.printf(
                                "  %s2. Curarte:%s Restaura 20 puntos de vida usando una poción (1 disponible por combate, sin importar tu vida máxima).%n",
                                Constantes.VERDE, Constantes.RESET);
                        System.out.printf(
                                "  %s3. Explotar:%s Sacrifica la mitad de tu vida actual para debilitar instantáneamente al Pekemen rival.%n",
                                Constantes.ROJO, Constantes.RESET);
                        System.out.printf(
                                "  %s4. Atacar fuerte:%s Golpe con el doble de potencia, pero con un 60%% de probabilidad de fallar.%n",
                                Constantes.AMARILLO, Constantes.RESET);
                        System.out.printf(
                                "  %s5. Protegerte:%s Te proteges durante el turno, bloqueando el daño del rival.%n",
                                Constantes.CIAN, Constantes.RESET);
                        System.out.printf(
                                "  %s6. Efecto especial:%s Aplica un estado alterado según el tipo elemental:%n",
                                Constantes.MORADO, Constantes.RESET);
                        System.out.printf(
                                "     - %sFuego (Quemar):%s El rival pierde 15 de vida cada turno y su ataque baja 10 puntos.%n",
                                Constantes.ROJO, Constantes.RESET);
                        System.out.printf("     - %sPlanta (Envenenar):%s El rival pierde 25 de vida cada turno.%n",
                                Constantes.VERDE, Constantes.RESET);
                        System.out.printf(
                                "     - %sAgua (Ahogar):%s Contador de 3 turnos tras los cuales el rival cae derrotado.%n",
                                Constantes.CIAN, Constantes.RESET);
                        System.out.printf(
                                "  %s7. Cambiar pekemen:%s Cambia tu Pekemen activo por otro miembro con vida del equipo.%n",
                               Constantes.BLANCO, Constantes.RESET);
                        break;
                    case "2":
                        System.out.printf("%n%s--- PEKEMENS SALVAJES ---%s%n", Constantes.NEGRITA, Constantes.RESET);
                        System.out.printf(
                                "Puedes combatirlos para ganar experiencia y subir de nivel, o intentar capturarlos para tu equipo (máximo 6 Pekemens).%n");
                        break;
                    case "3":
                        break;
                    default:
                        System.out.printf("%sOpción no válida.%s%n", Constantes.ROJO, Constantes.RESET);
                }
            }
        } while (!opcion.equals("3"));
    }

    public static String preguntaHistoria(BufferedReader save) throws Exception {
        String eleccion;
        do {
            mostrarTitulo("PEKEMEN - MENÚ PRINCIPAL");
            System.out.printf("¿Qué quieres hacer?%n");
            System.out.printf("  %s1.%s Modo historia%n", Constantes.VERDE, Constantes.RESET);
            System.out.printf("  %s2.%s Combate singular%n", Constantes.CIAN, Constantes.RESET);
            System.out.printf("  %s3.%s Salir%n", Constantes.ROJO, Constantes.RESET);
            System.out.printf("  %s4.%s Manual%n", Constantes.AMARILLO, Constantes.RESET);
            System.out.printf("%s---------------------------------------------%s%n", Constantes.CIAN, Constantes.RESET);
            eleccion = LectorConsola.pedirTexto(
                    String.format("%sElección:%s ", Constantes.NEGRITA, Constantes.RESET), save);

            if (!eleccion.equals("1") && !eleccion.equals("2") && !eleccion.equals("3") && !eleccion.equals("4")) {
                System.out.printf("%sPor favor, elige un número del 1 al 4.%s%n", Constantes.ROJO, Constantes.RESET);
            }
        } while (!eleccion.equals("1") && !eleccion.equals("2") && !eleccion.equals("3") && !eleccion.equals("4"));

        return eleccion;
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

    public static String ataqueJugador(Pekemen jugador, Pekemen rival, boolean pocionJugador, boolean quemar,
            boolean envenenar, int contadorAhogar, BufferedReader save) throws Exception {
        String estadoRival = "";
        if (quemar) {
            estadoRival = String.format(" %s[QUEMADO]%s", Constantes.ROJO, Constantes.RESET);
        } else if (envenenar) {
            estadoRival = String.format(" %s[ENVENENADO]%s", Constantes.VERDE, Constantes.RESET);
        } else if (contadorAhogar >= 0 && contadorAhogar <= 3) {
            estadoRival = String.format(" %s[AHOGÁNDOSE %d/3]%s", Constantes.CIAN, contadorAhogar, Constantes.RESET);
        }

        String textoPocion = pocionJugador ? Constantes.VERDE + "(1 disp.)" + Constantes.RESET : Constantes.ROJO + "(0 disp.)" + Constantes.RESET;

        System.out.printf("%n%s---------------------------------------------%s%n", Constantes.CIAN, Constantes.RESET);
        System.out.printf("  %sTU PEKEMEN :%s %-10s [%s%s%s]%n", Constantes.NEGRITA, Constantes.RESET, jugador.getNombre(),
                Pekemen.colorTipo(jugador.getTipo()), jugador.getTipo(), Constantes.RESET);
        System.out.printf("  %sVIDA       :%s %s %.2f%n", Constantes.NEGRITA, Constantes.RESET, jugador.barraVida(),
                Math.max(0, jugador.getVida()));
        System.out.printf("  %sRIVAL      :%s %-10s [%s%s%s]%s%n", Constantes.NEGRITA, Constantes.RESET, rival.getNombre(),
                Pekemen.colorTipo(rival.getTipo()), rival.getTipo(), Constantes.RESET, estadoRival);
        System.out.printf("  %sVIDA       :%s %s %.2f%n", Constantes.NEGRITA, Constantes.RESET, rival.barraVida(),
                Math.max(0, rival.getVida()));
        System.out.printf("%s---------------------------------------------%s%n", Constantes.CIAN, Constantes.RESET);
        System.out.printf("  %s1.%s %-22s %s5.%s Protegerte%n", Constantes.AMARILLO, Constantes.RESET, "Atacar", Constantes.CIAN, Constantes.RESET);
        System.out.printf("  %s2.%s Curarte %s      %s6.%s Efecto especial%n", Constantes.VERDE, Constantes.RESET, textoPocion, Constantes.MORADO,
                Constantes.RESET);
        System.out.printf("  %s3.%s %-22s %s7.%s Cambiar pekemen%n", Constantes.ROJO, Constantes.RESET, "Explotar", Constantes.BLANCO, Constantes.RESET);
        System.out.printf("  %s4.%s Atacar fuerte%n", Constantes.AMARILLO, Constantes.RESET);
        System.out.printf("%s---------------------------------------------%s%n", Constantes.CIAN, Constantes.RESET);
        return LectorConsola.pedirTexto(
                String.format("%sElección:%s ", Constantes.NEGRITA, Constantes.RESET), save);
    }

    public static int cambiarPekemen(Equipo tusPekemens, int posicion, BufferedReader save) throws Exception {
        int contador = 0;
        Pekemen[] equipo = tusPekemens.getPekemens();

        System.out.printf("%n%s--- CAMBIAR PEKEMEN ---%s%n", Constantes.CIAN, Constantes.RESET);
        while (contador < equipo.length) {
            if (equipo[contador] != null && contador != posicion && equipo[contador].estaVivo()) {
                String tipoCand = equipo[contador].getTipo();
                String cambiar = LectorConsola.pedirSiNo(
                        String.format("¿Quieres cambiar a %s%s%s por %s%s%s [%s%s%s] (Vida: %s%.0f%s)? (si/no): ",
                                Constantes.NEGRITA, equipo[posicion].getNombre(), Constantes.RESET,
                                Constantes.NEGRITA, equipo[contador].getNombre(), Constantes.RESET,
                                Pekemen.colorTipo(tipoCand), tipoCand, Constantes.RESET,
                                Constantes.VERDE, equipo[contador].getVida(), Constantes.RESET),
                        save);

                if (cambiar.equalsIgnoreCase("si")) {
                    posicion = contador;
                    System.out.printf("%s¡Adelante %s!%s%n", Constantes.VERDE, equipo[posicion].getNombre(), Constantes.RESET);
                    contador = 99;
                }
            }
            contador++;
        }
        return posicion;
    }

    public static int salvaje(Random ram, int contadorLider) {
        contadorLider--;
        if (contadorLider == 1) {
            if (ram.nextInt(100) < 60) {
                return 9;
            } else if (ram.nextInt(100) < 60) {
                return 10;
            } else if (ram.nextInt(100) < 80) {
                return 11;
            } else {
                return 12;
            }
        } else if (contadorLider == 2) {
            if (ram.nextInt(100) < 30) {
                return 9;
            } else if (ram.nextInt(100) < 50) {
                return 13;
            } else if (ram.nextInt(100) < 30) {
                return 14;
            } else if (ram.nextInt(100) < 30) {
                return 10;
            } else if (ram.nextInt(100) < 80) {
                return 11;
            } else {
                return 12;
            }
        } else if (contadorLider == 3) {
            if (ram.nextInt(100) < 30) {
                return 9;
            } else if (ram.nextInt(100) < 10) {
                return 13;
            } else if (ram.nextInt(100) < 20) {
                return 14;
            } else if (ram.nextInt(100) < 50) {
                return 15;
            } else if (ram.nextInt(100) < 30) {
                return 16;
            } else if (ram.nextInt(100) < 20) {
                return 10;
            } else if (ram.nextInt(100) < 80) {
                return 11;
            } else {
                return 12;
            }
        } else {
            if (ram.nextInt(100) < 30) {
                return 9;
            } else if (ram.nextInt(100) < 10) {
                return 13;
            } else if (ram.nextInt(100) < 20) {
                return 14;
            } else if (ram.nextInt(100) < 20) {
                return 15;
            } else if (ram.nextInt(100) < 20) {
                return 16;
            } else if (ram.nextInt(100) < 50) {
                return 17;
            } else if (ram.nextInt(100) < 30) {
                return 18;
            } else if (ram.nextInt(100) < 30) {
                return 10;
            } else if (ram.nextInt(100) < 80) {
                return 11;
            } else {
                return 12;
            }
        }
    }

    public static void mundoAbierto(Pekemen[] catalogo, Equipo tusPekemens, int contadorLider, BufferedReader save, Random ram) throws Exception {
        int indiceSalvaje, contador;
        String equipo, eleccionSalvaje, eleccion;
        boolean lider = false;

        do {
            mostrarTitulo("MUNDO ABIERTO (SIGUIENTE LÍDER: " + contadorLider + "/5)");
            tusPekemens.mostrar();
            System.out.printf("¿Qué quieres hacer?%n");
            System.out.printf("  %s1.%s Luchar contra el líder %d%n", Constantes.ROJO, Constantes.RESET, contadorLider);
            System.out.printf("  %s2.%s Buscar pekemens salvajes%n", Constantes.VERDE, Constantes.RESET);
            eleccion = LectorConsola.pedirTexto(
                    String.format("%sElección:%s ", Constantes.NEGRITA, Constantes.RESET), save);

            switch (eleccion) {
                case "1":
                    lider = true;
                    break;

                case "2":
                    indiceSalvaje = salvaje(ram, contadorLider);
                    Pekemen salvaje = catalogo[indiceSalvaje].clonar();
                    String tipoSalvaje = salvaje.getTipo();
                    System.out.printf("%n%s¡Ha aparecido un %s%s%s [%s%s%s] (Vida: %.0f, EXP: %d)!%s%n",
                            Constantes.AMARILLO, Constantes.NEGRITA, salvaje.getNombre(), Constantes.RESET + Constantes.AMARILLO,
                            Pekemen.colorTipo(tipoSalvaje), tipoSalvaje, Constantes.RESET + Constantes.AMARILLO,
                            salvaje.getVida(), salvaje.getExperienciaDa(), Constantes.RESET);
                    System.out.printf("¿Qué quieres hacer?  %s1.%s Combatir (ganar EXP)  |  %s2.%s Capturar%n",
                            Constantes.ROJO, Constantes.RESET, Constantes.CIAN, Constantes.RESET);
                    eleccionSalvaje = LectorConsola.pedirTexto(
                            String.format("%sElección:%s ", Constantes.NEGRITA, Constantes.RESET), save);

                    switch (eleccionSalvaje) {
                        case "1":
                            tusPekemens.repartirExperiencia(salvaje.getExperienciaDa(), catalogo);
                            break;

                        case "2":
                            if (tusPekemens.hayHueco()) {
                                if (ram.nextInt(100) < 60) {
                                    tusPekemens.agregarPekemen(salvaje);
                                    System.out.printf("%s¡Le has capturado! %s se une a tu equipo.%s%n",
                                            Constantes.VERDE, salvaje.getNombre(), Constantes.RESET);
                                } else {
                                    System.out.printf("%sNo le has capturado, el %s salvaje escapó.%s%n",
                                            Constantes.ROJO, salvaje.getNombre(), Constantes.RESET);
                                }
                            } else {
                                contador = 0;
                                Pekemen[] miembros = tusPekemens.getPekemens();
                                while (contador < miembros.length) {
                                    equipo = LectorConsola.pedirSiNo(
                                            String.format(
                                                    "En la posición %d está %s%s%s (Nivel %d). ¿Le quieres cambiar? (si/no): ",
                                                    (contador + 1), Constantes.NEGRITA, miembros[contador].getNombre(),
                                                    Constantes.RESET, miembros[contador].getNivel()),
                                            save);
                                    if (equipo.equalsIgnoreCase("si")) {
                                        if (ram.nextInt(100) < 70) {
                                            System.out.printf("%s¡Le has capturado! %s reemplaza a %s.%s%n",
                                                    Constantes.VERDE, salvaje.getNombre(),
                                                    miembros[contador].getNombre(), Constantes.RESET);
                                            tusPekemens.setPekemen(contador, salvaje);
                                        } else {
                                            System.out.printf("%sNo le has capturado, el %s salvaje escapó.%s%n",
                                                    Constantes.ROJO, salvaje.getNombre(), Constantes.RESET);
                                        }
                                        contador = 99;
                                    } else {
                                        contador++;
                                    }
                                }
                            }
                            break;

                        default:
                            System.out.printf("%sElige 1 o 2.%s%n", Constantes.ROJO, Constantes.RESET);
                            break;
                    }
                    break;

                default:
                    System.out.printf("%sElige 1 o 2.%s%n", Constantes.ROJO, Constantes.RESET);
                    break;
            }
        } while (!lider);
    }

    public static void main(String[] args) throws Exception {
        // Catálogo de pekemens
        // numero, nombre, tipo, vida, nivel, daño maximo, experiencia que tiene, experiencia que da
        String[][] listaPekemens = {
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
        Pekemen[] catalogo = crearCatalogo(listaPekemens);

        // variables
        BufferedReader save = new BufferedReader(new InputStreamReader(System.in));
        Random ram = new Random();

        Equipo tusPekemens, pekemensRival;
        String modoJuego;
        int contadorLider, pekemenRival;
        boolean huir = false, historia = false;

        // bucle principal
        while (!huir) {
            do {
                modoJuego = preguntaHistoria(save);
                switch (modoJuego) {
                    case "1":
                        historia = true;
                        break;
                    case "2":
                        historia = false;
                        break;
                    case "3":
                        System.out.printf("%n%s¡Hasta pronto! Gracias por jugar a PEKEMEN.%s%n", Constantes.CIAN, Constantes.RESET);
                        huir = true;
                        break;
                    case "4":
                        manual(save);
                        break;
                }
            } while (!modoJuego.equals("1") && !modoJuego.equals("2") && !modoJuego.equals("3"));

            if (!huir) {
                contadorLider = 1;
                pekemenRival = ram.nextInt(3) + 1;

                // elección pekemen inicial y rival
                tusPekemens = elegirPekemen(catalogo, save);
                pekemensRival = rival(contadorLider, catalogo, pekemenRival);

                // Juego
                do {
                    boolean victoria = combate(save, ram, tusPekemens, pekemensRival, historia, contadorLider);

                    if (!victoria) {
                        mostrarTitulo("HAS PERDIDO EL COMBATE");
                        historia = false;
                    } else {
                        System.out.printf("%n%s%s=============================================%s%n",
                                Constantes.NEGRITA, Constantes.VERDE, Constantes.RESET);
                        System.out.printf("%s%s  ¡HAS GANADO EL COMBATE!%s%n", Constantes.NEGRITA, Constantes.VERDE, Constantes.RESET);
                        System.out.printf("%s%s=============================================%s%n",
                                Constantes.NEGRITA, Constantes.VERDE, Constantes.RESET);
                        if (historia && contadorLider == 5) {
                            System.out.printf("%s%s¡FELICIDADES! Todos los rivales han sido vencidos.%s%n",
                                    Constantes.NEGRITA, Constantes.AMARILLO, Constantes.RESET);
                            historia = false;
                        }
                        if (historia) {
                            tusPekemens.curarEquipo();
                            contadorLider++;
                            mundoAbierto(catalogo, tusPekemens, contadorLider, save, ram);
                            pekemensRival = rival(contadorLider, catalogo, pekemenRival);
                        }
                    }
                } while (historia);
            }
        }
    }
}
