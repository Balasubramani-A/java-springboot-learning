package com.balu.service;

import com.balu.repo.LaptopRepository;
import com.balu.model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {

    @Autowired
    private LaptopRepository repo;

    public void addLaptop(Laptop lap) {
        repo.save(lap);
    }



//    public isGoodForProgramming(Laptop lap){
//        return true;
//    }
}
