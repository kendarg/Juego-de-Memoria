package com.mycompany.memoria;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane; // Importado para la pantalla final
import javax.swing.JPanel;

public class Juego {

    // Ventana
    JFrame ventana;

    // Presentación
    JPanel panelPresentacion;
    JLabel fondoPresentacion;
    JLabel botonJugar;
    JLabel fondoJuego;

    // Juego
    JPanel panelJuego;
    JLabel[][] matriz;
    int cartasVolteadas = 0;
    int filaPrimera, columnaPrimera;
    int filaSegunda, columnaSegunda;
    boolean bloqueado = false;
    int[][] mat;
    String[] animales = {"dog", "cat", "tiger", "elephant", "frog", "duck", "pig", "giraffe", "rabbit"};

    // NUEVAS VARIABLES PARA TIEMPO Y CONTROL
    long tiempoInicio;
    int parejasEncontradas = 0;
    final int TOTAL_PAREJAS = 9;


    public Juego() {

        // Ventana
        ventana = new JFrame("Juego de Inglés");
        ventana.setSize(2600, 1000);
        ventana.setLayout(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);

       //panel Principal
        panelPresentacion = new JPanel();
        panelPresentacion.setBounds(0, 0, 2600, 1000);
        panelPresentacion.setLayout(null);

        fondoPresentacion = new JLabel();
        fondoPresentacion.setBounds(0, 0, 2600, 1000);
        fondoPresentacion.setIcon(
                new ImageIcon("src/main/resources/imagenes/fondo.png")
        );

        //boton
        botonJugar = new JLabel();
        botonJugar.setBounds(800, 400, 275, 110);
        botonJugar.setIcon(
                new ImageIcon("src/main/resources/imagenes/start.png")
        );

        // panel de Juego
        panelPresentacion.add(botonJugar);
        panelPresentacion.add(fondoPresentacion);

       
        panelJuego = new JPanel();
        panelJuego.setBounds(0, 0, 2600, 1000);
        panelJuego.setLayout(null);
        panelJuego.setVisible(false);
        
        //fondo
        fondoJuego = new JLabel();
        fondoJuego.setBounds(0, 0, 2600, 1000);
        fondoJuego.setIcon(
             new ImageIcon("src/main/resources/imagenes/fondo.png")
            );

        matriz = new JLabel[3][6];
        mat = new int[3][6];

        aleatorio();
        crearTablero();

        // Agregamos el fondo del juego al final para que no tape las cartas
        panelJuego.add(fondoJuego);

        ventana.add(panelJuego);
        ventana.add(panelPresentacion);

       
        botonJugar.addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {

                panelPresentacion.setVisible(false);
                panelJuego.setVisible(true);
                // INICIA EL CRONÓMETRO AL DAR CLIC EN START
                tiempoInicio = System.currentTimeMillis(); 

            }
        });

        ventana.setVisible(true);
    }
    
    //Busqueda de imagenes
    public String obtenerRutaImagen(int numeroMatriz) {
        if (numeroMatriz < 9) {
            String nombreAnimal = animales[numeroMatriz];
            return "src/main/resources/imagenes/" + nombreAnimal + ".png";
        } 
        else {
            int indiceOriginal = numeroMatriz - 9;
            String nombreAnimal = animales[indiceOriginal];
            return "src/main/resources/imagenes/" + nombreAnimal + "_text.png";
        }
    }


    public void aleatorio() {
        int[] parejas = {
            0, 1, 2, 3, 4, 5, 6, 7, 8,     
            9, 10, 11, 12, 13, 14, 15, 16, 17
        };

        Random random = new Random();

        for (int i = 0; i < parejas.length; i++) {
            int posicion = random.nextInt(parejas.length);
            int aux = parejas[i];
            parejas[i] = parejas[posicion];
            parejas[posicion] = aux;
        }

        int indice = 0;

        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 6; columna++) {
                mat[fila][columna] = parejas[indice];
                indice++;
            }
        }
    }


    public void crearTablero() {
        int x = 25;
        int y = 80;

        for (int fila = 0; fila < 3; fila++) {
            x = 25;

            for (int columna = 0; columna < 6; columna++) {
                final int f = fila;
                final int c = columna;

                matriz[fila][columna] = new JLabel();
                matriz[fila][columna].setBounds(x, y, 309, 209);

                matriz[fila][columna].setIcon(
                        new ImageIcon("src/main/resources/imagenes/reverso.png")
                );

                // clic para cada carta
                matriz[fila][columna].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        if (bloqueado || cartasVolteadas >= 2) return;

                        if (cartasVolteadas == 0) {
                            filaPrimera = f;
                            columnaPrimera = c;
                            
                            matriz[f][c].setIcon(new ImageIcon(obtenerRutaImagen(mat[f][c])));
                            cartasVolteadas = 1;
                        } 
                        else if (cartasVolteadas == 1 && (f != filaPrimera || c != columnaPrimera)) {
                            filaSegunda = f;
                            columnaSegunda = c;
                            
                            matriz[f][c].setIcon(new ImageIcon(obtenerRutaImagen(mat[f][c])));
                            cartasVolteadas = 2;
                            
                            comprobarPareja();
                        }
                    }
                });

                panelJuego.add(matriz[fila][columna]);
                x += 310; 
            }
            y += 250; 
        }
    }

    // Comprobación de parejas
    public void comprobarPareja() {
        int valor1 = mat[filaPrimera][columnaPrimera];
        int valor2 = mat[filaSegunda][columnaSegunda];

        if (Math.abs(valor1 - valor2) == 9) {
            // Pareja correcta: se remueven los eventos de clic
            matriz[filaPrimera][columnaPrimera].removeMouseListener(matriz[filaPrimera][columnaPrimera].getMouseListeners()[0]);
            matriz[filaSegunda][columnaSegunda].removeMouseListener(matriz[filaSegunda][columnaSegunda].getMouseListeners()[0]);
            
            cartasVolteadas = 0;
            
            // INCREMENTAR PAREJAS Y VERIFICAR FINAL
            parejasEncontradas++;
            if (parejasEncontradas == TOTAL_PAREJAS) {
                long tiempoFinal = System.currentTimeMillis();
                long tiempoTotalSegundos = (tiempoFinal - tiempoInicio) / 1000;
                
                // Mostrar pantalla de finalización
                JOptionPane.showMessageDialog(ventana, 
                    """
                    Bien echo encontraste todos los pares  mira los nombres.
                    Tiempo tomado: """ + tiempoTotalSegundos + " segundos.", 
                    "El juego termino", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } else {
            // Pareja incorrecta: se bloquea el tablero y se ocultan después de 1 segundo
            bloqueado = true;
            
            new Thread(() -> {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
                
                matriz[filaPrimera][columnaPrimera].setIcon(new ImageIcon("src/main/resources/imagenes/reverso.png"));
                matriz[filaSegunda][columnaSegunda].setIcon(new ImageIcon("src/main/resources/imagenes/reverso.png"));
                
                cartasVolteadas = 0;
                bloqueado = false;
            }).start();
        }
    }
}

