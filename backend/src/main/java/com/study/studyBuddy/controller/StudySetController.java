package com.study.studyBuddy.controller;

import com.study.studyBuddy.dto.CreateStudySetRequest;
import com.study.studyBuddy.dto.StudySetResponse;
import com.study.studyBuddy.dto.StudySetSummaryResponse;
import com.study.studyBuddy.service.StudySetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sets")
public class StudySetController {

    private final StudySetService studySetService;

    public StudySetController(StudySetService studySetService) {
        this.studySetService = studySetService;
    }

    @GetMapping
    public List<StudySetSummaryResponse> list() {
        return studySetService.findAll();
    }

    @GetMapping("/{id}")
    public StudySetResponse get(@PathVariable Long id) {
        return studySetService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudySetResponse create(@Valid @RequestBody CreateStudySetRequest request) {
        return studySetService.create(request);
    }
}
