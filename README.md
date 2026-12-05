# Proyecto 2. Buscaminas

## Integrantes 
- Aguilar Rosas Carlos
- Cortes Leon Luis Gustavo
- Trejo Garcia Ozkar Mauricio

## Academico
- **Materia:** Modelado y Programacion
- **Grupo:** 7078 
- **Profesor:** Jose de Jesus Galaviz Casas
- **Ayudante:** Brenda Ayala Flores
- **Ayudante de laboratorio:** Jose Eduardo Cruz Campos

## Objetivo
Desarrollar una version funcional del juego **Buscaminas** con interfaz grafica, que sea capaz de:
1. Generar un tablero con minas colocadas de forma aleatoria
2. Permitir elegir entre tres niveles de dificultad
3. Destapar casillas y expandir automaticamente las casillas vacias
4. Marcar y desmarcar casillas con banderas
5. Llevar el tiempo de la partida y el conteo de minas restantes
6. Detectar cuando el jugador gana o pierde la partida

## Tecnologias utilizadas
El proyecto esta desarrollado en **Java** y la interfaz grafica usa **Swing**.

Principales herramientas:
- Java (JDK 16 o superior)
- Swing (`javax.swing`) y AWT para la interfaz grafica
- Github para la creacion de ramas

***Swing*** se utiliza para construir la ventana, el tablero, el cronometro y el menu del juego.
***JDK 16 o superior*** es necesario porque la clase `Posicion` esta definida como `record`.

## Patrones de diseno
- **MVC (Modelo-Vista-Controlador):** el modelo no conoce la interfaz, la vista solo dibuja y el controlador recibe las acciones del usuario.
- **Observer:** `BoardPanel`, `TimerPanel` y `MainWindow` observan a `Partida` y se actualizan cada vez que el modelo cambia.
- **Strategy:** la dificultad (filas, columnas y minas) se define con `DificultadStrategy` y sus implementaciones.

## Estructura del proyecto
```
Buscaminas/
└── src/
    ├── Main.java
    ├── modelo/        Casilla, EstadoPartida, GeneradorMinas, Observador, Partida, Posicion, Tablero
    ├── strategy/      DificultadStrategy, FacilStrategy, IntermedioStrategy, DificilStrategy
    ├── controlador/   Controlador
    └── vista/         MainWindow, BoardPanel, CellButton, TimerPanel
```

| Paquete | Clase | Funcion |
|  ---    |  ---  |   ---   |
| `modelo` | `Partida` | Logica del juego, estado y tiempo de la partida |
| `modelo` | `Tablero` | Matriz de casillas del juego |
| `modelo` | `Casilla` | Estado de una casilla (mina, bandera, descubierta, minas vecinas) |
| `modelo` | `GeneradorMinas` | Coloca las minas y calcula las minas vecinas |
| `controlador` | `Controlador` | Recibe las acciones del usuario y las envia a la partida |
| `vista` | `MainWindow` | Ventana principal con menu, contador de minas y boton de nueva partida |
| `vista` | `BoardPanel` | Cuadricula de botones que representa el tablero |
| `vista` | `CellButton` | Boton que dibuja una casilla |
| `vista` | `TimerPanel` | Cronometro de la partida |

## Requisitos
Tener instalado un **JDK 16 o superior**. Se puede comprobar con:
```bash
javac -version
```

## Instalar el proyecto
Clonar el repositorio 

```bash
git clone https://github.com/trxjo/Proyecto02_Buscaminas
cd Proyecto02_Buscaminas/   
```

## Compilar y ejecutar
Desde la carpeta que contiene `src`.

En Linux/macOS:
```bash
mkdir out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

En Windows (CMD):
```bat
mkdir out
dir /s /b src\*.java > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt
java -cp out Main
```

Tambien se puede abrir la carpeta `src` en un IDE (NetBeans, Eclipse o IntelliJ) y ejecutar la clase `Main`.

## Dificultades
| Dificultad | Tablero | Minas |
|  ---       |  ---    |  ---  |
| Facil | 9 x 9 | 10 |
| Medio | 16 x 16 | 40 |
| Dificil | 16 x 30 | 99 |

La dificultad se cambia desde el menu **Juego** y al hacerlo se inicia una partida nueva.

## Como jugar
| Accion | Resultado |
|  ---   |   ---     |
| Clic izquierdo | Destapa la casilla |
| Clic derecho | Coloca o quita una bandera |
| `F2` o boton "Nueva partida" | Inicia una partida nueva con la misma dificultad |

- Al destapar una casilla sin minas vecinas se descubren automaticamente las casillas de alrededor.
- Los numeros indican cuantas minas hay en las ocho casillas vecinas.
- El contador de la izquierda muestra las minas totales menos las banderas colocadas.
- El cronometro de la derecha empieza con la primera casilla destapada y se detiene al terminar la partida.
- **Se gana** al destapar todas las casillas que no tienen mina.
- **Se pierde** al destapar una casilla con mina; en ese momento se muestran todas las minas y las banderas mal colocadas se marcan con una `X`.

## Manejo de errores
El programa se protege ante situaciones invalidas
- Una dificultad o un controlador `null` lanzan una `IllegalArgumentException`
- Las posiciones fuera del tablero son rechazadas
- Las acciones sobre una partida ya terminada se ignoran

**Universidad Nacional Autonoma de Mexico**
**Facultad de Ciencias**
