/*
Autor: Jorge
Fecha: 2026/27
Descripción: El juego Pekemen trata de que el jugador elige un elemento para enfrentarse a la máquina en una batalla individual o en un modo historia. Durante el combate, puedes atacar y otras opciones.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;

public class App {
    static BufferedReader save = new BufferedReader(new InputStreamReader(System.in));
    static Random ram = new Random();

    // Constantes
    public static final String FUEGO = "fuego";
    public static final String AGUA = "agua";
    public static final String PLANTA = "planta";
    public static final String NORMAL = "normal";

    public static final int NUMERO = 0;
    public static final int NOMBRE = 1;
    public static final int TIPO = 2;
    public static final int VIDA = 3;
    public static final int NIVEL = 4;
    public static final int DANHO = 5;
    public static final int EXPERIENCIA = 6;
    public static final int EXP_DA = 7;

    // Colores ANSI
    public static final String RESET = "\u001B[0m";
    public static final String NEGRITA = "\u001B[1m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MORADO = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";

    // funciones
    public static Pekemen selecionerPekemen(String[] pekemens) {
        int numero = Integer.parseInt(pekemens[NUMERO]);
        String nombre = pekemens[NOMBRE];
        String tipo = pekemens[TIPO];
        double vida = Double.parseDouble(pekemens[VIDA]);
        int nivel = Integer.parseInt(pekemens[NIVEL]);
        int daño = Integer.parseInt(pekemens[DANHO]);
        int experienciaTiene = Integer.parseInt(pekemens[EXPERIENCIA]);
        int experienciaDa = Integer.parseInt(pekemens[EXP_DA]);
        Pekemen pekenen = new Pekemen(numero, nombre, tipo, vida, nivel, daño, experienciaTiene, experienciaDa);
        return pekenen;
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

    public static void mostrarTitulo(String titulo) {
        System.out.printf("%n%s%s=============================================%s%n", NEGRITA, CIAN, RESET);
        System.out.printf("%s%s  %s%s%n", NEGRITA, AMARILLO, titulo, RESET);
        System.out.printf("%s%s=============================================%s%n", NEGRITA, CIAN, RESET);
    }

    public static void manual() throws Exception {
        String opcion, opcion_modo;

        do {
            mostrarTitulo("MANUAL DE PEKEMEN");
            System.out.printf("¿De qué quieres preguntar?%n");
            System.out.printf("  %s1.%s Modo historia%n", CIAN, RESET);
            System.out.printf("  %s2.%s Modo un combate%n", CIAN, RESET);
            System.out.printf("  %s3.%s Salir%n", ROJO, RESET);
            System.out.printf("%sElección:%s ", NEGRITA, RESET);
            opcion = save.readLine();
            switch (opcion) {
                case "1":
                    System.out.printf(
                            "%n%s[Modo historia]%s%nPrimero escoges a tu inicial entre 3. Este modo son 5 combates; entre combate y combate puedes atrapar o derrotar pekemens salvajes.%n",
                            AMARILLO, RESET);
                    break;
                case "2":
                    System.out.printf(
                            "%n%s[Modo un combate]%s%nPrimero escoges a tu inicial entre 3. Este modo es 1 combate rápido.%n",
                            AMARILLO, RESET);
                    break;
                case "3":
                    break;
                default:
                    System.out.printf("%sOpción no válida. Elige entre 1, 2 o 3.%s%n", ROJO, RESET);
            }
            if (opcion.equals("1") || opcion.equals("2")) {
                System.out.printf("%n¿Quieres saber más?%n");
                System.out.printf("  %s1.%s Ataques%n", CIAN, RESET);
                System.out.printf("  %s2.%s Combates contra salvajes%n", CIAN, RESET);
                System.out.printf("  %s3.%s Volver%n", ROJO, RESET);
                System.out.printf("%sElección:%s ", NEGRITA, RESET);
                opcion_modo = save.readLine();
                switch (opcion_modo) {
                    case "1":
                        System.out.printf("%n%s--- ATAQUES DISPONIBLES ---%s%n", NEGRITA, RESET);
                        System.out.printf(
                                "  %s1. Atacar:%s Ataque estándar basado en la fuerza del Pekemen y ventajas de tipo (10%% de crítico).%n",
                                AMARILLO, RESET);
                        System.out.printf(
                                "  %s2. Curarte:%s Restaura 20 puntos de vida usando una poción (1 disponible por combate, sin importar tu vida máxima).%n",
                                VERDE, RESET);
                        System.out.printf(
                                "  %s3. Explotar:%s Sacrifica la mitad de tu vida actual para debilitar instantáneamente al Pekemen rival.%n",
                                ROJO, RESET);
                        System.out.printf(
                                "  %s4. Atacar fuerte:%s Golpe con el doble de potencia, pero con un 60%% de probabilidad de fallar.%n",
                                AMARILLO, RESET);
                        System.out.printf(
                                "  %s5. Protegerte:%s Te proteges durante el turno, bloqueando el daño del rival.%n",
                                CIAN, RESET);
                        System.out.printf(
                                "  %s6. Efecto especial:%s Aplica un estado alterado según el tipo elemental:%n",
                                MORADO, RESET);
                        System.out.printf(
                                "     - %sFuego (Quemar):%s El rival pierde 15 de vida cada turno y su ataque baja 10 puntos.%n",
                                ROJO, RESET);
                        System.out.printf("     - %sPlanta (Envenenar):%s El rival pierde 25 de vida cada turno.%n",
                                VERDE, RESET);
                        System.out.printf(
                                "     - %sAgua (Ahogar):%s Contador de 3 turnos tras los cuales el rival cae derrotado.%n",
                                CIAN, RESET);
                        System.out.printf(
                                "  %s7. Cambiar pekemen:%s Cambia tu Pekemen activo por otro miembro con vida del equipo.%n",
                                BLANCO, RESET);
                        break;
                    case "2":
                        System.out.printf("%n%s--- PEKEMENS SALVAJES ---%s%n", NEGRITA, RESET);
                        System.out.printf(
                                "Puedes combatirlos para ganar experiencia y subir de nivel, o intentar capturarlos para tu equipo (máximo 6 Pekemens).%n");
                        break;
                    case "3":
                        break;
                    default:
                        System.out.printf("%sOpción no válida.%s%n", ROJO, RESET);
                }
            }
        } while (!opcion.equals("3"));
    }

    public static String preguntaHistoria() throws Exception {
        String eleccion;
        do {
            mostrarTitulo("PEKEMEN - MENÚ PRINCIPAL");
            System.out.printf("¿Qué quieres hacer?%n");
            System.out.printf("  %s1.%s Modo historia%n", VERDE, RESET);
            System.out.printf("  %s2.%s Combate singular%n", CIAN, RESET);
            System.out.printf("  %s3.%s Salir%n", ROJO, RESET);
            System.out.printf("  %s4.%s Manual%n", AMARILLO, RESET);
            System.out.printf("%s---------------------------------------------%s%n", CIAN, RESET);
            System.out.printf("%sElección:%s ", NEGRITA, RESET);
            eleccion = save.readLine();

            if (!eleccion.equals("1") && !eleccion.equals("2") && !eleccion.equals("3") && !eleccion.equals("4")) {
                System.out.printf("%sPor favor, elige un número del 1 al 4.%s%n", ROJO, RESET);
            }
        } while (!eleccion.equals("1") && !eleccion.equals("2") && !eleccion.equals("3") && !eleccion.equals("4"));

        return eleccion;
    }

    public static String[][] elegirPekemen(String[][] pekemens) throws Exception {
        boolean salir = false;
        String[][] tus_pekemens;
        String eleccion_pekemen;
        do {
            tus_pekemens = new String[6][8];
            mostrarTitulo("ELIGE TU PEKEMEN INICIAL");
            System.out.printf("  %s1.%s %-10s | Tipo: %s%-6s%s | Vida: %-3s | Daño máx: %s%n",
                    CIAN, RESET, pekemens[0][NOMBRE], colorTipo(pekemens[0][TIPO]), pekemens[0][TIPO], RESET,
                    pekemens[0][VIDA], pekemens[0][DANHO]);
            System.out.printf("  %s2.%s %-10s | Tipo: %s%-6s%s | Vida: %-3s | Daño máx: %s%n",
                    VERDE, RESET, pekemens[3][NOMBRE], colorTipo(pekemens[3][TIPO]), pekemens[3][TIPO], RESET,
                    pekemens[3][VIDA], pekemens[3][DANHO]);
            System.out.printf("  %s3.%s %-10s | Tipo: %s%-6s%s | Vida: %-3s | Daño máx: %s%n",
                    ROJO, RESET, pekemens[6][NOMBRE], colorTipo(pekemens[6][TIPO]), pekemens[6][TIPO], RESET,
                    pekemens[6][VIDA], pekemens[6][DANHO]);
            System.out.printf("%s---------------------------------------------%s%n", CIAN, RESET);
            System.out.printf("%sTu elección (1-3):%s ", NEGRITA, RESET);
            eleccion_pekemen = save.readLine();
            switch (eleccion_pekemen) {
                case "1":
                    tus_pekemens[0] = pekemens[0].clone();
                    salir = true;
                    break;
                case "2":
                    tus_pekemens[0] = pekemens[3].clone();
                    salir = true;
                    break;
                case "3":
                    tus_pekemens[0] = pekemens[6].clone();
                    salir = true;
                    break;
                default:
                    System.out.printf("%sEscoge entre el 1 y el 3.%s%n", ROJO, RESET);
            }
        } while (salir == false);
        System.out.printf("%s¡Has elegido a %s!%s%n", VERDE, tus_pekemens[0][NOMBRE], RESET);
        return tus_pekemens;
    }

    public static String[][] rival(int contador_lider, String pekemens[][], int pekemen_rival) {
        String[][] resultado = new String[8][8];
        if (pekemen_rival == 0) {
            pekemen_rival = ram.nextInt(3) + 1;
        }
        if (contador_lider == 1) {
            contador_lider = 2;
            if (pekemen_rival == 1) {
                resultado[0] = pekemens[0].clone();
            } else if (pekemen_rival == 2) {
                resultado[0] = pekemens[3].clone();
            } else if (pekemen_rival == 3) {
                resultado[0] = pekemens[6].clone();
            } else {
                System.out.printf("%sError en pekemen del rival.%s%n", ROJO, RESET);
            }
        } else if (contador_lider == 2) {
            contador_lider = 3;
            resultado[0] = pekemens[13].clone();
            resultado[1] = pekemens[0].clone();
            resultado[2] = pekemens[14].clone();
        } else if (contador_lider == 3) {
            contador_lider = 4;
            resultado[0] = pekemens[7].clone();
            resultado[1] = pekemens[15].clone();
            resultado[2] = pekemens[16].clone();
        } else if (contador_lider == 4) {
            contador_lider = 5;
            resultado[0] = pekemens[5].clone();
            resultado[1] = pekemens[17].clone();
            resultado[2] = pekemens[18].clone();
        } else if (contador_lider == 5) {
            contador_lider = 6;
            resultado[0] = pekemens[9].clone();
            resultado[1] = pekemens[12].clone();
            resultado[2] = pekemens[14].clone();
            resultado[3] = pekemens[16].clone();
            resultado[4] = pekemens[18].clone();
            resultado[5] = pekemens[(pekemen_rival * 3 - 1)].clone();
        }
        resultado[7][0] = "" + contador_lider;
        resultado[7][1] = "" + pekemen_rival;
        return resultado;
    }

    public static double ventajaTipos(String tipo_jugador, String tipo_rival) {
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

    public static String barraVida(double vida) {
        int bloques = Math.max(0, (int) Math.ceil(vida / 10.0));
        String color = VERDE;
        if (vida <= 20) {
            color = ROJO;
        } else if (vida <= 40) {
            color = AMARILLO;
        }
        return "[" + color + "#".repeat(bloques) + RESET + "]";
    }

    public static void mostrarEquipo(String[][] tus_pekemens) {
        System.out.printf("%n%s%s--- TU EQUIPO ---%s%n", NEGRITA, CIAN, RESET);
        for (int i = 0; i < tus_pekemens.length; i++) {
            if (tus_pekemens[i] != null && tus_pekemens[i][NOMBRE] != null) {
                String tipo = tus_pekemens[i][TIPO];
                System.out.printf("  %d. %s%-10s%s | Tipo: %s%-6s%s | Vida: %-4s | Nivel: %-2s | Exp: %s/100%n",
                        (i + 1),
                        NEGRITA, tus_pekemens[i][NOMBRE], RESET,
                        colorTipo(tipo), tipo, RESET,
                        tus_pekemens[i][VIDA],
                        tus_pekemens[i][NIVEL],
                        tus_pekemens[i][EXPERIENCIA]);
            }
        }
        System.out.printf("%s-----------------%s%n", CIAN, RESET);
    }

    public static String ataqueJugador(String nombre_jugador, String tipo_jugador, double vida_jugador,
            String nombre_rival, String tipo_rival, double vida_rival, boolean pocion_jugador, boolean quemar,
            boolean envenenar, int contador_ahogar) throws Exception {
        String estado_rival = "";
        if (quemar) {
            estado_rival = String.format(" %s[QUEMADO]%s", ROJO, RESET);
        } else if (envenenar) {
            estado_rival = String.format(" %s[ENVENENADO]%s", VERDE, RESET);
        } else if (contador_ahogar >= 0 && contador_ahogar <= 3) {
            estado_rival = String.format(" %s[AHOGÁNDOSE %d/3]%s", CIAN, contador_ahogar, RESET);
        }

        String texto_pocion = pocion_jugador ? VERDE + "(1 disp.)" + RESET : ROJO + "(0 disp.)" + RESET;

        System.out.printf("%n%s---------------------------------------------%s%n", CIAN, RESET);
        System.out.printf("  %sTU PEKEMEN :%s %-10s [%s%s%s]%n", NEGRITA, RESET, nombre_jugador,
                colorTipo(tipo_jugador), tipo_jugador, RESET);
        System.out.printf("  %sVIDA       :%s %s %.2f%n", NEGRITA, RESET, barraVida(vida_jugador),
                Math.max(0, vida_jugador));
        System.out.printf("  %sRIVAL      :%s %-10s [%s%s%s]%s%n", NEGRITA, RESET, nombre_rival, colorTipo(tipo_rival),
                tipo_rival, RESET, estado_rival);
        System.out.printf("  %sVIDA       :%s %s %.2f%n", NEGRITA, RESET, barraVida(vida_rival),
                Math.max(0, vida_rival));
        System.out.printf("%s---------------------------------------------%s%n", CIAN, RESET);
        System.out.printf("  %s1.%s %-22s %s5.%s Protegerte%n", AMARILLO, RESET, "Atacar", CIAN, RESET);
        System.out.printf("  %s2.%s Curarte %s      %s6.%s Efecto especial%n", VERDE, RESET, texto_pocion, MORADO,
                RESET);
        System.out.printf("  %s3.%s %-22s %s7.%s Cambiar pekemen%n", ROJO, RESET, "Explotar", BLANCO, RESET);
        System.out.printf("  %s4.%s Atacar fuerte%n", AMARILLO, RESET);
        System.out.printf("%s---------------------------------------------%s%n", CIAN, RESET);
        System.out.printf("%sElección:%s ", NEGRITA, RESET);
        String eleccion = save.readLine();
        return eleccion;
    }

    public static double danho(int fuerza_maxima, double ventaja, double CRITICO) {
        double potencia, danho_echo;
        if (ram.nextInt(100) < 10) {
            potencia = (ram.nextDouble(fuerza_maxima) + 1) * 10;
            danho_echo = potencia * ventaja * CRITICO;
            System.out.printf("%s¡GOLPE CRÍTICO!%s%n", AMARILLO, RESET);
        } else {
            potencia = (ram.nextDouble(fuerza_maxima) + 1) * 10;
            danho_echo = potencia * ventaja;
        }
        return danho_echo;
    }

    public static boolean comprobarEquipo(String[][] equipo) {
        int contador = 0;
        while (contador < equipo.length) {
            if (equipo[contador] != null && equipo[contador][NOMBRE] != null && equipo[contador][VIDA] != null) {
                if (Double.parseDouble(equipo[contador][VIDA]) > 0) {
                    return true;
                }
            }
            contador++;
        }
        return false;
    }

    public static int siguienteRival(String[][] pekemens_rival) {
        int contador = 0;
        while (contador < pekemens_rival.length) {
            if (pekemens_rival[contador] != null && pekemens_rival[contador][NOMBRE] != null
                    && pekemens_rival[contador][VIDA] != null) {
                if (Double.parseDouble(pekemens_rival[contador][VIDA]) > 0) {
                    return contador;
                }
            }
            contador++;
        }
        return -1;
    }

    public static boolean disponibles(String[][] tus_pekemens, int posicion) {
        int contador = 0;
        while (contador < tus_pekemens.length) {
            if (tus_pekemens[contador] != null && tus_pekemens[contador][NOMBRE] != null && contador != posicion
                    && Double.parseDouble(tus_pekemens[contador][VIDA]) > 0) {
                return true;
            }
            contador++;
        }
        return false;
    }

    public static String[] cambiarPekemen(String tus_pekemens[][], int posicion, boolean cambio, boolean quemar,
            boolean envenenar, int contador_ahogar, BufferedReader save, String tipo_jugador, String tipo_rival,
            double vida_jugador, int fuerza_maxima_jugador) throws Exception {
        int contador = 0;

        System.out.printf("%n%s--- CAMBIAR PEKEMEN ---%s%n", CIAN, RESET);
        while (contador < tus_pekemens.length) {
            if (tus_pekemens[contador] != null && tus_pekemens[contador][NOMBRE] != null && contador != posicion
                    && Double.parseDouble(tus_pekemens[contador][VIDA]) > 0) {

                String tipo_cand = tus_pekemens[contador][TIPO];
                System.out.printf("¿Quieres cambiar a %s%s%s por %s%s%s [%s%s%s] (Vida: %s%s%s)? (si/no): ",
                        NEGRITA, tus_pekemens[posicion][NOMBRE], RESET,
                        NEGRITA, tus_pekemens[contador][NOMBRE], RESET,
                        colorTipo(tipo_cand), tipo_cand, RESET,
                        VERDE, tus_pekemens[contador][VIDA], RESET);
                String cambiar = save.readLine();

                if (cambiar.equalsIgnoreCase("si")) {
                    tus_pekemens[posicion][VIDA] = String.valueOf((int) Math.max(0, vida_jugador));
                    posicion = contador;
                    tipo_jugador = tus_pekemens[posicion][TIPO];
                    vida_jugador = Double.parseDouble(tus_pekemens[posicion][VIDA]);
                    fuerza_maxima_jugador = Integer.parseInt(tus_pekemens[posicion][DANHO]);
                    quemar = false;
                    envenenar = false;
                    contador_ahogar = 9;
                    ventajaTipos(tipo_jugador, tipo_rival);

                    System.out.printf("%s¡Adelante %s!%s%n", VERDE, tus_pekemens[posicion][NOMBRE], RESET);
                    cambio = true;
                    contador = 99;
                }
            }
            contador++;
        }

        return new String[] {
                ("" + cambio),
                ("" + posicion),
                ("" + quemar),
                ("" + envenenar),
                ("" + contador_ahogar),
                tipo_jugador,
                ("" + vida_jugador),
                ("" + fuerza_maxima_jugador)
        };
    }

    public static int salvaje(Random ram, int contador_lider) {
        contador_lider--;
        if (contador_lider == 1) {
            if (ram.nextInt(100) < 60) {
                return 9;
            } else if (ram.nextInt(100) < 60) {
                return 10;
            } else if (ram.nextInt(100) < 80) {
                return 11;
            } else {
                return 12;
            }
        } else if (contador_lider == 2) {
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
        } else if (contador_lider == 3) {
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

    public static String[][] repartirExperiencia(String[][] tus_pekemens, int exp_ganada, String[][] pekemens) {
        Integer posicion;
        System.out.printf("%s¡Has derrotado al Pekemen salvaje! Tu equipo gana +%d EXP.%s%n", VERDE, exp_ganada, RESET);
        for (int i = 0; i < tus_pekemens.length; i++) {
            if (tus_pekemens[i] != null && tus_pekemens[i][NOMBRE] != null) {
                posicion = Integer.parseInt(tus_pekemens[i][NUMERO]);
                int experiencia = Integer.parseInt(tus_pekemens[i][EXPERIENCIA]);
                experiencia += exp_ganada;
                int nivelActual = Integer.parseInt(tus_pekemens[i][NIVEL]);

                if (experiencia >= 100 && nivelActual >= 0 && nivelActual <= 5) {
                    experiencia -= 100;
                    tus_pekemens[i][NIVEL] = String.valueOf(nivelActual + 1);
                    System.out.printf("%s¡%s ha subido al nivel %s!%s%n",
                            AMARILLO, tus_pekemens[i][NOMBRE], tus_pekemens[i][NIVEL], RESET);
                    if (nivelActual + 1 == 5) {
                        if (!tus_pekemens[i][NUMERO].equals("3")
                                && !tus_pekemens[i][NUMERO].equals("6")
                                && !tus_pekemens[i][NUMERO].equals("9")
                                && !tus_pekemens[i][NUMERO].equals("10")
                                && !tus_pekemens[i][NUMERO].equals("13")
                                && !tus_pekemens[i][NUMERO].equals("15")
                                && !tus_pekemens[i][NUMERO].equals("17")
                                && !tus_pekemens[i][NUMERO].equals("19")) {
                            System.out.printf("%s¡ENHORABUENA! %s ha evolucionado a %s!%s%n",
                                    MORADO, tus_pekemens[i][NOMBRE], pekemens[posicion][NOMBRE], RESET);
                            tus_pekemens[i] = pekemens[posicion].clone();
                            tus_pekemens[i][NIVEL] = "0";
                        }
                    }
                }
                tus_pekemens[i][EXPERIENCIA] = String.valueOf(experiencia);
            }
        }
        return tus_pekemens;
    }

    public static String[][] mundoAbierto(String[][] pekemens, String[][] tus_pekemens, String[][] pekemens_rival,
            String[] pekemen_salvaje) throws Exception {
        int salvaje, contador_lider, pekemen_rival, contador = 0;
        String equipo, eleccion_salvaje, eleccion;
        boolean lider = false;

        do {
            contador_lider = Integer.parseInt(pekemens_rival[7][0]);
            mostrarTitulo("MUNDO ABIERTO (SIGUIENTE LÍDER: " + contador_lider + "/5)");
            mostrarEquipo(tus_pekemens);
            System.out.printf("¿Qué quieres hacer?%n");
            System.out.printf("  %s1.%s Luchar contra el líder %d%n", ROJO, RESET, contador_lider);
            System.out.printf("  %s2.%s Buscar pekemens salvajes%n", VERDE, RESET);
            System.out.printf("%sElección:%s ", NEGRITA, RESET);
            eleccion = save.readLine();

            switch (eleccion) {
                case "1":
                    lider = true;
                    pekemen_rival = Integer.parseInt(pekemens_rival[7][1]);
                    pekemens_rival = rival(contador_lider, pekemens, pekemen_rival);
                    break;

                case "2":
                    salvaje = salvaje(ram, contador_lider);
                    pekemen_salvaje[0] = pekemens[salvaje][NOMBRE];
                    pekemen_salvaje[1] = pekemens[salvaje][EXP_DA];
                    String tipo_salvaje = pekemens[salvaje][TIPO];
                    System.out.printf("%n%s¡Ha aparecido un %s%s%s [%s%s%s] (Vida: %s, EXP: %s)!%s%n",
                            AMARILLO, NEGRITA, pekemen_salvaje[0], RESET + AMARILLO,
                            colorTipo(tipo_salvaje), tipo_salvaje, RESET + AMARILLO,
                            pekemens[salvaje][VIDA], pekemen_salvaje[1], RESET);
                    System.out.printf("¿Qué quieres hacer?  %s1.%s Combatir (ganar EXP)  |  %s2.%s Capturar%n",
                            ROJO, RESET, CIAN, RESET);
                    System.out.printf("%sElección:%s ", NEGRITA, RESET);
                    eleccion_salvaje = save.readLine();

                    switch (eleccion_salvaje) {
                        case "1":
                            tus_pekemens = repartirExperiencia(tus_pekemens, Integer.parseInt(pekemen_salvaje[1]),
                                    pekemens);
                            break;

                        case "2":
                            contador = 0;
                            while (contador < tus_pekemens.length) {
                                if (tus_pekemens[contador][NOMBRE] == null) {
                                    if (ram.nextInt(100) < 60) {
                                        System.out.printf("%s¡Le has capturado! %s se une a tu equipo.%s%n",
                                                VERDE, pekemen_salvaje[0], RESET);
                                        tus_pekemens[contador] = pekemens[salvaje].clone();
                                    } else {
                                        System.out.printf("%sNo le has capturado, el %s salvaje escapó.%s%n",
                                                ROJO, pekemen_salvaje[0], RESET);
                                    }
                                    contador = 99;
                                } else {
                                    System.out.printf(
                                            "En la posición %d está %s%s%s (Nivel %s). ¿Le quieres cambiar? (si/no): ",
                                            (contador + 1), NEGRITA, tus_pekemens[contador][NOMBRE], RESET,
                                            tus_pekemens[contador][NIVEL]);
                                    equipo = save.readLine();
                                    if (equipo.equalsIgnoreCase("si")) {
                                        if (ram.nextInt(100) < 70) {
                                            System.out.printf("%s¡Le has capturado! %s reemplaza a %s.%s%n",
                                                    VERDE, pekemen_salvaje[0], tus_pekemens[contador][NOMBRE], RESET);
                                            tus_pekemens[contador] = pekemens[salvaje].clone();
                                        } else {
                                            System.out.printf("%sNo le has capturado, el %s salvaje escapó.%s%n",
                                                    ROJO, pekemen_salvaje[0], RESET);
                                        }
                                        break;
                                    } else if (!equipo.equalsIgnoreCase("no")) {
                                        System.out.printf("%sResponde 'si' o 'no'.%s%n", ROJO, RESET);
                                    }
                                }
                                contador++;
                            }
                            break;

                        default:
                            System.out.printf("%sElige 1 o 2.%s%n", ROJO, RESET);
                            break;
                    }
                    break;

                default:
                    System.out.printf("%sElige 1 o 2.%s%n", ROJO, RESET);
                    break;
            }
        } while (!lider);

        return pekemens_rival;
    }

    public static void main(String[] args) throws Exception {
        // constantes
        final double CRITICO = 1.1;

        // variables
        String[][] tus_pekemens;
        String[][] pekemens_rival;
        pekemens_rival = new String[8][8];
        String[] pekemen_salvaje;
        pekemen_salvaje = new String[2];

        // Catálogo de pekemens
        // numero, nombre, tipo, vida, nivel, daño maximo, experiencia que tiene,
        // experiencia que da
        String[][] pekemens = {
                { "1", "Peplet", AGUA, "40", "0", "2", "0", "40" },
                { "2", "Prenplet", AGUA, "70", "0", "4", "0", "60" },
                { "3", "Enpeleen", AGUA, "100", "0", "6", "0", "75" },

                { "4", "Terteg", PLANTA, "40", "0", "2", "0", "40" },
                { "5", "Tercel", PLANTA, "70", "0", "4", "0", "60" },
                { "6", "Terterra", PLANTA, "100", "0", "6", "0", "75" },

                { "7", "Chemchemp", FUEGO, "40", "0", "2", "0", "40" },
                { "8", "Menferme", FUEGO, "70", "0", "4", "0", "60" },
                { "9", "Enfermet", FUEGO, "100", "0", "6", "0", "75" },

                { "10", "Bedef", NORMAL, "30", "0", "2", "0", "20" },

                { "11", "Shex", NORMAL, "30", "0", "2", "0", "30" },
                { "12", "Lexe", NORMAL, "65", "0", "4", "0", "50" },
                { "13", "Lexrrey", NORMAL, "85", "0", "6", "0", "60" },

                { "14", "Tepexes", AGUA, "35", "0", "3", "0", "35" },
                { "15", "Mereene", AGUA, "70", "0", "5", "0", "50" },

                { "16", "Slegme", FUEGO, "40", "0", "4", "0", "40" },
                { "17", "Megcerge", FUEGO, "75", "0", "5", "0", "65" },

                { "18", "Cecnee", PLANTA, "45", "0", "5", "0", "45" },
                { "19", "Cecterne", PLANTA, "100", "0", "6", "0", "55" }
        };

        String tipo_jugador, tipo_rival, inicial_rival, eleccion, modo_juego;
        int contador_ahogar, fuerza_maxima_jugador, fuerza_maxima_rival,
                posicion, posicion_rival, contador_lider, pekemen_rival;
        double ventaja, vida_jugador, vida_rival, danho_echo;
        Boolean huir, pocion_jugador, pocion_rival, quemar, envenenar, historia, cambio,
                perder;

        // cuerpo
        huir = false;
        historia = false;
        cambio = false;
        pekemen_rival = 0;
        pekemens_rival[7][0] = "1";
        pekemens_rival[7][1] = "" + pekemen_rival;

        // bucle principal
        posicion = 0;
        while (huir == false) {
            do {
                modo_juego = preguntaHistoria();
                switch (modo_juego) {
                    case "1":
                        historia = true;
                        contador_lider = 0;
                        break;
                    case "2":
                        historia = false;
                        contador_lider = 0;
                        break;
                    case "3":
                        System.out.printf("%n%s¡Hasta pronto! Gracias por jugar a PEKEMEN.%s%n", CIAN, RESET);
                        huir = true;
                        break;
                    case "4":
                        manual();
                        break;
                }
            } while (!modo_juego.equals("1") && !modo_juego.equals("2") && !modo_juego.equals("3")
                    && !modo_juego.equals("4"));
            if (huir == false) {
                posicion = 0;
                pekemen_rival = 0;
                pekemens_rival = new String[8][8];
                pekemens_rival[7][0] = "1";
                pekemens_rival[7][1] = "" + pekemen_rival;

                // elección pekemen inicial
                tus_pekemens = elegirPekemen(pekemens);

                // pekemen rival
                contador_lider = Integer.parseInt(pekemens_rival[7][0]);
                pekemen_rival = Integer.parseInt(pekemens_rival[7][1]);
                pekemens_rival = rival(contador_lider, pekemens, pekemen_rival);

                // combate
                do {
                    posicion_rival = 0;
                    pocion_jugador = true;
                    pocion_rival = true;
                    contador_ahogar = 9;
                    quemar = false;
                    envenenar = false;
                    perder = false;
                    inicial_rival = pekemens_rival[posicion_rival][NOMBRE];
                    tipo_jugador = tus_pekemens[posicion][TIPO];
                    vida_jugador = Double.parseDouble(tus_pekemens[posicion][VIDA]);
                    fuerza_maxima_jugador = Integer.parseInt(tus_pekemens[posicion][DANHO]);
                    tipo_rival = pekemens_rival[posicion_rival][TIPO];
                    vida_rival = Double.parseDouble(pekemens_rival[posicion_rival][VIDA]);
                    fuerza_maxima_rival = Integer.parseInt(pekemens_rival[posicion_rival][DANHO]);
                    ventaja = ventajaTipos(tipo_jugador, tipo_rival);

                    String titulo_combate = historia
                            ? "COMBATE CONTRA LÍDER " + (Integer.parseInt(pekemens_rival[7][0]) - 1) + "/5"
                            : "COMBATE SINGULAR";
                    mostrarTitulo(titulo_combate);

                    String texto_ventaja = ventaja > 1.0 ? VERDE + "x1.25 (¡Ventaja!)" + RESET
                            : (ventaja < 1.0 ? ROJO + "x0.75 (Desventaja)" + RESET
                                    : BLANCO + "x1.00 (Neutral)" + RESET);
                    System.out.printf("  Tu Pekemen : %s%s%s [%s%s%s]%n",
                            NEGRITA, tus_pekemens[posicion][NOMBRE], RESET, colorTipo(tipo_jugador), tipo_jugador,
                            RESET);
                    System.out.printf("  Rival      : %s%s%s [%s%s%s]%n",
                            NEGRITA, inicial_rival, RESET, colorTipo(tipo_rival), tipo_rival, RESET);
                    System.out.printf("  Efectividad: %s%n", texto_ventaja);

                    // ataques
                    do {
                        eleccion = ataqueJugador(tus_pekemens[posicion][NOMBRE], tipo_jugador, vida_jugador,
                                inicial_rival, tipo_rival, vida_rival, pocion_jugador, quemar, envenenar,
                                contador_ahogar);
                        switch (eleccion) {
                            case "1":
                                danho_echo = danho(fuerza_maxima_jugador, ventaja, CRITICO);
                                vida_rival -= danho_echo;
                                System.out.printf("%sHas atacado a %s causando %.2f de daño.%s%n",
                                        CIAN, inicial_rival, danho_echo, RESET);
                                break;
                            case "2":
                                if (pocion_jugador == true) {
                                    System.out.printf("%sHas usado tu poción (+20 de vida).%s%n", VERDE, RESET);
                                    vida_jugador += 20;
                                    pocion_jugador = false;
                                } else {
                                    System.out.printf("%sNo te has podido curar porque no tienes pociones.%s%n", ROJO,
                                            RESET);
                                }
                                break;
                            case "3":
                                vida_rival = 0;
                                vida_jugador = vida_jugador / 2;
                                System.out.printf(
                                        "%s¡Has explotado! Derribas a %s sacrificando la mitad de tu vida.%s%n",
                                        ROJO, inicial_rival, RESET);
                                break;
                            case "4":
                                if (ram.nextInt(100) < 40) {
                                    danho_echo = danho(fuerza_maxima_jugador, ventaja, CRITICO);
                                    vida_rival -= danho_echo * 2;
                                    System.out.printf("%s¡Ataque fuerte acertado! Causas %.2f de daño a %s.%s%n",
                                            AMARILLO, danho_echo * 2, inicial_rival, RESET);
                                } else {
                                    System.out.printf("%s¡Ha fallado el ataque fuerte!%s%n", ROJO, RESET);
                                }
                                break;
                            case "5":
                                System.out.printf("%sTe has protegido durante este turno.%s%n", CIAN, RESET);
                                break;
                            case "6":
                                if (tipo_jugador.equals(FUEGO) && !tipo_rival.equals(FUEGO)) {
                                    System.out.printf("%s¡Has quemado a %s!%s%n", ROJO, inicial_rival, RESET);
                                    quemar = true;
                                } else if (tipo_jugador.equals(PLANTA) && !tipo_rival.equals(PLANTA)) {
                                    System.out.printf("%s¡Has envenenado a %s!%s%n", VERDE, inicial_rival, RESET);
                                    envenenar = true;
                                } else if (tipo_jugador.equals(AGUA) && !tipo_rival.equals(AGUA)) {
                                    System.out.printf("%s¡Has comenzado a ahogar a %s!%s%n", CIAN, inicial_rival,
                                            RESET);
                                    contador_ahogar = 0;
                                } else {
                                    System.out.printf("%sEl efecto especial no tuvo efecto sobre %s.%s%n",
                                            AMARILLO, inicial_rival, RESET);
                                }
                                break;
                            case "7":
                                if (!disponibles(tus_pekemens, posicion)) {
                                    System.out.printf(
                                            "%sNo tienes otros Pekemens disponibles con vida para cambiar.%s%n",
                                            ROJO, RESET);
                                } else {
                                    String[] resultado_cambio = cambiarPekemen(tus_pekemens, posicion, cambio, quemar,
                                            envenenar, contador_ahogar, save, tipo_jugador, tipo_rival, vida_jugador,
                                            fuerza_maxima_jugador);
                                    int nueva_pos = Integer.parseInt(resultado_cambio[1]);

                                    if (nueva_pos != posicion) {
                                        posicion = nueva_pos;
                                        cambio = Boolean.parseBoolean(resultado_cambio[0]);
                                        tipo_jugador = tus_pekemens[posicion][TIPO];
                                        vida_jugador = Double.parseDouble(tus_pekemens[posicion][VIDA]);
                                        fuerza_maxima_jugador = Integer.parseInt(tus_pekemens[posicion][DANHO]);
                                        quemar = false;
                                        envenenar = false;
                                        contador_ahogar = 9;
                                        ventaja = ventajaTipos(tipo_jugador, tipo_rival);
                                    }
                                }
                                break;

                            default:
                                System.out.printf("%sPor favor, elige una opción válida del 1 al 7.%s%n", ROJO, RESET);
                        }
                        if (quemar == true) {
                            vida_rival -= 15;
                            System.out.printf("%s%s sufre 15 de daño por quemadura.%s%n", ROJO, inicial_rival, RESET);
                        } else if (envenenar == true) {
                            vida_rival -= 25;
                            System.out.printf("%s%s sufre 25 de daño por veneno.%s%n", VERDE, inicial_rival, RESET);
                        } else if (contador_ahogar == 0 || contador_ahogar == 1 || contador_ahogar == 2) {
                            contador_ahogar++;
                            System.out.printf("%s%s se está ahogando (turno %d/3).%s%n",
                                    CIAN, inicial_rival, contador_ahogar, RESET);
                        } else if (contador_ahogar == 3) {
                            System.out.printf("%s¡El rival se ha ahogado!%s%n", CIAN, RESET);
                            vida_rival = 0;
                        }

                        // ataque maquina
                        if (vida_rival > 0) {
                            if ((vida_rival >= 40 && ram.nextInt(100) < 20 && pocion_rival == true)
                                    || (vida_rival < 60 && ram.nextInt(100) < 60 && pocion_rival == true)) {
                                pocion_rival = false;
                                vida_rival += 20;
                                System.out.printf("%sEl rival (%s) usa una poción (+20 de vida).%s%n",
                                        AMARILLO, inicial_rival, RESET);
                            } else if (vida_rival <= 10 && ram.nextInt(100) < 90 && !eleccion.equals("5")) {
                                vida_jugador = 0;
                                vida_rival = vida_rival / 2;
                                System.out.printf("%s¡El rival (%s) ha explotado y te debilita al instante!%s%n",
                                        ROJO, inicial_rival, RESET);
                            } else {
                                if (!eleccion.equals("5")) {
                                    danho_echo = danho(fuerza_maxima_rival, ventaja, CRITICO);
                                    double danho_rival = quemar ? (danho_echo - 10) : danho_echo;
                                    vida_jugador -= danho_rival;
                                    System.out.printf("%sEl rival (%s) te ataca y causa %.2f de daño.%s%n",
                                            ROJO, inicial_rival, danho_rival, RESET);
                                } else {
                                    System.out.printf("%s¡Has bloqueado el ataque de %s!%s%n",
                                            CIAN, inicial_rival, RESET);
                                }
                            }
                        }

                        if (vida_jugador <= 0) {
                            System.out.printf("%n%s¡Tu %s ha sido derrotado!%s%n",
                                    ROJO, tus_pekemens[posicion][NOMBRE], RESET);
                            tus_pekemens[posicion][VIDA] = "0";

                            if (!comprobarEquipo(tus_pekemens)) {
                                perder = true;
                            } else {
                                String[] resultado_muerte = cambiarPekemen(tus_pekemens, posicion, cambio, quemar,
                                        envenenar, contador_ahogar, save, tipo_jugador, tipo_rival, vida_jugador,
                                        fuerza_maxima_jugador);
                                int pos_tras_muerte = Integer.parseInt(resultado_muerte[1]);

                                if (pos_tras_muerte != posicion) {
                                    posicion = pos_tras_muerte;
                                    tipo_jugador = tus_pekemens[posicion][TIPO];
                                    vida_jugador = Double.parseDouble(tus_pekemens[posicion][VIDA]);
                                    fuerza_maxima_jugador = Integer.parseInt(tus_pekemens[posicion][DANHO]);
                                    quemar = false;
                                    envenenar = false;
                                    contador_ahogar = 9;
                                    ventaja = ventajaTipos(tipo_jugador, tipo_rival);
                                } else {
                                    System.out.printf(
                                            "%sDebes elegir un Pekemen con vida para continuar el combate.%s%n",
                                            AMARILLO, RESET);
                                }
                                perder = false;
                            }

                        } else if (vida_rival <= 0) {
                            System.out.printf("%n%s¡El %s del rival ha sido derrotado!%s%n",
                                    VERDE, pekemens_rival[posicion_rival][NOMBRE], RESET);
                            pekemens_rival[posicion_rival][VIDA] = "0";
                            if (!comprobarEquipo(pekemens_rival)) {
                                perder = true;
                            } else {
                                posicion_rival = siguienteRival(pekemens_rival);
                                tipo_rival = pekemens_rival[posicion_rival][TIPO];
                                inicial_rival = pekemens_rival[posicion_rival][NOMBRE];
                                vida_rival = Double.parseDouble(pekemens_rival[posicion_rival][VIDA]);
                                fuerza_maxima_rival = Integer.parseInt(pekemens_rival[posicion_rival][DANHO]);
                                pocion_rival = true;
                                quemar = false;
                                envenenar = false;
                                contador_ahogar = 9;
                                ventaja = ventajaTipos(tipo_jugador, tipo_rival);

                                System.out.printf("%s¡El rival envía a %s [%s%s%s]!%s%n",
                                        AMARILLO, inicial_rival, colorTipo(tipo_rival), tipo_rival, RESET + AMARILLO,
                                        RESET);
                                perder = false;
                            }
                        }
                    } while (perder == false);

                    if (vida_jugador <= 0) {
                        mostrarTitulo("HAS PERDIDO EL COMBATE");
                        historia = false;
                    } else if (vida_rival <= 0) {
                        System.out.printf("%n%s%s=============================================%s%n", NEGRITA, VERDE,
                                RESET);
                        System.out.printf("%s%s  ¡HAS GANADO EL COMBATE!%s%n", NEGRITA, VERDE, RESET);
                        System.out.printf("%s%s=============================================%s%n", NEGRITA, VERDE,
                                RESET);
                        if (pekemens_rival[7][0].equals("6")) {
                            System.out.printf("%s%s¡FELICIDADES! Todos los rivales han sido vencidos.%s%n",
                                    NEGRITA, AMARILLO, RESET);
                            historia = false;
                        }
                        if (historia == true) {
                            pekemens_rival = mundoAbierto(pekemens, tus_pekemens, pekemens_rival, pekemen_salvaje);
                        }
                    }
                } while (historia == true);
            }
        }
    }
}