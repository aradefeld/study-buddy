package com.study.studyBuddy.service;

import com.study.studyBuddy.dto.*;
import com.study.studyBuddy.entity.StudySet;
import com.study.studyBuddy.entity.Term;
import com.study.studyBuddy.repository.StudySetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class StudySetService {

    private final StudySetRepository studySetRepository;

    public StudySetService(StudySetRepository studySetRepository) {
        this.studySetRepository = studySetRepository;
    }

    @Transactional(readOnly = true)
    public List<StudySetSummaryResponse> findAll() {
        return studySetRepository.findAll().stream()
            .map(this::toSummary)
            .toList();
    }

    @Transactional(readOnly = true)
    public StudySetResponse findById(Long id) {
        StudySet set = studySetRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Study set not found: " + id));
        return toDetail(set);
    }

    @Transactional
    public StudySetResponse create(CreateStudySetRequest request) {
        StudySet set = new StudySet();
        set.setTitle(request.title());
        set.setDescription(request.description());
        OffsetDateTime now = OffsetDateTime.now();
        set.setCreatedAt(now);
        set.setUpdatedAt(now);

        for (int i = 0; i < request.terms().size(); i++) {
            TermRequest termRequest = request.terms().get(i);
            Term term = new Term();
            term.setStudySet(set);
            term.setQuestion(termRequest.question());
            term.setAnswer(termRequest.answer());
            term.setSortOrder(
                termRequest.sortOrder() != null ? termRequest.sortOrder() : i
            );
            set.getTerms().add(term);
        }

        return toDetail(studySetRepository.save(set));
    }

    private StudySetSummaryResponse toSummary(StudySet set) {
        return new StudySetSummaryResponse(
            set.getId(),
            set.getTitle(),
            set.getDescription(),
            set.getCreatedAt(),
            set.getUpdatedAt()
        );
    }

    private StudySetResponse toDetail(StudySet set) {
        List<TermResponse> terms = set.getTerms().stream()
            .map(this::toTermResponse)
            .toList();

        return new StudySetResponse(
            set.getId(),
            set.getTitle(),
            set.getDescription(),
            set.getCreatedAt(),
            set.getUpdatedAt(),
            terms
        );
    }

    private TermResponse toTermResponse(Term term) {
        return new TermResponse(
            term.getId(),
            term.getQuestion(),
            term.getAnswer(),
            term.getSortOrder()
        );
    }
}
