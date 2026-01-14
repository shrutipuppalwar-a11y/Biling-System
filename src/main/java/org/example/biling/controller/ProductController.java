package org.example.biling.controller;

import ch.qos.logback.core.joran.spi.HttpUtil;
import org.example.biling.exception.ResourceNotFound;
import org.example.biling.model.Product;
import org.example.biling.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static ch.qos.logback.core.joran.spi.HttpUtil.RequestMethod.*;


@RestController
    @RequestMapping("/products")
    public class ProductController {
        private ProductService service;

        public ProductController(ProductService productService){

            this.service = productService;
        }

        //    @GetMapping
        @RequestMapping(method = RequestMethod.GET)
//  @GetMapping -> @RequestMapping(method = RequestMethod.GET)
        public ResponseEntity<List<Product>> getAll(){
            try {
                return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
            } catch (Exception e) {
                return ResponseEntity.badRequest().build();
            }
        }

        //    @PostMapping -> @RequestMapping(method = RequestMethod.POST)
        //    @PostMapping
        @RequestMapping(method = RequestMethod.POST)
        public ResponseEntity<Product> createProduct(@RequestBody Product product){

            return new  ResponseEntity<>(service.createProduct(product),HttpStatus.CREATED);

        }

        @GetMapping("/{id}")
        public ResponseEntity<Product> getById(@PathVariable Integer id){
            try {
                return new ResponseEntity<>(service.findById(id), HttpStatus.OK);
            }catch (ResourceNotFound e){
                return ResponseEntity.badRequest().build();
            }
        }

        @DeleteMapping("{id}")
        public ResponseEntity<Product> deleteById(@PathVariable Integer id){
            try {
                return new ResponseEntity<>(service.deleteById(id), HttpStatus.OK);
            }catch (ResourceNotFound e){
                return ResponseEntity.badRequest().build();
            }
        }

        @PutMapping("{id}")
        public ResponseEntity<Product> updateById(@PathVariable Integer id, @RequestBody Product p){
            try {
                return ResponseEntity.ok(service.updateProduct(id,p));
            }catch (ResourceNotFound e){
                return ResponseEntity.notFound().build();
            }
        }
}
