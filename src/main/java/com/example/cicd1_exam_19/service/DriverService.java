package com.example.cicd1_exam_19.service;


import com.example.cicd1_exam_19.errorhandling.BookingNotFoundException;
import com.example.cicd1_exam_19.errorhandling.DuplicateRegNumberException;
import com.example.cicd1_exam_19.errorhandling.InvalidBookingException;
import com.example.cicd1_exam_19.model.Drivers;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DriverService {
    
    private final List<Drivers> store = new ArrayList<>();
    
    
    public Optional<Drivers> findByReg(String Reg) {
        
        for(Drivers D : store){
            if(D.getRegNum().equals(Reg)){
                return Optional.of(D);
            }
        }

        throw new InvalidBookingException("invalid booking");
    }


    public Drivers create(Drivers D){

        if(findByReg(D.getRegNum()).isPresent()){

            throw new DuplicateRegNumberException("User already exists");
        }

        else {
            store.add(D);
            return D;
        }

    }

    public Optional <Drivers> update (Drivers D){

        Optional<Drivers> maybe = findByReg(D.getRegNum());

        if(maybe.isPresent()){

            Drivers update = maybe.get();
            update.setDriverName(D.getDriverName());
            update.setEmail(D.getEmail());
            return Optional.of(update);
        }
        else{
            throw new BookingNotFoundException("The Driver with Reg Does not exist");
        }

        }

        public Optional <Drivers> deleteByReg(String Reg) {

            for (Drivers D : store) {
                if (D.getRegNum().equals(Reg)) {
                    store.remove(D);
                    return Optional.of(D);
                }

            }
            return Optional.empty();
        }
}


