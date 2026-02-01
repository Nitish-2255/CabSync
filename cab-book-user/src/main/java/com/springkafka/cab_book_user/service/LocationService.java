package com.springkafka.cab_book_user.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class LocationService {



// user group from application properties
    @KafkaListener(topics = "Cab-location",groupId="user-group")


    //location come from kafka listener
    public void cabLocation(String location){
        System.out.println(location);

    }

}
