package org.mrhobs;

import java.io.IOException;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);
    public static Random random = new Random();
    static String[] selectedBoxNumbers = new String[9];
    static int counterSelectedNumbers = 0;
    static int boxNumber, cboxNumber;
    static boolean tryagain = false;
    static String gameagain;


    public static void main(String[] args) throws IOException {
        char box1 = ' ', box2 = ' ', box3 = ' ';
        char box4 = ' ', box5 = ' ', box6 = ' ';
        char box7 = ' ', box8 = ' ', box9 = ' ';
        boolean check1 = false;
        boolean check2 = false;
        boolean check3 = false;
        boolean check4 = false;
        boolean check5 = false;
        boolean check6 = false;
        boolean check7 = false;
        boolean check8 = false;
        System.out.print("""
                        Salom " X O " o'yiniga hush kelibsiz
                            ╔═══╦═══╦═══╗
                            ║ 1 ║ 2 ║ 3 ║
                            ╠═══╬═══╬═══╣
                            ║ 4 ║ 5 ║ 6 ║
                            ╠═══╬═══╬═══╣
                            ║ 7 ║ 8 ║ 9 ║
                            ╚═══╩═══╩═══╝
                        Ikki odam bir biri bilan yoki Bir odam kompyuter bilan o'ynaydi.
                
                        Bitta qator yoki ustun yoki dioganalda 3 ta X yoki O qilgan o'yinchi g'alaba qiladi.
                
                        O'z belgingizni qo'yish uchun katakni raqamini kiritasiz.
                
                        Kataklar raqami yuqorida keltirilgan.
                
                        Bitta raqamni 2 marta kiritish mumkin emas.
                """);

        boolean chooseGameType = true;
        boolean selectNumber = true;
        boolean selectedAllNumbers = true;
        int playerNumber;
        do {
            System.out.print("""
                            Kompyuter bilan o'ynasangiz 1 ni bosing.
                            Ikki kishi bo'lsangiz 2 ni bosing :
                    """);
            playerNumber = scanner.nextInt();
            if (playerNumber == 1 || playerNumber == 2)
                chooseGameType = false;

        } while (chooseGameType);

        switch (playerNumber) {
            case 1 -> {
                System.out.println("\tO'yinchi X");
                do {
                    do {
                        do {
                            System.out.print("Katak raqamini kiriting :");
                            boxNumber = scanner.nextInt();
                            if (Arrays.asList(selectedBoxNumbers).contains(Integer.toString(boxNumber))) {
                                System.out.println("Bu katak oldin tanlangan");
                                selectNumber = true;
                            } else if (boxNumber == 0) {
                                selectNumber = true;
                            } else {
                                counterSelectedNumbers++;
                                selectedBoxNumbers[counterSelectedNumbers - 1] = Integer.toString(boxNumber);
                                selectNumber = false;
                            }
                        } while (selectNumber);
                        switch (boxNumber) {
                            case 1 -> {
                                box1 = 'X';
                                break;
                            }
                            case 2 -> {
                                box2 = 'X';
                                break;
                            }
                            case 3 -> {
                                box3 = 'X';
                                break;
                            }
                            case 4 -> {
                                box4 = 'X';
                                break;
                            }
                            case 5 -> {
                                box5 = 'X';
                                break;
                            }
                            case 6 -> {
                                box6 = 'X';
                                break;
                            }
                            case 7 -> {
                                box7 = 'X';
                                break;
                            }
                            case 8 -> {
                                box8 = 'X';
                                break;
                            }
                            case 9 -> {
                                box9 = 'X';
                                break;
                            }
                        }


                        System.out.printf("""
                                        ╔═══╦═══╦═══╗
                                        ║ %c ║ %c ║ %c ║
                                        ╠═══╬═══╬═══╣
                                        ║ %c ║ %c ║ %c ║
                                        ╠═══╬═══╬═══╣
                                        ║ %c ║ %c ║ %c ║
                                        ╚═══╩═══╩═══╝
                                """, box1, box2, box3, box4, box5, box6, box7, box8, box9);

                        check1 = ((box1 == 'X') && (box2 == 'X') && (box3 == 'X'));
                        check2 = ((box4 == 'X') && (box5 == 'X') && (box6 == 'X'));
                        check3 = ((box7 == 'X') && (box8 == 'X') && (box9 == 'X'));
                        check4 = ((box1 == 'X') && (box4 == 'X') && (box7 == 'X'));
                        check5 = ((box2 == 'X') && (box5 == 'X') && (box8 == 'X'));
                        check6 = ((box9 == 'X') && (box6 == 'X') && (box3 == 'X'));
                        check7 = ((box1 == 'X') && (box5 == 'X') && (box9 == 'X'));
                        check8 = ((box7 == 'X') && (box5 == 'X') && (box3 == 'X'));
                        if (check1) {
                            System.out.println("O'yinchi yutdi");
                            break;
                        } else if (check2) {
                            System.out.println("O'yinchi yutdi");
                            break;
                        } else if (check3) {
                            System.out.println("O'yinchi yutdi");
                            break;
                        } else if (check4) {
                            System.out.println("O'yinchi yutdi");
                            break;
                        } else if (check5) {
                            System.out.println("O'yinchi yutdi");
                            break;
                        } else if (check6) {
                            System.out.println("O'yinchi yutdi");
                            break;
                        } else if (check7) {
                            System.out.println("O'yinchi yutdi");
                            break;
                        } else if (check8) {
                            System.out.println("O'yinchi yutdi");
                            break;
                        }
                        if (counterSelectedNumbers == 9) {
                            System.out.println("Durrang bo'ldi");
                            break;
                        }
                        do {
                            cboxNumber = random.nextInt(9);
                            if (Arrays.asList(selectedBoxNumbers).contains(Integer.toString(cboxNumber))) {
                                selectNumber = true;
                            } else if (cboxNumber == 0) {
                                selectNumber = true;
                            } else {
                                counterSelectedNumbers++;
                                System.out.println("Komyuter tanlagan katak: " + cboxNumber);
                                selectedBoxNumbers[counterSelectedNumbers - 1] = Integer.toString(cboxNumber);
                                selectNumber = false;
                            }


                        } while (selectNumber);
                        switch (cboxNumber) {
                            case 1 -> {
                                box1 = 'O';
                                break;
                            }
                            case 2 -> {
                                box2 = 'O';
                                break;
                            }
                            case 3 -> {
                                box3 = 'O';
                                break;
                            }
                            case 4 -> {
                                box4 = 'O';
                                break;
                            }
                            case 5 -> {
                                box5 = 'O';
                                break;
                            }
                            case 6 -> {
                                box6 = 'O';
                                break;
                            }
                            case 7 -> {
                                box7 = 'O';
                                break;
                            }
                            case 8 -> {
                                box8 = 'O';
                                break;
                            }
                            case 9 -> {
                                box9 = 'O';
                                break;
                            }

                        }

                        System.out.printf("""
                                        ╔═══╦═══╦═══╗
                                        ║ %c ║ %c ║ %c ║
                                        ╠═══╬═══╬═══╣
                                        ║ %c ║ %c ║ %c ║
                                        ╠═══╬═══╬═══╣
                                        ║ %c ║ %c ║ %c ║
                                        ╚═══╩═══╩═══╝
                                """, box1, box2, box3, box4, box5, box6, box7, box8, box9);

                        check1 = ((box1 == 'O') && (box2 == 'O') && (box3 == 'O'));
                        check2 = ((box4 == 'O') && (box5 == 'O') && (box6 == 'O'));
                        check3 = ((box7 == 'O') && (box8 == 'O') && (box9 == 'O'));
                        check4 = ((box1 == 'O') && (box4 == 'O') && (box7 == 'O'));
                        check5 = ((box2 == 'O') && (box5 == 'O') && (box8 == 'O'));
                        check6 = ((box9 == 'O') && (box6 == 'O') && (box3 == 'O'));
                        check7 = ((box1 == 'O') && (box5 == 'O') && (box9 == 'O'));
                        check8 = ((box7 == 'O') && (box5 == 'O') && (box3 == 'O'));
                        if (check1) {
                            System.out.println("Kompyuter yutdi");
                            break;
                        } else if (check2) {
                            System.out.println("Kompyuter yutdi");
                            break;
                        } else if (check3) {
                            System.out.println("Kompyuter yutdi");
                            break;
                        } else if (check4) {
                            System.out.println("Kompyuter yutdi");
                            break;
                        } else if (check5) {
                            System.out.println("Kompyuter yutdi");
                            break;
                        } else if (check6) {
                            System.out.println("Kompyuter yutdi");
                            break;
                        } else if (check7) {
                            System.out.println("Kompyuter yutdi");
                            break;
                        } else if (check8) {
                            System.out.println("Kompyuter yutdi");
                            break;
                        }

                        if (counterSelectedNumbers == 9) {
                            System.out.println("Durrang bo'ldi");
                            selectedAllNumbers = false;
                        }

                    } while (selectedAllNumbers);
                    counterSelectedNumbers = 0;
                    selectedBoxNumbers = null;
                    selectedBoxNumbers = new String[9];
                    box1 = ' ';
                    box2 = ' ';
                    box3 = ' ';
                    box4 = ' ';
                    box5 = ' ';
                    box6 = ' ';
                    box7 = ' ';
                    box8 = ' ';
                    box9 = ' ';

                    System.out.println("\n\n");
                    do {
                        System.out.println("""
                                       Yana o'ynaysizmi :
                                       Ha --> Y
                                       Yo'q --> N
                                """);
                        gameagain = String.valueOf(scanner.next().charAt(0));
                        gameagain = gameagain.toUpperCase();
                        tryagain = gameagain.equals("Y");
                    } while (gameagain.equals("Y") || gameagain.equals("N"));
                } while (tryagain);

            }

            case 2 -> {
                System.out.println("\t 1-o'yinchi X");
                do {
                    do {
                        do {
                            System.out.print("1-o'yinchi Katak raqamini kiriting :");
                            boxNumber = scanner.nextInt();
                            if (Arrays.stream(selectedBoxNumbers).anyMatch(Integer.toString(boxNumber)::equals)) {
                                System.out.println("Bu katak oldin tanlangan");
                                selectNumber = true;
                            } else {
                                counterSelectedNumbers++;
                                selectedBoxNumbers[counterSelectedNumbers - 1] = Integer.toString(boxNumber);
                                selectNumber = false;
                            }
                        } while (selectNumber);

                        switch (boxNumber) {
                            case 1 -> {
                                box1 = 'X';
                                break;
                            }
                            case 2 -> {
                                box2 = 'X';
                                break;
                            }
                            case 3 -> {
                                box3 = 'X';
                                break;
                            }
                            case 4 -> {
                                box4 = 'X';
                                break;
                            }
                            case 5 -> {
                                box5 = 'X';
                                break;
                            }
                            case 6 -> {
                                box6 = 'X';
                                break;
                            }
                            case 7 -> {
                                box7 = 'X';
                                break;
                            }
                            case 8 -> {
                                box8 = 'X';
                                break;
                            }
                            case 9 -> {
                                box9 = 'X';
                                break;
                            }


                        }

                        System.out.printf("""
                                       ╔═══╦═══╦═══╗
                                       ║ %c ║ %c ║ %c ║
                                       ╠═══╬═══╬═══╣
                                       ║ %c ║ %c ║ %c ║
                                       ╠═══╬═══╬═══╣
                                       ║ %c ║ %c ║ %c ║
                                       ╚═══╩═══╩═══╝
                                """, box1, box2, box3, box4, box5, box6, box7, box8, box9);

                        check1 = ((box1 == 'X') && (box2 == 'X') && (box3 == 'X'));
                        check2 = ((box4 == 'X') && (box5 == 'X') && (box6 == 'X'));
                        check3 = ((box7 == 'X') && (box8 == 'X') && (box9 == 'X'));
                        check4 = ((box1 == 'X') && (box4 == 'X') && (box7 == 'X'));
                        check5 = ((box2 == 'X') && (box5 == 'X') && (box8 == 'X'));
                        check6 = ((box9 == 'X') && (box6 == 'X') && (box3 == 'X'));
                        check7 = ((box1 == 'X') && (box5 == 'X') && (box9 == 'X'));
                        check8 = ((box7 == 'X') && (box5 == 'X') && (box3 == 'X'));

                        if (check1) {
                            System.out.println("1-o'yinchi yutdi");
                            break;
                        } else if (check2) {
                            System.out.println("1-o'yinchi yutdi");
                            break;
                        } else if (check3) {
                            System.out.println("1-o'yinchi yutdi");
                            break;
                        } else if (check4) {
                            System.out.println("1-o'yinchi yutdi");
                            break;
                        } else if (check5) {
                            System.out.println("1-o'yinchi yutdi");
                            break;
                        } else if (check6) {
                            System.out.println("1-o'yinchi yutdi");
                            break;
                        } else if (check7) {
                            System.out.println("1-o'yinchi yutdi");
                            break;
                        } else if (check8) {
                            System.out.println("1-o'yinchi yutdi");
                            break;
                        }
                        if (counterSelectedNumbers == 9) {
                            System.out.println("Durrang bo'ldi");
                            break;
                        } else
                            selectedAllNumbers = true;
                        do {
                            System.out.print("2-o'yinchi Katak raqamini kiriting :");
                            cboxNumber = scanner.nextInt();
                            ;
                            if (Arrays.stream(selectedBoxNumbers).anyMatch(Integer.toString(cboxNumber)::equals)) {
                                selectNumber = true;
                            } else if (cboxNumber == 0) {
                                selectNumber = true;
                            } else {
                                counterSelectedNumbers++;
                                selectedBoxNumbers[counterSelectedNumbers - 1] = Integer.toString(cboxNumber);
                                selectNumber = false;
                            }


                        } while (selectNumber);


                        switch (cboxNumber) {
                            case 1 -> {

                                box1 = 'O';
                                break;
                            }
                            case 2 -> {
                                box2 = 'O';
                                break;
                            }
                            case 3 -> {
                                box3 = 'O';
                                break;
                            }
                            case 4 -> {
                                box4 = 'O';
                                break;
                            }
                            case 5 -> {
                                box5 = 'O';
                                break;
                            }
                            case 6 -> {
                                box6 = 'O';
                                break;
                            }
                            case 7 -> {
                                box7 = 'O';
                                break;
                            }
                            case 8 -> {
                                box8 = 'O';
                                break;
                            }
                            case 9 -> {
                                box9 = 'O';
                                break;
                            }

                        }
                        System.out.printf("""
                                        ╔═══╦═══╦═══╗
                                        ║ %c ║ %c ║ %c ║
                                        ╠═══╬═══╬═══╣
                                        ║ %c ║ %c ║ %c ║
                                        ╠═══╬═══╬═══╣
                                        ║ %c ║ %c ║ %c ║
                                        ╚═══╩═══╩═══╝
                                """, box1, box2, box3, box4, box5, box6, box7, box8, box9);

                        check1 = ((box1 == 'O') && (box2 == 'O') && (box3 == 'O'));
                        check2 = ((box4 == 'O') && (box5 == 'O') && (box6 == 'O'));
                        check3 = ((box7 == 'O') && (box8 == 'O') && (box9 == 'O'));
                        check4 = ((box1 == 'O') && (box4 == 'O') && (box7 == 'O'));
                        check5 = ((box2 == 'O') && (box5 == 'O') && (box8 == 'O'));
                        check6 = ((box9 == 'O') && (box6 == 'O') && (box3 == 'O'));
                        check7 = ((box1 == 'O') && (box5 == 'O') && (box9 == 'O'));
                        check8 = ((box7 == 'O') && (box5 == 'O') && (box3 == 'O'));
                        if (check1) {
                            System.out.println("2-o'yinchi yutdi");
                            break;
                        } else if (check2) {
                            System.out.println("2-o'yinchi yutdi");
                            break;
                        } else if (check3) {
                            System.out.println("2-o'yinchi yutdi");
                            break;
                        } else if (check4) {
                            System.out.println("2-o'yinchi yutdi");
                            break;
                        } else if (check5) {
                            System.out.println("2-o'yinchi yutdi");
                            break;
                        } else if (check6) {
                            System.out.println("2-o'yinchi yutdi");
                            break;
                        } else if (check7) {
                            System.out.println("2-o'yinchi yutdi");
                            break;
                        } else if (check8) {
                            System.out.println("2-o'yinchi yutdi");
                            break;
                        }
                        if (counterSelectedNumbers == 9) {
                            System.out.println("Durrang bo'ldi");
                            break;
                        } else
                            selectedAllNumbers = true;


                    } while (selectedAllNumbers);
                    counterSelectedNumbers = 0;
                    selectedBoxNumbers = null;
                    selectedBoxNumbers = new String[9];
                    box1 = ' ';
                    box2 = ' ';
                    box3 = ' ';
                    box4 = ' ';
                    box5 = ' ';
                    box6 = ' ';
                    box7 = ' ';
                    box8 = ' ';
                    box9 = ' ';

                    System.out.println("\n\n");
                    do {
                        System.out.printf("""
                                        Yana o'ynaysizmi 
                                        Ha --> Y 
                                        Yo'q --> N
                                """);
                        gameagain = String.valueOf(scanner.next().charAt(0));
                        gameagain = gameagain.toUpperCase();
                        tryagain = gameagain.equals("Y");

                    } while (gameagain.equals("Y")  || gameagain.equals("N"));

                } while (tryagain);

            }

        }
        System.out.println("O'ynaganingiz uchun raxmat");


    }

    public void checker(){

    }
}