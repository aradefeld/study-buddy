package com.study.studyBuddy.repository;

import com.study.studyBuddy.entity.Term;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TermRepository extends JpaRepository<Term, Long> {

    List<Term> findByStudySetIdOrderBySortOrderAsc(Long studySetId);
}
