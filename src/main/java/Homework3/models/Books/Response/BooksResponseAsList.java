package Homework3.models.Books.Response;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class BooksResponseAsList {

    private List<Book> books;

}
