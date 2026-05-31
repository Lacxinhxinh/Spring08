package Controller;

import Service.BorrowService;
import dto.BorrowCreateDTO;
import model.entity.Borrow;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping
    public ResponseEntity<Borrow> createBorrow(
            @Valid @RequestBody BorrowCreateDTO dto
    ) {

        Borrow borrow = borrowService.createBorrow(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(borrow);
    }
}