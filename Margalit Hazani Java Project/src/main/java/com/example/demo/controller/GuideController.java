package com.example.demo.controller;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Guide;
import com.example.demo.service.GuideService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/guides")
public class GuideController {

    private final GuideService guideService;

    public GuideController(GuideService guideService) {
        this.guideService = guideService;
    }

    @PostMapping
    public Guide createGuide(@RequestBody Guide guide) {
        return guideService.createGuide(guide);
    }

    @GetMapping
    public List<Guide> getAllGuides() {
        return guideService.getAllGuides();
    }

    @GetMapping("/{id}")
    public Guide getGuideById(@PathVariable Long id) {
        return guideService.getGuideById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Guide not found with id: " + id));
    }

    @DeleteMapping("/{id}")
    public String deleteGuide(@PathVariable Long id) {
        guideService.deleteGuide(id);
        return "Guide deleted successfully!";
    }


    @GetMapping("/filter")
    public List<Guide> getGuidesByLanguage(@RequestParam String language) {
        return guideService.getGuidesByLanguage(language);
    }
}