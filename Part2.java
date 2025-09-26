import java.io.*;
import java.util.Scanner;

class Book implements Serializable {
    protected String title;
    protected String authors;
    protected double price;
    protected String isbn;
    protected String genre;
    protected int year;
    static int nmb;
    static int[] bookCount;
    static Book[] arrB ;

    public Book() {
        title = "";
        authors = "";
        price = 0.0;
        isbn = "";
        genre = "";
        year = 0;
    }
    public Book (String t, String a, double pr, String i, String g, int y) {
        title = t;
        authors = a;
        price = pr;
        isbn = i;
        genre = g;
        year = y;
    }

    public String getTitle() {
        return title;
    }
    public String getAuthors() {
        return authors;
    }
    public double getPrice() {
        return price;
    }
    public String getIsbn() {
        return isbn;
    }
    public String getGenre() {
        return genre;
    }
    public int getYear() {
        return year;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthors(String authors) {
        this.authors = authors;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;
        Book book = (Book) o;
        return this.title.equalsIgnoreCase(book.title) && this.authors.equalsIgnoreCase(book.authors) && this.price == book.price && this.isbn.equalsIgnoreCase(book.isbn) && this.genre.equalsIgnoreCase(book.genre) && this.year == book.year;
    }

    public String toString() {
        return "The title of the book is: " + title + ", the author is: " + authors + ", the price is: " + price + ", the isbn is: " + isbn + ", the genre is: " + genre + ", the year is: " + year;
    }


}

class BadIsbn10Exception extends Exception {
    public BadIsbn10Exception() {
        super("Bad ISBN-10");
    }
}
class BadIsbn13Exception extends Exception {
    public BadIsbn13Exception() {
        super("Bad ISBN-13");
    }
}
class BadPriceException extends Exception {
    public BadPriceException() {
        super("Bad price");
    }

}
class BadYearException extends Exception {
    public BadYearException() {
        super("Bad year");
    }
}

public class Part2 extends Book {

    public static void do_part2() {


        String[] filename = {"Cartoons_Comics_Books.csv", "Hobbies_Collectibles_Books.csv", "Movies_TV.csv", "Music_Radio_Books.csv", "Nostalgia_Eclectic_Books.csv", "Old_Time_Radio.csv", "Sports_Sports_Memorabilia.csv", "Trains_Planes_Automobiles.csv"};
        String str = "";
        Book book = null;
        int counter = 0;


        //COUTING THE NUMBER OF BOOKS
        for (int i = 0; i<filename.length; i++) {
            try {
                Scanner sc = new Scanner(new FileInputStream(filename[i]));
                while (sc.hasNextLine()) {
                    str = sc.nextLine();
                    counter++;
                }

            } catch (FileNotFoundException e) {
                System.out.println("File could not be opened");
            }
        }

        arrB = new Book[counter]; // Use the actual count instead of hardcoded 122
        int index = 0;
        bookCount = new int[filename.length];


        //GETTING EACH LINE FROM EACH FILE AND MAKING IT A BOOK OBJECT
        for (int i=0; i<filename.length; i++) {
            int fileBookCount = 0; // Track books for current file
            try {
                Scanner sc = new Scanner(new FileInputStream(filename[i]));
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("semantic_error_file.txt"));
                ObjectOutputStream ooss = new ObjectOutputStream(new FileOutputStream(filename[i] + ".ser"));


                while (sc.hasNextLine()) {
                    str = sc.nextLine();

                    if (str.charAt(0) == '\"') {
                        String[] titleDet = str.split("\"");
                        String titlepart = titleDet[1];
                        String remainingPart = str.substring(titleDet[1].length() + 2);

                        String[] fields = remainingPart.split(",");
                        fields[0] = titlepart;

                        double price = Double.parseDouble(fields[2]);
                        int year = Integer.parseInt(fields[5]);
                        book = new Book(fields[0], fields[1], price, fields[3], fields[4], year);

                        try {
                            if (book.year < 1995 || book.year > 2010) {
                                throw new BadYearException();
                            }
                        } catch (BadYearException e) {
                            oos.writeUTF("semantic error in file: " + filename[i]);
                            oos.writeUTF("======================");
                            oos.writeUTF("Error: " + e.getMessage());
                            oos.writeObject(book);
                        }

                        try {
                            if (book.price < 0) {
                                throw new BadPriceException();
                            }
                        } catch (BadPriceException e) {
                            oos.writeUTF("semantic error in file: " + filename[i]);
                            oos.writeUTF("======================");
                            oos.writeUTF("Error: " + e.getMessage());
                            oos.writeObject(book);
                        }


                        switch (book.isbn.length()) { // ISBN
                            case 10:
                                try {
                                    long ISBN = Long.parseLong(book.isbn);

                                    if (ISBN % 11 == 0) {
                                        nmb++;
                                        fileBookCount++;
                                        ooss.writeObject(book);
                                        arrB[index++] = book;

                                    } else {
                                        throw new BadIsbn10Exception();
                                    }
                                } catch (NumberFormatException | BadIsbn10Exception e) {
                                    oos.writeUTF("semantic error in file: " + filename[i]);
                                    oos.writeUTF("======================");
                                    oos.writeUTF("Error: " + e.getMessage());
                                    oos.writeObject(book);
                                }
                                break;
                            case 13:
                                try {
                                    long ISBN = Long.parseLong(book.isbn);

                                    if (ISBN % 13 == 0) {
                                        nmb++;
                                        fileBookCount++;
                                        ooss.writeObject(book);
                                        arrB[index++] = book;

                                    } else {
                                        throw new BadIsbn13Exception();
                                    }
                                } catch (NumberFormatException |  BadIsbn13Exception e) {
                                    oos.writeUTF("semantic error in file: " + filename[i]);
                                    oos.writeUTF("======================");
                                    oos.writeUTF("Error: " + e.getMessage());
                                    oos.writeObject(book);
                                }

                                break;
                        }

                    } else { //WITHOUT THE GUILLEMETS
                        String[] titleDet2 = str.split(",");
                        double price = Double.parseDouble(titleDet2[2]);
                        int year = Integer.parseInt(titleDet2[5]);
                        book = new Book(titleDet2[0], titleDet2[1], price, titleDet2[3], titleDet2[4], year);


                        try {
                            if (book.year < 1995 || book.year > 2010) {
                                throw new BadYearException();
                            }
                        } catch (BadYearException e) {
                            oos.writeUTF("semantic error in file: " + filename[i]);
                            oos.writeUTF("======================");
                            oos.writeUTF("Error: " + e.getMessage());
                            oos.writeObject(book);
                        }

                        try {
                            if (book.price < 0) {
                                throw new BadPriceException();
                            }
                        } catch (BadPriceException e) {
                            oos.writeUTF("semantic error in file: " + filename[i]);
                            oos.writeUTF("======================");
                            oos.writeUTF("Error: " + e.getMessage());
                            oos.writeObject(book);
                        }

                        switch (book.isbn.length()) { // ISBN
                            case 10:
                                try {
                                    long ISBN = Long.parseLong(book.isbn);

                                    if (ISBN % 11 == 0) {
                                        nmb++;
                                        fileBookCount++;
                                        ooss.writeObject(book);
                                        arrB[index++] = book;

                                    } else {
                                        throw new BadIsbn10Exception();
                                    }
                                } catch (NumberFormatException | BadIsbn10Exception e) {
                                    oos.writeUTF("semantic error in file: " + filename[i]);
                                    oos.writeUTF("======================");
                                    oos.writeUTF("Error: " + e.getMessage());
                                    oos.writeObject(book);
                                }
                                break;
                            case 13:
                                try {
                                    long ISBN = Long.parseLong(book.isbn);

                                    if (ISBN % 13 == 0) {
                                        nmb++;
                                        fileBookCount++;
                                        ooss.writeObject(book);
                                        arrB[index++] = book;

                                    } else {
                                        throw new BadIsbn13Exception();
                                    }
                                } catch (NumberFormatException |  BadIsbn13Exception e) {
                                    oos.writeUTF("semantic error in file: " + filename[i]);
                                    oos.writeUTF("======================");
                                    oos.writeUTF("Error: " + e.getMessage());
                                    oos.writeObject(book);
                                }

                                break;
                        }


                    }

                }
                bookCount[i] = fileBookCount; // Store the number of records loaded from this file
                sc.close();
                oos.close();
                ooss.close();
            } catch (FileNotFoundException e) {
                System.out.println("File could not be opened");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }

}

