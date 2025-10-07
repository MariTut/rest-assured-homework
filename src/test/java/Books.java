import Data.models.Books.Response.BooksResponseAsList;
import Steps.BookStore.BookStoreSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static Constants.BooksConstants.AUTHOR_MARIJN_HAVERBEKE;
import static Constants.BooksConstants.AUTHOR_NICHOLAS_ZAKAS;


public class Books {
  BookStoreSteps bookStoreSteps =new BookStoreSteps();


  @Test
  @Story("Validate Books")
  @Description("Test book pages and validate authors from last index")
  public void TestingBooks(){

    BooksResponseAsList response= bookStoreSteps.extractResponseInPOJO();
    bookStoreSteps. validateAllBookPagesAreLessThan(1000,response)
            .validateAuthorsFromLastIndexAt(1,AUTHOR_NICHOLAS_ZAKAS,response)
            .validateAuthorsFromLastIndexAt(2,AUTHOR_MARIJN_HAVERBEKE,response);

  }




}