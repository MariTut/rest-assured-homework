package Data.models.Books.Response;

import java.util.List;
import lombok.*;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class BooksResponseAsList {

    private  List<Book> books;

}
