package com.springkafka.cab_book_driver.service;

import com.springkafka.cab_book_driver.Constant.AppConstant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class CabLocationService {

    @Autowired
    private KafkaTemplate<String , String> kafkaTemplate;


    public boolean updateLocation(String location){
        kafkaTemplate.send(AppConstant.CAB_LOCATION,location);
                return true;
    }

}
