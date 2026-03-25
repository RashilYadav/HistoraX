package com.museum.service;

import com.museum.model.KnowledgeTriple;
import com.museum.repository.KnowledgeTripleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QAService {

    @Autowired
    private KnowledgeTripleRepository repository;

    // Simple graph logic: Extract subject and predicate to find the object
    public String answerQuestion(String subject, String question) {
        // String l = KnowledgeTriple.getSubject();
        String lowerQ = question.toLowerCase();

        // Determine the predicate based on the question
        String predicateMatch = "";
        if (lowerQ.contains("material") || lowerQ.contains("made of")) {
            predicateMatch = "material";
        } else if (lowerQ.contains("condition") || lowerQ.contains("how is it now") || lowerQ.contains("how was it")) {
            predicateMatch = "condition";
        } else if (lowerQ.contains("actor") || lowerQ.contains("who made") || lowerQ.contains("maker")
                || lowerQ.contains("creator")) {
            predicateMatch = "actor";
        } else if (lowerQ.contains("description") || lowerQ.contains("what is")) {
            predicateMatch = "description";
        } else if (lowerQ.contains("place") || lowerQ.contains("where is")) {
            predicateMatch = "place";
        } else if (lowerQ.contains("event") || lowerQ.contains("when")) {
            predicateMatch = "event";
        } else if (lowerQ.contains("city") || lowerQ.contains("where")) {
            predicateMatch = "city";
        } else if (lowerQ.contains("rights") || lowerQ.contains("ownership")) {
            predicateMatch = "rights";
        } else if (lowerQ.contains("legality") || lowerQ.contains("legalbody")) {
            predicateMatch = "legal_body";
        } else {
            return "I'm sorry, I don't know the answer to that question about " + subject
                    + ". Try asking about its material, condition, actor, description, or place.";
        }

        List<KnowledgeTriple> triples = repository.findBySubjectIgnoreCaseAndPredicateIgnoreCase(subject,
                predicateMatch);

        if (!triples.isEmpty()) {
            return triples.get(0).getObject();
        }

        return "I could not find information about the " + predicateMatch + " of " + subject
                + " in my knowledge graph.";
    }
}
