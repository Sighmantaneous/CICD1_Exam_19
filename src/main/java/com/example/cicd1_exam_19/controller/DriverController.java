package com.example.cicd1_exam_19.controller;


import com.example.cicd1_exam_19.model.Drivers;
import com.example.cicd1_exam_19.service.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping
public class DriverController {

   private final DriverService service;


    public DriverController(DriverService service) {
        this.service = service;
    }


    @PostMapping("/bookings")
    public ResponseEntity<Drivers> bookings (@PathVariable @Valid Drivers D ){

      //  Drivers created = service.create();
       return ResponseEntity.notFound().build();



    }

    @GetMapping("/bookings/{regNumber")
    public ResponseEntity <Drivers> RegBookingFind (@PathVariable @Valid String Reg){

        Optional <Drivers> maybe = service.findByReg(Reg);

        if(maybe.isPresent()){

            return ResponseEntity.ok(maybe.get());
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/bookings/{RegNum}")
    public ResponseEntity <Drivers> update (@PathVariable @Valid Drivers D){

        Optional <Drivers> maybe = service.update(D);

        if(maybe.isPresent()){

            return ResponseEntity.ok(maybe.get());
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/booking/{RegNum}")
    public ResponseEntity <Drivers> delete (@PathVariable @ Valid String Reg){

        Optional <Drivers> maybe = service.findByReg(Reg);
        if(maybe.isPresent()){
            service.deleteByReg(Reg);
            return ResponseEntity.noContent().build();

        }else{
            return ResponseEntity.notFound().build();
        }
    }




}
