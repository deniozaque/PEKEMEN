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

    // funciones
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
        System.out.printf("%n%s%s=============================================%s%n", Colores.NEGRITA, Colores.CIAN, Colores.RESET);
        System.out.printf("%s%s  %s%s%n", Colores.NEGRITA, Colores.AMARILLO, titulo, Colores.RESET);
        System.out.printf("%s%s=============================================%s%n", Colores.NEGRITA, Colores.CIAN, Colores.RESET);
    }

    public static void manual() throws Exception {
        String opcion, opcion_modo;

        do {
            mostrarTitulo("MANUAL DE PEKEMEN");
            System.out.printf("¿De qué quieres preguntar?%n");
            System.out.printf("  %s1.%s Modo historia%n", Colores.CIAN, Colores.RESET);
            System.out.printf("  %s2.%s Modo un combate%n", Colores.CIAN, Colores.RESET);
            System.out.printf("  %s3.%s Salir%n", Colores.ROJO, Colores.RESET);
            System.out.printf("%sElección:%s ", Colores.NEGRITA, Colores.RESET);
            opcion = save.readLine();
            switch (opcion) {
                case "1":
                    System.out.printf(
                            "%n%s[Modo historia]%s%nPrimero escoges a tu inicial entre 3. Este modo son 5 combates; entre combate y combate puedes atrapar o derrotar pekemens salvajes.%n",
                            Colores.AMARILLO, Colores.RESET);
                    break;
                case "2":
                    System.out.printf(
                            "%n%s[Modo un combate]%s%nPrimero escoges a tu inicial entre 3. Este modo es 1 combate rápido.%n",
                            Colores.AMARILLO, Colores.RESET);
                    break;
                case "3":
                    break;
                default:
                    System.out.printf("%sOpción no válida. Elige entre 1, 2 o 3.%s%n", Colores.ROJO, Colores.RESET);
            }
            if (opcion.equals("1") || opcion.equals("2")) {
                System.out.printf("%n¿Quieres saber más?%n");
                System.out.printf("  %s1.%s Ataques%n", Colores.CIAN, Colores.RESET);
                System.out.printf("  %s2.%s Combates contra salvajes%n", Colores.CIAN, Colores.RESET);
                System.out.printf("  %s3.%s Volver%n", Colores.ROJO, Colores.RESET);
                System.out.printf("%sElección:%s ", Colores.NEGRITA, Colores.RESET);
                opcion_modo = save.readLine();
                switch (opcion_modo) {
                    case "1":
                        System.out.printf("%n%s--- ATAQUES DISPONIBLES ---%s%n", Colores.NEGRITA, Colores.RESET);
                        System.out.printf(
                                "  %s1. Atacar:%s Ataque estándar basado en la fuerza del Pekemen y ventajas de tipo (10%% de crítico).%n",
                                Colores.AMARILLO, Colores.RESET);
                        System.out.printf(
                                "  %s2. Curarte:%s Restaura 20 puntos de vida usando una poción (1 disponible por combate, sin importar tu vida máxima).%n",
                                Colores.VERDE, Colores.RESET);
                        System.out.printf(
                                "  %s3. Explotar:%s Sacrifica la mitad de tu vida actual para debilitar instantáneamente al Pekemen rival.%n",
                                Colores.ROJO, Colores.RESET);
                        System.out.printf(
                                "  %s4. Atacar fuerte:%s Golpe con el doble de potencia, pero con un 60%% de probabilidad de fallar.%n",
                                Colores.AMARILLO, Colores.RESET);
                        System.out.printf(
                                "  %s5. Protegerte:%s Te proteges durante el turno, bloqueando el daño del rival.%n",
                                Colores.CIAN, Colores.RESET);
                        System.out.printf(
                                "  %s6. Efecto especial:%s Aplica un estado alterado según el tipo elemental:%n",
                                Colores.MORADO, Colores.RESET);
                        System.out.printf(
                                "     - %sFuego (Quemar):%s El rival pierde 15 de vida cada turno y su ataque baja 10 puntos.%n",
                                Colores.ROJO, Colores.RESET);
                        System.out.printf("     - %sPlanta (Envenenar):%s El rival pierde 25 de vida cada turno.%n",
                                Colores.VERDE, Colores.RESET);
                        System.out.printf(
                                "     - %sAgua (Ahogar):%s Contador de 3 turnos tras los cuales el rival cae derrotado.%n",
                                Colores.CIAN, Colores.RESET);
                        System.out.printf(
                                "  %s7. Cambiar pekemen:%s Cambia tu Pekemen activo por otro miembro con vida del equipo.%n",
                               Colores.BLANCO, Colores.RESET);
                        break;
                    case "2":
                        System.out.printf("%n%s--- PEKEMENS SALVAJES ---%s%n", Colores.NEGRITA, Colores.RESET);
                        System.out.printf(
                                "Puedes combatirlos para ganar experiencia y subir de nivel, o intentar capturarlos para tu equipo (máximo 6 Pekemens).%n");
                        break;
                    case "3":
                        break;
                    default:
                        System.out.printf("%sOpción no válida.%s%n", Colores.ROJO, Colores.RESET);
                }
            }
        } while (!opcion.equals("3"));
    }

    public static String preguntaHistoria() throws Exception {
        String eleccion;
        do {
            mostrarTitulo("PEKEMEN - MENÚ PRINCIPAL");
            System.out.printf("¿Qué quieres hacer?%n");
            System.out.printf("  %s1.%s Modo historia%n", Colores.VERDE, Colores.RESET);
            System.out.printf("  %s2.%s Combate singular%n", Colores.CIAN, Colores.RESET);
            System.out.printf("  %s3.%s Salir%n", Colores.ROJO, Colores.RESET);
            System.out.printf("  %s4.%s Manual%n", Colores.AMARILLO, Colores.RESET);
            System.out.printf("%s---------------------------------------------%s%n", Colores.CIAN, Colores.RESET);
            System.out.printf("%sElección:%s ", Colores.NEGRITA, Colores.RESET);
            eleccion = save.readLine();

            if (!eleccion.equals("1") && !eleccion.equals("2") && !eleccion.equals("3") && !eleccion.equals("4")) {
                System.out.printf("%sPor favor, elige un número del 1 al 4.%s%n", Colores.ROJO, Colores.RESET);
            }
        } while (!eleccion.equals("1") && !eleccion.equals("2") && !eleccion.equals("3") && !eleccion.equals("4"));

        return eleccion;
    }

    public static Equipo elegirPekemen(Pekemen[] catalogo) throws Exception {
        boolean salir = false;
        Equipo tus_pekemens = new Equipo();
        String eleccion_pekemen;
        do {
            mostrarTitulo("ELIGE TU PEKEMEN INICIAL");
            System.out.printf("  %s1.%s %-10s | Tipo: %s%-6s%s | Vida: %-4.0f | Daño máx: %d%n",
                    Colores.CIAN, Colores.RESET, catalogo[0].getNombre(), Pekemen.colorTipo(catalogo[0].getTipo()),
                    catalogo[0].getTipo(), Colores.RESET, catalogo[0].getVida(), catalogo[0].getDanho());
            System.out.printf("  %s2.%s %-10s | Tipo: %s%-6s%s | Vida: %-4.0f | Daño máx: %d%n",
                    Colores.VERDE, Colores.RESET, catalogo[3].getNombre(), Pekemen.colorTipo(catalogo[3].getTipo()),
                    catalogo[3].getTipo(), Colores.RESET, catalogo[3].getVida(), catalogo[3].getDanho());
            System.out.printf("  %s3.%s %-10s | Tipo: %s%-6s%s | Vida: %-4.0f | Daño máx: %d%n",
                    Colores.ROJO, Colores.RESET, catalogo[6].getNombre(), Pekemen.colorTipo(catalogo[6].getTipo()),
                    catalogo[6].getTipo(), Colores.RESET, catalogo[6].getVida(), catalogo[6].getDanho());
            System.out.printf("%s---------------------------------------------%s%n", Colores.CIAN, Colores.RESET);
            System.out.printf("%sTu elección (1-3):%s ", Colores.NEGRITA, Colores.RESET);
            eleccion_pekemen = save.readLine();
            switch (eleccion_pekemen) {
                case "1":
                    tus_pekemens = new Equipo(catalogo[0].clonar());
                    salir = true;
                    break;
                case "2":
                    tus_pekemens = new Equipo(catalogo[3].clonar());
                    salir = true;
                    break;
                case "3":
                    tus_pekemens = new Equipo(catalogo[6].clonar());
                    salir = true;
                    break;
                default:
                    System.out.printf("%sEscoge entre el 1 y el 3.%s%n", Colores.ROJO, Colores.RESET);
            }
        } while (salir == false);
        System.out.printf("%s¡Has elegido a %s!%s%n", Colores.VERDE, tus_pekemens.getPekemen(0).getNombre(), Colores.RESET);
        return tus_pekemens;
    }

    public static Equipo rival(int contador_lider, Pekemen[] catalogo, int pekemen_rival) {
        Equipo resultado = new Equipo();
        if (contador_lider == 1) {
            if (pekemen_rival == 1) {
                resultado.setPekemen(0, catalogo[0].clonar());
            } else if (pekemen_rival == 2) {
                resultado.setPekemen(0, catalogo[3].clonar());
            } else if (pekemen_rival == 3) {
                resultado.setPekemen(0, catalogo[6].clonar());
            } else {
                System.out.printf("%sError en pekemen del rival.%s%n", Colores.ROJO, Colores.RESET);
            }
        } else if (contador_lider == 2) {
            resultado.setPekemen(0, catalogo[13].clonar());
            resultado.setPekemen(1, catalogo[0].clonar());
            resultado.setPekemen(2, catalogo[14].clonar());
        } else if (contador_lider == 3) {
            resultado.setPekemen(0, catalogo[7].clonar());
            resultado.setPekemen(1, catalogo[15].clonar());
            resultado.setPekemen(2, catalogo[16].clonar());
        } else if (contador_lider == 4) {
            resultado.setPekemen(0, catalogo[5].clonar());
            resultado.setPekemen(1, catalogo[17].clonar());
            resultado.setPekemen(2, catalogo[18].clonar());
        } else if (contador_lider == 5) {
            resultado.setPekemen(0, catalogo[9].clonar());
            resultado.setPekemen(1, catalogo[12].clonar());
            resultado.setPekemen(2, catalogo[14].clonar());
            resultado.setPekemen(3, catalogo[16].clonar());
            resultado.setPekemen(4, catalogo[18].clonar());
            resultado.setPekemen(5, catalogo[(pekemen_rival * 3 - 1)].clonar());
        }
        return resultado;
    }

    public static String ataqueJugador(Pekemen jugador, Pekemen rival, boolean pocion_jugador, boolean quemar,
            boolean envenenar, int contador_ahogar) throws Exception {
        String estado_rival = "";
        if (quemar) {
            estado_rival = String.format(" %s[QUEMADO]%s", Colores.ROJO, Colores.RESET);
        } else if (envenenar) {
            estado_rival = String.format(" %s[ENVENENADO]%s", Colores.VERDE, Colores.RESET);
        } else if (contador_ahogar >= 0 && contador_ahogar <= 3) {
            estado_rival = String.format(" %s[AHOGÁNDOSE %d/3]%s", Colores.CIAN, contador_ahogar, Colores.RESET);
        }

        String texto_pocion = pocion_jugador ? Colores.VERDE + "(1 disp.)" + Colores.RESET : Colores.ROJO + "(0 disp.)" + Colores.RESET;

        System.out.printf("%n%s---------------------------------------------%s%n", Colores.CIAN, Colores.RESET);
        System.out.printf("  %sTU PEKEMEN :%s %-10s [%s%s%s]%n", Colores.NEGRITA, Colores.RESET, jugador.getNombre(),
                Pekemen.colorTipo(jugador.getTipo()), jugador.getTipo(), Colores.RESET);
        System.out.printf("  %sVIDA       :%s %s %.2f%n", Colores.NEGRITA, Colores.RESET, jugador.barraVida(),
                Math.max(0, jugador.getVida()));
        System.out.printf("  %sRIVAL      :%s %-10s [%s%s%s]%s%n", Colores.NEGRITA, Colores.RESET, rival.getNombre(),
                Pekemen.colorTipo(rival.getTipo()), rival.getTipo(), Colores.RESET, estado_rival);
        System.out.printf("  %sVIDA       :%s %s %.2f%n", Colores.NEGRITA, Colores.RESET, rival.barraVida(),
                Math.max(0, rival.getVida()));
        System.out.printf("%s---------------------------------------------%s%n", Colores.CIAN, Colores.RESET);
        System.out.printf("  %s1.%s %-22s %s5.%s Protegerte%n", Colores.AMARILLO, Colores.RESET, "Atacar", Colores.CIAN, Colores.RESET);
        System.out.printf("  %s2.%s Curarte %s      %s6.%s Efecto especial%n", Colores.VERDE, Colores.RESET, texto_pocion, Colores.MORADO,
                Colores.RESET);
        System.out.printf("  %s3.%s %-22s %s7.%s Cambiar pekemen%n", Colores.ROJO, Colores.RESET, "Explotar", Colores.BLANCO, Colores.RESET);
        System.out.printf("  %s4.%s Atacar fuerte%n", Colores.AMARILLO, Colores.RESET);
        System.out.printf("%s---------------------------------------------%s%n", Colores.CIAN, Colores.RESET);
        System.out.printf("%sElección:%s ", Colores.NEGRITA, Colores.RESET);
        return save.readLine();
    }

    public static int cambiarPekemen(Equipo tus_pekemens, int posicion) throws Exception {
        int contador = 0;
        Pekemen[] equipo = tus_pekemens.getPekemens();

        System.out.printf("%n%s--- CAMBIAR PEKEMEN ---%s%n", Colores.CIAN, Colores.RESET);
        while (contador < equipo.length) {
            if (equipo[contador] != null && contador != posicion && equipo[contador].estaVivo()) {
                String tipo_cand = equipo[contador].getTipo();
                System.out.printf("¿Quieres cambiar a %s%s%s por %s%s%s [%s%s%s] (Vida: %s%.0f%s)? (si/no): ",
                        Colores.NEGRITA, equipo[posicion].getNombre(), Colores.RESET,
                        Colores.NEGRITA, equipo[contador].getNombre(), Colores.RESET,
                        Pekemen.colorTipo(tipo_cand), tipo_cand, Colores.RESET,
                        Colores.VERDE, equipo[contador].getVida(), Colores.RESET);
                String cambiar = save.readLine();

                if (cambiar.equalsIgnoreCase("si")) {
                    posicion = contador;
                    System.out.printf("%s¡Adelante %s!%s%n", Colores.VERDE, equipo[posicion].getNombre(), Colores.RESET);
                    contador = 99;
                }
            }
            contador++;
        }
        return posicion;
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

    public static void mundoAbierto(Pekemen[] catalogo, Equipo tus_pekemens, int contador_lider) throws Exception {
        int indiceSalvaje, contador;
        String equipo, eleccion_salvaje, eleccion;
        boolean lider = false;

        do {
            mostrarTitulo("MUNDO ABIERTO (SIGUIENTE LÍDER: " + contador_lider + "/5)");
            tus_pekemens.mostrar();
            System.out.printf("¿Qué quieres hacer?%n");
            System.out.printf("  %s1.%s Luchar contra el líder %d%n", Colores.ROJO, Colores.RESET, contador_lider);
            System.out.printf("  %s2.%s Buscar pekemens salvajes%n", Colores.VERDE, Colores.RESET);
            System.out.printf("%sElección:%s ", Colores.NEGRITA, Colores.RESET);
            eleccion = save.readLine();

            switch (eleccion) {
                case "1":
                    lider = true;
                    break;

                case "2":
                    indiceSalvaje = salvaje(ram, contador_lider);
                    Pekemen salvaje = catalogo[indiceSalvaje].clonar();
                    String tipo_salvaje = salvaje.getTipo();
                    System.out.printf("%n%s¡Ha aparecido un %s%s%s [%s%s%s] (Vida: %.0f, EXP: %d)!%s%n",
                            Colores.AMARILLO, Colores.NEGRITA, salvaje.getNombre(), Colores.RESET + Colores.AMARILLO,
                            Pekemen.colorTipo(tipo_salvaje), tipo_salvaje, Colores.RESET + Colores.AMARILLO,
                            salvaje.getVida(), salvaje.getExperienciaDa(), Colores.RESET);
                    System.out.printf("¿Qué quieres hacer?  %s1.%s Combatir (ganar EXP)  |  %s2.%s Capturar%n",
                            Colores.ROJO, Colores.RESET, Colores.CIAN, Colores.RESET);
                    System.out.printf("%sElección:%s ", Colores.NEGRITA, Colores.RESET);
                    eleccion_salvaje = save.readLine();

                    switch (eleccion_salvaje) {
                        case "1":
                            tus_pekemens.repartirExperiencia(salvaje.getExperienciaDa(), catalogo);
                            break;

                        case "2":
                            if (tus_pekemens.hayHueco()) {
                                if (ram.nextInt(100) < 60) {
                                    tus_pekemens.agregarPekemen(salvaje);
                                    System.out.printf("%s¡Le has capturado! %s se une a tu equipo.%s%n",
                                            Colores.VERDE, salvaje.getNombre(), Colores.RESET);
                                } else {
                                    System.out.printf("%sNo le has capturado, el %s salvaje escapó.%s%n",
                                            Colores.ROJO, salvaje.getNombre(), Colores.RESET);
                                }
                            } else {
                                contador = 0;
                                Pekemen[] miembros = tus_pekemens.getPekemens();
                                while (contador < miembros.length) {
                                    System.out.printf(
                                            "En la posición %d está %s%s%s (Nivel %d). ¿Le quieres cambiar? (si/no): ",
                                            (contador + 1), Colores.NEGRITA, miembros[contador].getNombre(), Colores.RESET,
                                            miembros[contador].getNivel());
                                    equipo = save.readLine();
                                    if (equipo.equalsIgnoreCase("si")) {
                                        if (ram.nextInt(100) < 70) {
                                            System.out.printf("%s¡Le has capturado! %s reemplaza a %s.%s%n",
                                                    Colores.VERDE, salvaje.getNombre(), miembros[contador].getNombre(), Colores.RESET);
                                            tus_pekemens.setPekemen(contador, salvaje);
                                        } else {
                                            System.out.printf("%sNo le has capturado, el %s salvaje escapó.%s%n",
                                                    Colores.ROJO, salvaje.getNombre(), Colores.RESET);
                                        }
                                        contador = 99;
                                    } else if (equipo.equalsIgnoreCase("no")) {
                                        contador++;
                                    } else {
                                        System.out.printf("%sResponde 'si' o 'no'.%s%n", Colores.ROJO, Colores.RESET);
                                    }
                                }
                            }
                            break;

                        default:
                            System.out.printf("%sElige 1 o 2.%s%n", Colores.ROJO, Colores.RESET);
                            break;
                    }
                    break;

                default:
                    System.out.printf("%sElige 1 o 2.%s%n", Colores.ROJO, Colores.RESET);
                    break;
            }
        } while (!lider);
    }

    public static void main(String[] args) throws Exception {
        // Catálogo de pekemens
        // numero, nombre, tipo, vida, nivel, daño maximo, experiencia que tiene, experiencia que da
        String[][] listaPekemens = {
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
        Pekemen[] catalogo = crearCatalogo(listaPekemens);

        // variables
        Equipo tus_pekemens, pekemens_rival;
        String eleccion, modo_juego;
        int contador_ahogar, posicion, posicion_rival, contador_lider, pekemen_rival;
        double ventajaJugador, ventajaRival, danho_echo;
        boolean huir = false, pocion_jugador, pocion_rival, quemar, envenenar, historia = false, perder;

        // bucle principal
        while (!huir) {
            do {
                modo_juego = preguntaHistoria();
                switch (modo_juego) {
                    case "1":
                        historia = true;
                        break;
                    case "2":
                        historia = false;
                        break;
                    case "3":
                        System.out.printf("%n%s¡Hasta pronto! Gracias por jugar a PEKEMEN.%s%n", Colores.CIAN, Colores.RESET);
                        huir = true;
                        break;
                    case "4":
                        manual();
                        break;
                }
            } while (!modo_juego.equals("1") && !modo_juego.equals("2") && !modo_juego.equals("3"));

            if (!huir) {
                posicion = 0;
                contador_lider = 1;
                pekemen_rival = ram.nextInt(3) + 1;

                // elección pekemen inicial y rival
                tus_pekemens = elegirPekemen(catalogo);
                pekemens_rival = rival(contador_lider, catalogo, pekemen_rival);

                // combate
                do {
                    posicion_rival = 0;
                    pocion_jugador = true;
                    pocion_rival = true;
                    contador_ahogar = 1;
                    quemar = false;
                    envenenar = false;
                    perder = false;

                    Pekemen jugador = tus_pekemens.getPekemen(posicion);
                    Pekemen rival = pekemens_rival.getPekemen(posicion_rival);
                    ventajaJugador = jugador.ventajaTipo(rival);
                    ventajaRival = rival.ventajaTipo(jugador);

                    String titulo_combate = historia
                            ? "COMBATE CONTRA LÍDER " + contador_lider + "/5"
                            : "COMBATE SINGULAR";
                    mostrarTitulo(titulo_combate);

                    String texto_ventaja = ventajaJugador > 1.0 ? Colores.VERDE + "x1.25 (¡Ventaja!)" + Colores.RESET
                            : (ventajaJugador < 1.0 ? Colores.ROJO + "x0.75 (Desventaja)" + Colores.RESET
                                    : Colores.BLANCO + "x1.00 (Neutral)" + Colores.RESET);
                    System.out.printf("  Tu Pekemen : %s%s%s [%s%s%s]%n",
                            Colores.NEGRITA, jugador.getNombre(), Colores.RESET,
                            Pekemen.colorTipo(jugador.getTipo()), jugador.getTipo(), Colores.RESET);
                    System.out.printf("  Rival      : %s%s%s [%s%s%s]%n",
                            Colores.NEGRITA, rival.getNombre(), Colores.RESET,
                            Pekemen.colorTipo(rival.getTipo()), rival.getTipo(), Colores.RESET);
                    System.out.printf("  Efectividad: %s%n", texto_ventaja);

                    // ataques
                    do {
                        eleccion = ataqueJugador(jugador, rival, pocion_jugador, quemar, envenenar, contador_ahogar);
                        switch (eleccion) {
                            case "1":
                                danho_echo = jugador.atacar(rival, ventajaJugador, ram);
                                System.out.printf("%sHas atacado a %s causando %.2f de daño.%s%n",
                                        Colores.CIAN, rival.getNombre(), danho_echo, Colores.RESET);
                                break;
                            case "2":
                                if (pocion_jugador) {
                                    System.out.printf("%sHas usado tu poción (+20 de vida).%s%n", Colores.VERDE, Colores.RESET);
                                    jugador.curar();
                                    pocion_jugador = false;
                                } else {
                                    System.out.printf("%sNo te has podido curar porque no tienes pociones.%s%n",
                                            Colores.ROJO, Colores.RESET);
                                }
                                break;
                            case "3":
                                rival.setVida(0);
                                jugador.setVida(jugador.getVida() / 2);
                                System.out.printf(
                                        "%s¡Has explotado! Derribas a %s sacrificando la mitad de tu vida.%s%n",
                                        Colores.ROJO, rival.getNombre(), Colores.RESET);
                                break;
                            case "4":
                                if (ram.nextInt(100) < 40) {
                                    danho_echo = jugador.calcularDanho(ventajaJugador, ram) * 2;
                                    rival.recibirDano(danho_echo);
                                    System.out.printf("%s¡Ataque fuerte acertado! Causas %.2f de daño a %s.%s%n",
                                            Colores.AMARILLO, danho_echo, rival.getNombre(), Colores.RESET);
                                } else {
                                    System.out.printf("%s¡Ha fallado el ataque fuerte!%s%n", Colores.ROJO, Colores.RESET);
                                }
                                break;
                            case "5":
                                System.out.printf("%sTe has protegido durante este turno.%s%n", Colores.CIAN, Colores.RESET);
                                break;
                            case "6":
                                if (jugador.getTipo().equals(FUEGO) && !rival.getTipo().equals(FUEGO)) {
                                    System.out.printf("%s¡Has quemado a %s!%s%n", Colores.ROJO, rival.getNombre(), Colores.RESET);
                                    quemar = true;
                                } else if (jugador.getTipo().equals(PLANTA) && !rival.getTipo().equals(PLANTA)) {
                                    System.out.printf("%s¡Has envenenado a %s!%s%n", Colores.VERDE, rival.getNombre(), Colores.RESET);
                                    envenenar = true;
                                } else if (jugador.getTipo().equals(AGUA) && !rival.getTipo().equals(AGUA)) {
                                    System.out.printf("%s¡Has comenzado a ahogar a %s!%s%n",
                                            Colores.CIAN, rival.getNombre(), Colores.RESET);
                                    contador_ahogar = 1;
                                } else {
                                    System.out.printf("%sEl efecto especial no tuvo efecto sobre %s.%s%n",
                                            Colores.AMARILLO, rival.getNombre(), Colores.RESET);
                                }
                                break;
                            case "7":
                                if (!tus_pekemens.hayDisponibles(posicion)) {
                                    System.out.printf(
                                            "%sNo tienes otros Pekemens disponibles con vida para cambiar.%s%n",
                                            Colores.ROJO, Colores.RESET);
                                } else {
                                    int nueva_pos = cambiarPekemen(tus_pekemens, posicion);
                                    if (nueva_pos != posicion) {
                                        posicion = nueva_pos;
                                        jugador = tus_pekemens.getPekemen(posicion);
                                        quemar = false;
                                        envenenar = false;
                                        contador_ahogar = 1;
                                        ventajaJugador = jugador.ventajaTipo(rival);
                                        ventajaRival = rival.ventajaTipo(jugador);
                                    }
                                }
                                break;

                            default:
                                System.out.printf("%sPor favor, elige una opción válida del 1 al 7.%s%n", Colores.ROJO, Colores.RESET);
                        }

                        if (quemar) {
                            rival.recibirDano(15);
                            System.out.printf("%s%s sufre 15 de daño por quemadura.%s%n",
                                    Colores.ROJO, rival.getNombre(), Colores.RESET);
                        } else if (envenenar) {
                            rival.recibirDano(25);
                            System.out.printf("%s%s sufre 25 de daño por veneno.%s%n",
                                    Colores.VERDE, rival.getNombre(), Colores.RESET);
                        } else if (contador_ahogar >= 0 && contador_ahogar <= 2) {
                            contador_ahogar++;
                            System.out.printf("%s%s se está ahogando (turno %d/3).%s%n",
                                    Colores.CIAN, rival.getNombre(), contador_ahogar, Colores.RESET);
                        } else if (contador_ahogar == 3) {
                            System.out.printf("%s¡El rival se ha ahogado!%s%n", Colores.CIAN, Colores.RESET);
                            rival.setVida(0);
                        }

                        // ataque maquina
                        if (rival.estaVivo()) {
                            if ((rival.getVida() >= 40 && ram.nextInt(100) < 20 && pocion_rival)
                                    || (rival.getVida() < 60 && ram.nextInt(100) < 60 && pocion_rival)) {
                                pocion_rival = false;
                                rival.curar();
                                System.out.printf("%sEl rival (%s) usa una poción (+20 de vida).%s%n",
                                        Colores.AMARILLO, rival.getNombre(), Colores.RESET);
                            } else if (rival.getVida() <= 10 && ram.nextInt(100) < 90 && !eleccion.equals("5")) {
                                jugador.setVida(0);
                                rival.setVida(rival.getVida() / 2);
                                System.out.printf("%s¡El rival (%s) ha explotado y te debilita al instante!%s%n",
                                        Colores.ROJO, rival.getNombre(), Colores.RESET);
                            } else {
                                if (!eleccion.equals("5")) {
                                    danho_echo = rival.calcularDanho(ventajaRival, ram);
                                    double danho_rival = quemar ? Math.max(0, danho_echo - 10) : danho_echo;
                                    jugador.recibirDano(danho_rival);
                                    System.out.printf("%sEl rival (%s) te ataca y causa %.2f de daño.%s%n",
                                            Colores.ROJO, rival.getNombre(), danho_rival, Colores.RESET);
                                } else {
                                    System.out.printf("%s¡Has bloqueado el ataque de %s!%s%n",
                                            Colores.CIAN, rival.getNombre(), Colores.RESET);
                                }
                            }
                        }

                        if (!jugador.estaVivo()) {
                            System.out.printf("%n%s¡Tu %s ha sido derrotado!%s%n",
                                    Colores.ROJO, jugador.getNombre(), Colores.RESET);

                            if (!tus_pekemens.tenerVivos()) {
                                perder = true;
                            } else {
                                int pos_tras_muerte = posicion;
                                while (pos_tras_muerte == posicion) {
                                    pos_tras_muerte = cambiarPekemen(tus_pekemens, posicion);
                                    if (pos_tras_muerte == posicion) {
                                        System.out.printf(
                                                "%sDebes elegir un Pekemen con vida para continuar el combate.%s%n",
                                                Colores.AMARILLO, Colores.RESET);
                                    }
                                }
                                posicion = pos_tras_muerte;
                                jugador = tus_pekemens.getPekemen(posicion);
                                quemar = false;
                                envenenar = false;
                                contador_ahogar = 1;
                                ventajaJugador = jugador.ventajaTipo(rival);
                                ventajaRival = rival.ventajaTipo(jugador);
                                perder = false;
                            }

                        } else if (!rival.estaVivo()) {
                            System.out.printf("%n%s¡El %s del rival ha sido derrotado!%s%n",
                                    Colores.VERDE, rival.getNombre(), Colores.RESET);

                            if (!pekemens_rival.tenerVivos()) {
                                perder = true;
                            } else {
                                posicion_rival = pekemens_rival.siguienteRival();
                                rival = pekemens_rival.getPekemen(posicion_rival);
                                pocion_rival = true;
                                quemar = false;
                                envenenar = false;
                                contador_ahogar = 1;
                                ventajaJugador = jugador.ventajaTipo(rival);
                                ventajaRival = rival.ventajaTipo(jugador);

                                System.out.printf("%s¡El rival envía a %s [%s%s%s]!%s%n",
                                        Colores.AMARILLO, rival.getNombre(), Pekemen.colorTipo(rival.getTipo()),
                                        rival.getTipo(), Colores.RESET + Colores.AMARILLO, Colores.RESET);
                                perder = false;
                            }
                        }
                    } while (!perder);

                    if (!tus_pekemens.tenerVivos()) {
                        mostrarTitulo("HAS PERDIDO EL COMBATE");
                        historia = false;
                    } else {
                        System.out.printf("%n%s%s=============================================%s%n",
                                Colores.NEGRITA, Colores.VERDE, Colores.RESET);
                        System.out.printf("%s%s  ¡HAS GANADO EL COMBATE!%s%n", Colores.NEGRITA, Colores.VERDE, Colores.RESET);
                        System.out.printf("%s%s=============================================%s%n",
                                Colores.NEGRITA, Colores.VERDE, Colores.RESET);
                        if (historia && contador_lider == 5) {
                            System.out.printf("%s%s¡FELICIDADES! Todos los rivales han sido vencidos.%s%n",
                                    Colores.NEGRITA, Colores.AMARILLO, Colores.RESET);
                            historia = false;
                        }
                        if (historia) {
                            tus_pekemens.curarEquipo();
                            contador_lider++;
                            mundoAbierto(catalogo, tus_pekemens, contador_lider);
                            pekemens_rival = rival(contador_lider, catalogo, pekemen_rival);
                            posicion = 0;
                        }
                    }
                } while (historia);
            }
        }
    }
}
