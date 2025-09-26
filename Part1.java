import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

class TooManyFieldsException extends Exception {
    public TooManyFieldsException() {
        super("Too many fields in the record.");
    }
}
class TooFewFieldsException extends Exception {
    public TooFewFieldsException() {
        super("Too few fields in the record.");
    }
}
class MissingFieldException extends Exception {
    public MissingFieldException() {
        super("A required field is missing in the record.");
    }

}
class UnknownGenreException extends Exception {
    public UnknownGenreException() {
        super("Unknown genre specified in the record.");
    }
}

public class Part1 {

    public static void do_part1() {

        String[] filename = null;
        // Getting all the names of the files
        try {
            Scanner sc = new Scanner(new FileInputStream("Comp249_F24_Assg2/part1_input_file_names.txt"));
            filename = new String[sc.nextInt()];
            sc.nextLine();  // Move scanner to the next line after reading integer
            for (int i = 0; i < filename.length; i++) {
                filename[i] = sc.nextLine();
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not open input file for reading. Please check if file exists.");
            System.out.println("Program will terminate.");
            System.exit(0);
        }

        // Loop through each file in filename
        for (int z = 0; z < filename.length; z++) {
            try {
                Scanner sc = new Scanner(new FileInputStream("Comp249_F24_Assg2/" + filename[z]));
                String str;
                String[] title = new String[100];  // Allocate enough space for book titles
                String[] partsQuote = new String[100];  // Allocate space for field parts
                int nmbofBooks = 0;

                // Process each line in the file
                while (sc.hasNextLine()) {
                    str = sc.nextLine();
                    nmbofBooks++;

                    try {
                        String[] titleDet = str.split("\"");
                        if (titleDet.length < 2) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        String titlepart = titleDet[1];
                        String remainingPart = str.substring(str.indexOf("\"", str.indexOf("\"") + 1) + 1);

                        String[] fields = remainingPart.split(",");
                        fields[0] = titlepart;

                        for (int i = 1 ; i<fields.length; i++) {
                            if (fields[i].equalsIgnoreCase("")) {
                                throw new MissingFieldException();
                            }
                        }

                        if (fields.length < 6) {
                            throw new TooFewFieldsException();
                        } else if (fields.length > 6) {
                            throw new TooManyFieldsException();
                        } else {
                            switch (fields[fields.length - 2]) {
                                case "CCB":
                                    PrintWriter pw = new PrintWriter(new FileOutputStream("Cartoons_Comics_Books.csv", true), true);
                                    pw.println(str);
                                    pw.close();
                                    break;

                                case "HCB":
                                    PrintWriter pw2 = new PrintWriter(new FileOutputStream("Hobbies_Collectibles_Books.csv", true), true);
                                    pw2.println(str);
                                    pw2.close();
                                    break;

                                case "MTV":
                                    PrintWriter pw3 = new PrintWriter(new FileOutputStream("Movies_TV.csv", true), true);
                                    pw3.println(str);
                                    pw3.close();
                                    break;

                                case "MRB":
                                    PrintWriter pw4 = new PrintWriter(new FileOutputStream("Music_Radio_Books.csv", true), true);
                                    pw4.println(str);
                                    pw4.close();
                                    break;

                                case "NEB":
                                    PrintWriter pw5 = new PrintWriter(new FileOutputStream("Nostalgia_Eclectic_Books.csv", true), true);
                                    pw5.println(str);
                                    pw5.close();
                                    break;

                                case "OTR":
                                    PrintWriter pw6 = new PrintWriter(new FileOutputStream("Old_Time_Radio.csv", true), true);
                                    pw6.println(str);
                                    pw6.close();
                                    break;

                                case "SSM":
                                    PrintWriter pw7 = new PrintWriter(new FileOutputStream("Sports_Sports_Memorabilia.csv", true), true);
                                    pw7.println(str);
                                    pw7.close();
                                    break;

                                case "TPA":
                                    PrintWriter pw8 = new PrintWriter(new FileOutputStream("Trains_Planes_Automobiles.csv", true), true);
                                    pw8.println(str);
                                    pw8.close();
                                    break;

                                default:
                                    throw new UnknownGenreException();
                            }
                        }

                    } catch (ArrayIndexOutOfBoundsException e) { //the one without the ""
                        try {
                            String[] titleDet = str.split(",");

                            if (titleDet.length < 6) {
                                throw new TooFewFieldsException();
                            } else if (titleDet.length > 6) {
                                throw new TooManyFieldsException();
                            } else {
                                switch (titleDet[titleDet.length - 2]) {
                                    case "CCB":
                                        PrintWriter pw = new PrintWriter(new FileOutputStream("Cartoons_Comics_Books.csv", true), true);
                                        pw.println(str);
                                        pw.close();
                                        break;

                                    case "HCB":
                                        PrintWriter pw2 = new PrintWriter(new FileOutputStream("Hobbies_Collectibles_Books.csv", true), true);
                                        pw2.println(str);
                                        pw2.close();
                                        break;

                                    case "MTV":
                                        PrintWriter pw3 = new PrintWriter(new FileOutputStream("Movies_TV.csv", true), true);
                                        pw3.println(str);
                                        pw3.close();
                                        break;

                                    case "MRB":
                                        PrintWriter pw4 = new PrintWriter(new FileOutputStream("Music_Radio_Books.csv", true), true);
                                        pw4.println(str);
                                        pw4.close();
                                        break;

                                    case "NEB":
                                        PrintWriter pw5 = new PrintWriter(new FileOutputStream("Nostalgia_Eclectic_Books.csv", true), true);
                                        pw5.println(str);
                                        pw5.close();
                                        break;

                                    case "OTR":
                                        PrintWriter pw6 = new PrintWriter(new FileOutputStream("Old_Time_Radio.csv", true), true);
                                        pw6.println(str);
                                        pw6.close();
                                        break;

                                    case "SSM":
                                        PrintWriter pw7 = new PrintWriter(new FileOutputStream("Sports_Sports_Memorabilia.csv", true), true);
                                        pw7.println(str);
                                        pw7.close();
                                        break;

                                    case "TPA":
                                        PrintWriter pw8 = new PrintWriter(new FileOutputStream("Trains_Planes_Automobiles.csv", true), true);
                                        pw8.println(str);
                                        pw8.close();
                                        break;

                                    default:
                                        throw new UnknownGenreException();
                                }
                            }
                            for (int i = 0; i < titleDet.length; i++) {
                                if (titleDet[i].equalsIgnoreCase("")) {
                                    throw new MissingFieldException();
                                }
                            }
                        } catch (TooFewFieldsException | TooManyFieldsException | MissingFieldException | UnknownGenreException  ee) {
                            try (PrintWriter pw = new PrintWriter(new FileOutputStream("syntax_error_file.txt", true), true)) {
                                pw.println("Syntax error in file: " + filename[z]);
                                pw.println("====================");
                                pw.println("Error: " + ee.getMessage());
                                pw.println("Record: " + str);
                                pw.close();
                            } catch (FileNotFoundException eeee) {
                                System.out.println("Error writing to syntax error file.");
                            }
                        }

                    } catch (TooFewFieldsException | TooManyFieldsException | MissingFieldException | UnknownGenreException e) {
                        try (PrintWriter pw = new PrintWriter(new FileOutputStream("syntax_error_file.txt", true), true)) {
                            pw.println("Syntax error in file: " + filename[z]);
                            pw.println("====================");
                            pw.println("Error: " + e.getMessage());
                            pw.println("Record: " + str);
                            pw.close();
                        } catch (FileNotFoundException eeee) {
                            System.out.println("Error writing to syntax error file.");
                        }
                    }
                }
                sc.close();

            } catch (FileNotFoundException e) {
                System.out.println("Could not open input file for reading. " + filename[z] + " Please check if file exists and if there is data.");

            }
        }
    }

}