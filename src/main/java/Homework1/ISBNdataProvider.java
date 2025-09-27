package Homework1;

import org.testng.annotations.DataProvider;
import java.util.List;
import java.util.Map;

public class ISBNdataProvider {

    private final GetBooksSteps1 getBooksSteps = new GetBooksSteps1();

    @DataProvider(name = "Homework1.ISBNdataProvider")
    public Object[][] provideISBNData() {
        List<Map<String, Object>> books = getBooksSteps.getBooks();

        return new Object[][]{
                {extractBookISBNUsingIndex(books, 0), extractBookAuthorUsingIndex(books, 0)},
                {extractBookISBNUsingIndex(books, 1), extractBookAuthorUsingIndex(books, 1)},
                {extractBookISBNUsingIndex(books, 2), extractBookAuthorUsingIndex(books, 2)},
                {extractBookISBNUsingIndex(books, 3), extractBookAuthorUsingIndex(books, 3)},
                {extractBookISBNUsingIndex(books, 4), extractBookAuthorUsingIndex(books, 4)},
                {extractBookISBNUsingIndex(books, 5), extractBookAuthorUsingIndex(books, 5)},
                {extractBookISBNUsingIndex(books, 6), extractBookAuthorUsingIndex(books, 6)},
                {extractBookISBNUsingIndex(books, 7), extractBookAuthorUsingIndex(books, 7)},

        };


//        შეიძლებოდა ლუპის გამოყენებაც მაგრამ პირობა უშუალოდ ინდექსებს გვთხოვდა
//        for (int i = 0; i < books.size(); i++) {
//            String isbn = extractBookISBNUsingIndex(books, i);
//            String author = extractBookAuthorUsingIndex(books, i);
//            data[i][0] = isbn;
//            data[i][1] = author;
//        }
    }

    private String extractBookISBNUsingIndex(List<Map<String, Object>> books, int index) {
        return (String) books.get(index).get("isbn");
    }

    // ვალიდაციის გასაკეთებლად ასევე წამოვიღე წიგნის ავტორიც
    private String extractBookAuthorUsingIndex(List<Map<String, Object>> books, int index) {
        return (String) books.get(index).get("author");
    }
}