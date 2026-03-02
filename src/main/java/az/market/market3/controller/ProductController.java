package az.market.market3.controller;

import az.market.market3.dto.DTOMapper;
import az.market.market3.dto.ProductCreateDTO;
import az.market.market3.dto.ProductDTO;
import az.market.market3.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import az.market.market3.repository.ProductRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductRepository productRepository;

    @PostMapping
    public ProductDTO create(@RequestBody ProductCreateDTO request) {
        Product product = Product.builder()
                .name(request.getName())
                .price(request.getPrice())
                .stock(request.getStock())
                .build();
        productRepository.save(product);
        return DTOMapper.toProductDTO(product);
    }

    @GetMapping
    public List<ProductDTO> getAll() {
        return productRepository.findAll()
                .stream()
                .map(DTOMapper::toProductDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ProductDTO getById(@PathVariable Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product tapılmadı"));
        return DTOMapper.toProductDTO(product);
    }
}


