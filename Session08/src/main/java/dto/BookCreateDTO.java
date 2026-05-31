package dto;

import org.springframework.web.multipart.MultipartFile;

public class BookCreateDTO {

    private String title;

    private String author;

    private Integer stock;

    private MultipartFile coverImage;


}
