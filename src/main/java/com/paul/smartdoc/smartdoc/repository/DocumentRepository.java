package com.paul.smartdoc.smartdoc.repository;

import com.paul.smartdoc.smartdoc.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document,Long> {

}
