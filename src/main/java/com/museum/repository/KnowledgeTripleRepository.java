package com.museum.repository;

import com.museum.model.KnowledgeTriple;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KnowledgeTripleRepository extends Neo4jRepository<KnowledgeTriple, Long> {
    List<KnowledgeTriple> findBySubjectIgnoreCaseAndPredicateIgnoreCase(String subject, String predicate);
    List<KnowledgeTriple> findBySubjectIgnoreCase(String subject);
}
