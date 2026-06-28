package com.example.demo.service;

import com.example.demo.model.Guide;
import com.example.demo.repository.GuideRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GuideService {

    private final GuideRepository guideRepository;

    public GuideService(GuideRepository guideRepository) {
        this.guideRepository = guideRepository;
    }

    public Guide createGuide(Guide guide) {
        return guideRepository.save(guide);
    }

    public List<Guide> getAllGuides() {
        return guideRepository.findAll();
    }

    public Optional<Guide> getGuideById(Long id) {
        return guideRepository.findById(id);
    }

    public void deleteGuide(Long id) {
        guideRepository.deleteById(id);
    }

    public List<Guide> getGuidesByLanguage(String language) {
        return guideRepository.findAll().stream()
                .filter(guide -> guide.getLanguage().equalsIgnoreCase(language))
                .collect(Collectors.toList());
    }
}