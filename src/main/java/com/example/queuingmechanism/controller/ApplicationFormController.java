package com.example.queuingmechanism.controller;

import com.example.queuingmechanism.dto.ApplicationFormRequest;
import com.example.queuingmechanism.service.ApplicationFormService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/application-form")
public class ApplicationFormController {
    private final ApplicationFormService applicationFormService;

//    public ApplicationFormController(ApplicationFormService applicationFormService){
//        this.applicationFormService = applicationFormService;
//    }

    @PostMapping
    public String addApplicationFormController(@RequestBody ApplicationFormRequest application){
        return applicationFormService.addApplicationFormService(application);
    }
}
