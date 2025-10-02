package Homework3.Steps.BookStore;

import Homework3.Api.Books.UserApi;
import Homework3.models.Books.Response.Book;
import Homework3.models.Books.Response.BooksResponseAsList;
import io.qameta.allure.Step;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;


public class BookStoreSteps {

    @Step("Extract books response in POJO")
    public BooksResponseAsList extractResponseInPOJO() {

        return UserApi.getBooks()
                .then().statusCode(200).log().body()
                .extract().as(BooksResponseAsList.class);
    }


    @Step("Validate all book pages are less than {page}")
    public BookStoreSteps validateAllBookPagesAreLessThan(int page, BooksResponseAsList response) {
        List<Book> books = response.books();
        assertThat(books, everyItem(hasProperty("pages", lessThan(page))));

        return this;
    }


    @Step("Validate author from last index at position {index} is {bookname}")
    public BookStoreSteps validateAuthorsFromLastIndexAt(int index, String bookname, BooksResponseAsList response) {

        int size = response.books().size();

        Book secondLastBook = response.books().get(size - index);
        assertThat(secondLastBook.getAuthor(), equalTo(bookname));

        return this;
    }


}