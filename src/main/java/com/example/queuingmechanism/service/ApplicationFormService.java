package com.example.queuingmechanism.service;

import com.example.queuingmechanism.dto.ApplicationFormRequest;
import com.example.queuingmechanism.entity.ApplicationForm;
import com.example.queuingmechanism.repository.ApplicationFormRepository;
import org.springframework.stereotype.Service;

import java.util.Deque;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

@Service
public class ApplicationFormService {
    private static final int MAX_ITEMS_PER_RUN = 100;

    private final ApplicationFormRepository applicationFormRepository;
    private final Set<String> queuedOrPersistedPhones = ConcurrentHashMap.newKeySet();
    private final Deque<ApplicationFormRequest> waitingApplications = new ConcurrentLinkedDeque<>();

    public ApplicationFormService(ApplicationFormRepository applicationFormRepository) {
        this.applicationFormRepository = applicationFormRepository;
    }

    public String addApplicationFormService(ApplicationFormRequest application) {
        String phone = normalizePhone(application.getPhone());

        if (phone == null) {
            return "Phone number is required";
        }

        if (applicationFormRepository.existsByPhone(phone)) {
            return "You already submitted the form";
        }

        if (!queuedOrPersistedPhones.add(phone)) {
            return "Your application is already waiting in queue";
        }

        application.setPhone(phone);
        waitingApplications.addLast(application);
        return "Application submitted";
    }

    public void processQueuedApplications() {
        int processedCount = 0;

        while (processedCount < MAX_ITEMS_PER_RUN) {
            ApplicationFormRequest request = waitingApplications.pollFirst();
            if (request == null) {
                return;
            }

            try {
                applicationFormRepository.save(toEntity(request));
                processedCount++;
            } catch (Exception exception) {
                waitingApplications.addLast(request);
                return;
            }
        }
    }

    private ApplicationForm toEntity(ApplicationFormRequest request) {
        ApplicationForm entity = new ApplicationForm();
        entity.setName(request.getName());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setMessage(request.getMessage());
        return entity;
    }

    private String normalizePhone(String phone) {
        if (phone == null) {
            return null;
        }

        String normalizedPhone = phone.trim();
        return normalizedPhone.isEmpty() ? null : normalizedPhone;
    }
}
