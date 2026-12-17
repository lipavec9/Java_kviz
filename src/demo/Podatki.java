package demo;

import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author lukai
 */
public class Podatki {

    public static int stevilkaVprasanja = 1;
    public static int pravilniOdgovori = 0;
    public static int napacniOdgovori = 0;
    public static boolean odgovorjen = false;
    public static long zacetniCas;
    public static long koncniCas;
    public static long trajanje;
    public static long minute;
    public static long sekunde;
    public static long preostaleSekunde;
    public static double odstotek;
    
    //izracun casa

    public static void izracunCasa() {
        trajanje = koncniCas - zacetniCas;

        sekunde = trajanje / 1000;
        minute = sekunde / 60;
        preostaleSekunde = sekunde % 60;

    }
    //izracun odstotka

    public static void izracunOdstotek() {
        odstotek = Math.round(((Podatki.pravilniOdgovori / 7.0 * 100) * 100.0) / 100.0);
    }
    
    //random vprasanja
    
    
    public static int trenutniPolozaj = 0;
    public static java.util.ArrayList<Integer> vprasanja = new java.util.ArrayList<>(); 

    public static void pripraviVprasanja() {
        vprasanja.clear();

        for (int i = 1; i <= 7; i++) {
            vprasanja.add(i);
        }
        java.util.Collections.shuffle(vprasanja);
        trenutniPolozaj = 0;

    }

    public static void odpriVprasanje() {
        int stevilka = vprasanja.get(trenutniPolozaj);

        if (izbranaTema.equals("sport")) {
            switch (stevilka) {
                case 1:
                    new Vprasanje_Sport_1().setVisible(true);
                    break;
                case 2:
                    new Vprasanje_Sport_2().setVisible(true);
                    break;
                case 3:
                    new Vprasanje_Sport_3().setVisible(true);
                    break;
                case 4:
                    new Vprasanje_Sport_4().setVisible(true);
                    break;
                case 5:
                    new Vprasanje_Sport_5().setVisible(true);
                    break;
                case 6:
                    new Vprasanje_Sport_6().setVisible(true);
                    break;
                case 7:
                    new Vprasanje_Sport_7().setVisible(true);
                    break;
            }
        } else if (izbranaTema.equals("geografija")) {
            switch (stevilka) {
                case 1:
                    new Vprasanje_Geo_1().setVisible(true);
                    break;
                case 2:
                    new Vprasanje_Geo_2().setVisible(true);
                    break;
                case 3:
                    new Vprasanje_Geo_3().setVisible(true);
                    break;
                case 4:
                    new Vprasanje_Geo_4().setVisible(true);
                    break;
                case 5:
                    new Vprasanje_Geo_5().setVisible(true);
                    break;
                case 6:
                    new Vprasanje_Geo_6().setVisible(true);
                    break;
                case 7:
                    new Vprasanje_Geo_7().setVisible(true);
                    break;

            }

        } else if (izbranaTema.equals("zivali")) {
            switch (stevilka) {
                case 1:
                    new Vprasanje_Zivali_1().setVisible(true);
                    break;
                case 2:
                    new Vprasanje_Zivali_2().setVisible(true);
                    break;
                case 3:
                    new Vprasanje_Zivali_3().setVisible(true);
                    break;
                case 4:
                    new Vprasanje_Zivali_4().setVisible(true);
                    break;
                case 5:
                    new Vprasanje_Zivali_5().setVisible(true);
                    break;
                case 6:
                    new Vprasanje_Zivali_6().setVisible(true);
                    break;
                case 7:
                    new Vprasanje_Zivali_7().setVisible(true);
                    break;
            }
        }

    }
    
    public static boolean sportOpravljen = false;
    public static boolean geoOpravljen = false;
    public static boolean zivaliOpravljen = false;

    public static void shraniStatistiko() {
        try {
            if (izbranaTema.equals("sport")) {

                java.io.FileWriter fw = new java.io.FileWriter("statistika.txt", true);
                java.io.BufferedWriter bw = new java.io.BufferedWriter(fw);

                bw.write("___________________________");
                bw.newLine();

                bw.write("Statistika športnega kviza:");
                bw.newLine();
                bw.write("_ _ _ _ _ _ _ _ _ _ _ _ _ _ ");
                bw.newLine();

                bw.write("Pravilni odgovori: " + pravilniOdgovori);
                bw.newLine();

                bw.write("Napačni odgovori: " + napacniOdgovori);
                bw.newLine();

                bw.write("Porabljen čas: " + minute + " minut in " + preostaleSekunde+ " sekund.");
                bw.newLine();

                bw.write("Odstotek uspešnosti:" + odstotek + " %");
                bw.newLine();

                bw.write("____________________________");
                bw.newLine();
                bw.newLine();

                bw.newLine();

                bw.close();

            } else if (izbranaTema.equals("geografija")) {
                java.io.FileWriter fw = new java.io.FileWriter("statistika.txt", true);
                java.io.BufferedWriter bw = new java.io.BufferedWriter(fw);

                bw.write("___________________________");
                bw.newLine();

                bw.write("Statistika geografskega kviza:");
                bw.newLine();
                bw.write("_ _ _ _ _ _ _ _ _ _ _ _ _ _ _");
                bw.newLine();

                bw.write("Pravilni odgovori: " + pravilniOdgovori);
                bw.newLine();

                bw.write("Napačni odgovori: " + napacniOdgovori);
                bw.newLine();

                bw.write("Porabljen čas: " + minute + " minut in " + preostaleSekunde+ " sekund.");
                bw.newLine();

                bw.write("Odstotek uspešnosti:" + odstotek + " %");
                bw.newLine();

                bw.write("____________________________");
                bw.newLine();
                bw.newLine();

                bw.newLine();

                bw.close();

            } else if (izbranaTema.equals("zivali")) {
                java.io.FileWriter fw = new java.io.FileWriter("statistika.txt", true);
                java.io.BufferedWriter bw = new java.io.BufferedWriter(fw);

                bw.write("___________________________");
                bw.newLine();

                bw.write("Statistika živalskega kviza:");
                bw.newLine();
                bw.write("_ _ _ _ _ _ _ _ _ _ _ _ _ _ ");
                bw.newLine();

                bw.write("Pravilni odgovori: " + pravilniOdgovori);
                bw.newLine();

                bw.write("Napačni odgovori: " + napacniOdgovori);
                bw.newLine();

                bw.write("Porabljen čas: " + minute + " minut in " + preostaleSekunde + " sekund.");
                bw.newLine();

                bw.write("Odstotek uspešnosti:" + odstotek + " %");
                bw.newLine();

                bw.write("____________________________");
                bw.newLine();
                bw.newLine();

                bw.newLine();

                bw.close();
            }

        } catch (java.io.IOException e) {
            JOptionPane.showMessageDialog(null, "Napaka pri zapisu statistike");
        }
    }
    public static String izbranaTema = "";
    
    
    
    
    
    
    
    
    
    
    

   
    

    
    
    
    
}


