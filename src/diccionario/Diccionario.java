/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diccionario;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author JesusFloresTemahuay
 */
public class Diccionario {

    private static final HashMap<String, String> diccionary
            = new HashMap<>();
    private int questions[];

    public Diccionario() {

        diccionary.put("el", "the");
        diccionary.put("de", "of");
        diccionary.put("que", "that");
        diccionary.put("y", "and");
        diccionary.put("a", "to");
        diccionary.put("en", "in");
        diccionary.put("un", "a");
        diccionary.put("ser", "to be");
        diccionary.put("se", "oneself");
        diccionary.put("no", "no");
        diccionary.put("haber", "to have");
        diccionary.put("por", "for");
        diccionary.put("con", "with");
        diccionary.put("su", "his/her");
        diccionary.put("para", "for");
        diccionary.put("como", "like");
        diccionary.put("estar", "to be");
        diccionary.put("tener", "to have");
        diccionary.put("le", "to him/her");
        diccionary.put("lo", "it");
        diccionary.put("todo", "everything");
        diccionary.put("pero", "but");
        diccionary.put("más", "more");
        diccionary.put("hacer", "to do");
        diccionary.put("o", "or");
        diccionary.put("poder", "to be able to");
        diccionary.put("decir", "to say");
        diccionary.put("este", "this");
        diccionary.put("ir", "to go");
        diccionary.put("otro", "other");
        diccionary.put("ese", "that");
        diccionary.put("la", "the");
        diccionary.put("sí", "yes");
        diccionary.put("me", "me");
        diccionary.put("ya", "already");
        diccionary.put("ver", "to see");
        diccionary.put("porque", "because");
        diccionary.put("dar", "to give");
        diccionary.put("cuando", "when");
        diccionary.put("él", "he");
        diccionary.put("muy", "very");
        diccionary.put("sin", "without");
        diccionary.put("vez", "time");
        diccionary.put("mucho", "much");
        diccionary.put("saber", "to know");
        diccionary.put("qué", "what");
        diccionary.put("que", "what");
        diccionary.put("sobre", "on/about");
        diccionary.put("mi", "my");
        diccionary.put("al", "to the");
        diccionary.put("cual", "which");
        diccionary.put("su", "your");
        diccionary.put("nos", "us");
        diccionary.put("ni", "nor");
        diccionary.put("parte", "part");
        diccionary.put("tanto", "so much");
        diccionary.put("donde", "where");
        diccionary.put("después", "after");
        diccionary.put("despues", "after");
        diccionary.put("tú", "you");
        diccionary.put("tu", "you");

        questions = new int[5];
        Random r = new Random();

        startApp();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        new Diccionario();
    }

    private void startApp() {
        Scanner scanner = new Scanner(System.in);

        while (mainMenu() != 2) {
            System.out.println("Generando palabras aleatorias:");

            int oks = 0;
            String word;
            for (int i = 0; i < questions.length; i++) {
                System.out.println("Palabra numero " + (i + 1) + "/ 5");
                word = getRandWord();
                System.out.println(word);
                System.out.println("Su respesta es: ");
                String resp = scanner.nextLine();

                if (resp.equalsIgnoreCase(diccionary.get(word))) {
                    System.out.println("Correcto!");
                    oks++;
                } else {
                    System.out.println("Mal, muy mal.");
                    System.out.println("La respuesta correcta es:" + diccionary.get(word));
                }
            }
            sumary(oks);
        }
        System.out.println("Hsta Pronto.");
    }

    private int mainMenu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Seleccione una opciom:");
        System.out.println("1.- Parabras sorpresa");
        System.out.println("2.- Salir");
        return scanner.nextInt();
    }

    private String getRandWord() {
        Random r = new Random();
        int n = r.nextInt(diccionary.size());
        String word = "";
        int count = 0;
        for (Map.Entry<String, String> entrada : diccionary.entrySet()) {
            if (count == n) {
                word = entrada.getKey();
            }
            count++;
        }
        return word;
    }

    private void sumary(int oks) {
        System.out.println(
                "Ha contestado " + oks
                + " de 5 palabras");
    }

}
