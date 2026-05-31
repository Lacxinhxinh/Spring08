package dto;

import com.jayway.jsonpath.internal.function.numeric.Min;

public class BookUpdateStockDTO {

    @Min(value = 0, message = "Stock must be a non-negative integer")
    private Integer stock;

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
