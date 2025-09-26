import java.io.*;
import java.util.Scanner;

public class Part3 {

    public static void do_part3() {
        Scanner keyB = new Scanner(System.in);
        String[] filename = {"Cartoons_Comics_Books.csv.ser", "Hobbies_Collectibles_Books.csv.ser", "Movies_TV.csv.ser", "Music_Radio_Books.csv.ser", "Nostalgia_Eclectic_Books.csv.ser", "Old_Time_Radio.csv.ser", "Sports_Sports_Memorabilia.csv.ser", "Trains_Planes_Automobiles.csv.ser"};
        int[] bookCount = new int[filename.length];  // To keep track of book counts for each file

        // Pass 1: Count the number of books in each file to initialize arrBBB properly
        for (int i = 0; i < filename.length; i++) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename[i]))) {
                while (true) {
                    try {
                        ois.readObject(); // Just read the book to count
                        bookCount[i]++; // Increase count for this file
                    } catch (EOFException e) {
                        break; // End of file reached
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("File " + filename[i] + " not found.");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error reading from file: " + filename[i]);
            }
        }

        // Initialize the 2D array with each row length based on bookCount
        Book[][] arrBBB = new Book[filename.length][];
        for (int i = 0; i < filename.length; i++) {
            arrBBB[i] = new Book[bookCount[i]]; // Initialize each row to the count of books in each file
        }

        // Pass 2: Populate arrBBB with books from each file
        for (int i = 0; i < filename.length; i++) {
            int index = 0;
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename[i]))) {
                while (true) {
                    try {
                        Book book = (Book) ois.readObject(); // Read the book object
                        arrBBB[i][index++] = book; // Add to the correct row and column
                    } catch (EOFException e) {
                        break; // End of file reached
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("File " + filename[i] + " not found.");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error reading from file: " + filename[i]);
            }
        }


        String choice = "";
        int filechoice = 0;
        int index=0;

        while (!choice.equalsIgnoreCase("x")) {
            System.out.print("-----" +
                    "\n Main Menu" +
                    "\n-----" +
                    "\nv View the selected file " + filename[filechoice] + " (" + bookCount[filechoice] + " records)" +
                    "\ns Select a file to view" +
                    "\nx Exit" +
                    "\n-----" +
                    "\n\n Enter your choice: ");
            choice = keyB.next();

            switch (choice) {

                case "v" :

                    System.out.println("viewing: " + filename[filechoice] + " (" + bookCount[filechoice] + " records)");
                    System.out.println("What is the index of the books you want to see");
                    int choiceb = keyB.nextInt();
                    if (choiceb == 0)
                        break;
                    else if (choiceb == 1 || choiceb == -1) {
                        if (index > 0 && index <= bookCount[filechoice]) {
                            System.out.println(arrBBB[filechoice][index-1]);
                        } else {
                            System.out.println("Invalid index");
                        }
                    } else if ( choiceb > 1) {
                        int nmbindex = choiceb -1;
                        for (int i = 0; i <= nmbindex; i++) {
                            if (index < bookCount[filechoice]) {
                                System.out.println(arrBBB[filechoice][index++]);
                            } else {
                                System.out.println("EOF has been reached");
                                break;
                            }
                        }

                    } else if ( choiceb < -1) {
                        int nmbindex = Math.abs(choiceb) -1;
                        for (int i = 0; i <= nmbindex; i++) {
                            if (index > 0) {
                                System.out.println(arrBBB[filechoice][--index]);
                            } else {
                                System.out.println("BOF has been reached");
                                break;
                            }
                        }

                    }
                    break;
                case "s" :
                    System.out.print("-----" +
                            "\nFile Sub-Menu" +
                            "\n-----" +
                            "\n 1 " + filename[0] + " (" + bookCount[0] + " records)" +
                            "\n 2 " + filename[1] + " (" + bookCount[1] + " records)" +
                            "\n 3 " + filename[2] + " (" + bookCount[2] + " records)" +
                            "\n 4 " + filename[3] + " (" + bookCount[3] + " records)" +
                            "\n 5 " + filename[4] + " (" + bookCount[4] + " records)" +
                            "\n 6 " + filename[5] + " (" + bookCount[5] + " records)" +
                            "\n 7 " + filename[6] + " (" + bookCount[6] + " records)" +
                            "\n 8 " + filename[7] + " (" + bookCount[7] + " records)" +
                            "\n 9 Exit" +
                            "\n-----" +
                            "\n\nEnter your choice: ");
                    int filechoice22 = keyB.nextInt();
                    if (filechoice22 == 9)
                        break;
                    filechoice = filechoice22-1;
                    index = 0;
                    break;

                case "x":
                    System.exit(0);
            }
        }










    }
}
