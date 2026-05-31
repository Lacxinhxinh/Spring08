package Service;

import dto.BookCreateDTO;
import dto.BookUpdateStockDTO;
import dto.BorrowCreateDTO;
import model.entity.Book;
import model.entity.Borrow;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;
import repository.BookRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    public Borrow createBorrow(
            BorrowCreateDTO dto
    ) {

        Borrow borrow = new Borrow();

        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        return borrowRepository.save(borrow);
    }
}