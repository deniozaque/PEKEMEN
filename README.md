# Juego de Pekemen

Juego de rol y combates por turnos para consola desarrollado en Java. El jugador gestiona un equipo de criaturas (Pekemens), aprovecha las ventajas elementales, combate contra líderes de gimnasio y contra su rival, captura criaturas salvajes y las hace evolucionar.

---

## Menú principal

1. **Modo historia**: aventura de 5 combates con captura y evolución.
2. **Combate singular**: un combate de tu inicial contra un inicial elegido al azar por la máquina.
3. **Salir**: cierra el juego.
4. **Manual**: explica los modos de juego, los ataques y los Pekemens salvajes.

En ambos modos eliges primero tu inicial: *Peplet* (Agua), *Terteg* (Planta) o *Chemchemp* (Fuego).

---

## Modo historia

| Combate | Rival | Equipo |
| :-: | :--- | :--- |
| 1 | Tu rival | Un inicial al azar |
| 2 | Líder Agua | Tepexes, Peplet, Mereene |
| 3 | Líder Fuego | Menferme, Slegme, Megcerge |
| 4 | Líder Planta | Terterra, Cecnee, Cecterne |
| 5 | Rival final | Bedef, Lexrrey, Mereene, Megcerge, Cecterne y la última evolución de su inicial |

Después de cada victoria tu equipo recupera toda la vida y pasas al **mundo abierto**, donde puedes luchar contra el siguiente rival o buscar Pekemens salvajes. Si pierdes un combate, vuelves al menú principal.

### Pekemens salvajes

Al encontrar uno puedes elegir:

- **Combatir**: la victoria es automática y todos los miembros del equipo ganan la experiencia que da el salvaje.
- **Capturar**: 60 % de éxito si hay hueco. Con el equipo lleno (6), puedes reemplazar a un miembro, con un 70 % de éxito.

Las especies que pueden aparecer aumentan según avanzas:

| Antes del combate | Pueden aparecer |
| :-: | :--- |
| 2 | Bedef, Shex, Lexe, Lexrrey |
| 3 | Los anteriores, Tepexes y Mereene |
| 4 | Los anteriores, Slegme y Megcerge |
| 5 | Los anteriores, Cecnee y Cecterne |

### Niveles y evolución

La experiencia se obtiene de los Pekemens salvajes. Cada 100 puntos se sube un nivel (máximo 5). Al llegar al nivel 5, el Pekemen evoluciona (si tiene evolución) y vuelve al nivel 0.

- Peplet → Prenplet → Enpeleen
- Terteg → Tercel → Terterra
- Chemchemp → Menferme → Enfermet
- Shex → Lexe → Lexrrey
- Tepexes → Mereene
- Slegme → Megcerge
- Cecnee → Cecterne

Bedef no evoluciona.

---

## Acciones durante el combate

1. **Atacar**: daño aleatorio según la fuerza del Pekemen y la ventaja de tipo, con un 10 % de golpe crítico (×1,1).
2. **Curarte**: recupera 20 puntos de vida. Hay una poción por combate.
3. **Explotar**: debilita al instante al rival a cambio de la mitad de tu vida actual.
4. **Atacar fuerte**: doble de daño, con un 40 % de probabilidad de acertar.
5. **Protegerte**: bloquea el ataque o la explosión del rival durante ese turno.
6. **Efecto especial**: aplica un estado según el tipo de tu Pekemen. No afecta a rivales del mismo tipo, y los Pekemens de tipo Normal no tienen efecto.
   - **Fuego (Quemar)**: el rival pierde 15 de vida por turno y su ataque causa 10 puntos menos.
   - **Planta (Envenenar)**: el rival pierde 25 de vida por turno.
   - **Agua (Ahogar)**: tras 3 turnos de ahogamiento, el rival cae debilitado en el siguiente.
7. **Cambiar pekemen**: saca a otro miembro del equipo con vida. El estado alterado del rival desaparece.

### La máquina

El rival también puede atacar, curarse (una vez con cada uno de sus Pekemens) y, cuando le queda 10 de vida o menos, explotar para debilitar a tu Pekemen.

### Debilitamiento

Si tu Pekemen cae, debes elegir otro con vida. Cuando cae el del rival, este envía al siguiente. Gana quien deje sin Pekemens al contrario.

---

## Sistema de tipos

Multiplicador del daño según el atacante (filas) y el defensor (columnas):

| Atacante \ Defensor | Fuego | Agua | Planta | Normal |
| :--- | :---: | :---: | :---: | :---: |
| **Fuego** | 1.0 | 0.75 | 1.25 | 1.0 |
| **Agua** | 1.25 | 1.0 | 0.75 | 1.0 |
| **Planta** | 0.75 | 1.25 | 1.0 | 1.0 |
| **Normal** | 1.0 | 1.0 | 1.0 | 1.0 |

---

## Pekedex

| Nº | Nombre | Tipo | Vida base | Fuerza máxima | EXP que da |
| :-: | :--- | :---: | :-: | :-: | :-: |
| 1 | Peplet | Agua | 40 | 2 | 40 |
| 2 | Prenplet | Agua | 70 | 4 | 60 |
| 3 | Enpeleen | Agua | 100 | 6 | 75 |
| 4 | Terteg | Planta | 40 | 2 | 40 |
| 5 | Tercel | Planta | 70 | 4 | 60 |
| 6 | Terterra | Planta | 100 | 6 | 75 |
| 7 | Chemchemp | Fuego | 40 | 2 | 40 |
| 8 | Menferme | Fuego | 70 | 4 | 60 |
| 9 | Enfermet | Fuego | 100 | 6 | 75 |
| 10 | Bedef | Normal | 30 | 2 | 20 |
| 11 | Shex | Normal | 30 | 2 | 30 |
| 12 | Lexe | Normal | 65 | 4 | 50 |
| 13 | Lexrrey | Normal | 85 | 6 | 60 |
| 14 | Tepexes | Agua | 35 | 3 | 35 |
| 15 | Mereene | Agua | 70 | 5 | 50 |
| 16 | Slegme | Fuego | 40 | 4 | 40 |
| 17 | Megcerge | Fuego | 75 | 5 | 65 |
| 18 | Cecnee | Planta | 45 | 5 | 45 |
| 19 | Cecterne | Planta | 100 | 6 | 55 |

---

## Estructura del proyecto

```text
.
├── README.md
├── .gitignore
├── docs/
│   └── memoria.pdf               # Memoria del proyecto
└── codigo/
    └── src/
        ├── App.java              # Menús, combate y modo historia
        ├── model/
        │   ├── Pekemen.java      # Criatura: ataques, vida y experiencia
        │   └── Equipo.java       # Equipo de hasta 6, evolución y curación
        └── util/
            ├── Constantes.java   # Colores ANSI y tipos
            ├── LectorConsola.java # Lectura y validación de entradas
            └── Listado.java      # Catálogo de Pekemens
```

---

## Compilación y ejecución

Requiere **JDK 17 o superior**. Desde la carpeta raíz del proyecto:

```powershell
cd codigo
javac -encoding UTF-8 -d bin -sourcepath src src/App.java
java -cp bin App
```

El juego usa colores ANSI, así que conviene usar una terminal compatible (Windows Terminal o la terminal de VS Code).

---

## Autor

- **Jorge García González** (1.º DAW, curso 2026/27)
