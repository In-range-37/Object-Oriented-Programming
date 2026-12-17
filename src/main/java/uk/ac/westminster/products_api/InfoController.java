package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {
    @Operation(summary = "Get a description of the application")
    @GetMapping("/info")
    public String info(){
        return "This is the Products API application.";
    }
// added this line to indicate finalised task
}
