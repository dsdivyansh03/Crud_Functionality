package com.example.blog.controller;

import com.example.blog.Entity.CrudEntity;
import com.example.blog.Service.endpointService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/crud")
public class endpointcontroller {

    @Autowired
    private endpointService endpointService;


    @GetMapping
    public List<CrudEntity> getAllEndPoints(){
        return endpointService.getAllEndPoint();
    }

    @PostMapping
    public CrudEntity createEndpoint(@RequestBody CrudEntity crudEntity){
        return endpointService.createEndPoint(crudEntity);
    }
    @DeleteMapping("/{id}")
    public String DeleteEndpoint(@PathVariable Long id){
        endpointService.deleteEndpoint(id);
        return "endpoint with id " + id + " deleted successfully";
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEndpoint(@PathVariable Long id, @RequestBody CrudEntity crudEntity){
        CrudEntity updated = endpointService.updateEndpoint(id, crudEntity);

        if(updated != null ){
            return ResponseEntity.ok(updated);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Endpoint with id" + id + " not found");
        }
    }

}
