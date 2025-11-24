
import java.util.Scanner;
import java.util.Random;

/*
------------------------------------------------------------
Exercici: Escapa de la Mansió Embruixada 🎃
------------------------------------------------------------
Descripció:
Crea un programa en Java que simule un joc de Halloween en la consola.
El jugador està atrapat en una mansió embruixada i ha de trobar l’eixida
abans que s’acaben els passos.

Requisits:
- Mostrar un missatge inicial indicant la situació.
- El jugador té 5 passos per trobar l’eixida.
- En cada pas, ha de triar entre dues portes: esquerra (1) o dreta (2).
- Utilitzar estructures de control:
    * if / if-else: per comprovar si l’elecció és correcta.
    * while: per repetir el joc mentre queden passos i no haja escapat.
    * do-while: per validar que l’entrada siga 1 o 2.
- Si el jugador tria la porta correcta, guanya i escapa.
- Si es queda sense passos, perd i queda atrapat en la mansió.
------------------------------------------------------------
*/

import java.util.Scanner;
import java.util.Random;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int pasos = 5;
        boolean salidaEncontrada = false;


        System.out.println("🎃 Bienvenido a la Mansión Embrujada 🎃");
        System.out.println("Tienes 5 pasos para encontrar la salida...Buena suerte!");
        System.out.println();



        while (pasos>0 && !salidaEncontrada){

            int eleccio;

        do{
            System.out.println("Puerta izquierda (1) o Puerta derecha (2)?: ");
            eleccio = sc.nextInt();


        }while (eleccio != 1 && eleccio != 2);
            System.out.println();
            int portaCorrectaAlAzar = rand.nextInt(2) + 1;


        if (eleccio == portaCorrectaAlAzar){
            System.out.println("¡Has encontrado la salida! Escapas de la mansión!");
            salidaEncontrada = true;

            }else {
                pasos--;
                System.out.println("👻 ¡Un fantasma te asusta! Te quedan " + pasos + " pasos.");
                salidaEncontrada = false;
            }
}

        // Si no ha encontrado la salida...
        if (!salidaEncontrada) {
            System.out.println("💀 Se acabaron los pasos... La mansión te atrapa para siempre.");
        }

        sc.close();
    }
}
