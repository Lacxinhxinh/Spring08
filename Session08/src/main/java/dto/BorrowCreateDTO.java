package dto;

public class BorrowCreateDTO {

    @NotBlank
    private String username;

    @ExistingBookId
    private Long bookId;


}