package pl.edu.vistula.Project2ArtemMatyrin.product.support;

import pl.edu.vistula.Project2ArtemMatyrin.product.support.exception.ProductNotFoundException;

import java.util.function.Supplier;

public class ProductExceptionSupplier {

    public static Supplier<ProductNotFoundException> productNotFound(Long id) {
        return () -> new ProductNotFoundException(id);
    }
}
