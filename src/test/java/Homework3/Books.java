package Homework3;

import Homework3.Steps.BookStore.BookStoreSteps;
import Homework3.models.Books.Response.BooksResponseAsList;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static Homework3.Constants.BooksConstants.AUTHOR_MARIJN_HAVERBEKE;
import static Homework3.Constants.BooksConstants.AUTHOR_NICHOLAS_ZAKAS;


public class Books {
    BookStoreSteps bookStoreSteps = new BookStoreSteps();


    @Test
    @Story("Validate Homework3.Books")
    @Description("Test book pages and validate authors from last index")
    public void TestingBooks() {

        BooksResponseAsList response = bookStoreSteps.extractResponseInPOJO();
        bookStoreSteps.validateAllBookPagesAreLessThan(1000, response)
                .validateAuthorsFromLastIndexAt(1, AUTHOR_NICHOLAS_ZAKAS, response)
                .validateAuthorsFromLastIndexAt(2, AUTHOR_MARIJN_HAVERBEKE, response);

    }


}