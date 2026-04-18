package com.example.queuingmechanism.schedular;

import com.example.queuingmechanism.service.ApplicationFormService;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class QueueProcessor {

    private final ApplicationFormService service;

//    public QueueProcessor(ApplicationFormService service) {
//        this.service = service;
//    }

    @Scheduled(fixedRate = 5000) // Run for every 5 seconds.
    public void processQueue() {
        service.processQueuedApplications();
    }
}

