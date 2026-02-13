package com.example.vive01.product;

import com.example.vive01.product.dto.ProductCreateRequest;
import com.example.vive01.product.dto.ProductResponse;
import com.example.vive01.product.dto.ProductUpdateRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public String findProducts(HttpServletRequest req) {
        List<ProductResponse> products = productService.findProducts();
        req.setAttribute("models", products);
        return "product/list";
    }

    @GetMapping("/{id}")
    public String findProductById(@PathVariable Long id, HttpServletRequest req) {
        req.setAttribute("model", productService.findProductById(id));
        return "product/detail";
    }

    @GetMapping("/create-form")
    public String createForm() {
        return "product/create-form";
    }

    @PostMapping("/create")
    public String createProduct(@Valid ProductCreateRequest request, Errors errors, HttpServletRequest req) {
        if (errors.hasErrors()) {
            req.setAttribute("model", request);
            req.setAttribute("errors", errors);
            return "product/create-form";
        }

        productService.createProduct(request);
        return "redirect:/products";
    }

    @GetMapping("/{id}/update-form")
    public String updateForm(@PathVariable Long id, HttpServletRequest req) {
        req.setAttribute("model", productService.findProductById(id));
        return "product/update-form";
    }

    @PostMapping("/{id}/update")
    public String updateProduct(
            @PathVariable Long id,
            @Valid ProductUpdateRequest request,
            Errors errors,
            HttpServletRequest req
    ) {
        if (errors.hasErrors()) {
            ProductResponse current = productService.findProductById(id);
            ProductResponse model = new ProductResponse(current.id(), current.name(), request.price(), request.stock());
            req.setAttribute("model", model);
            req.setAttribute("errors", errors);
            return "product/update-form";
        }

        productService.updateProduct(id, request);
        return "redirect:/products/" + id;
    }
}

