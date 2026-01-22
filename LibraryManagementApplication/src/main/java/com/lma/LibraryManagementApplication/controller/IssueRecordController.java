package com.lma.LibraryManagementApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lma.LibraryManagementApplication.entity.IssueRecord;
import com.lma.LibraryManagementApplication.service.IssueRecordService;

@RestController
@RequestMapping("/issuerecords")
public class IssueRecordController {

    @Autowired
    private IssueRecordService issueRecordService;

    // Only ADMIN can issue book
    @PostMapping("/issuethebook/{bookId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IssueRecord> issueTheBook(
            @PathVariable Long bookId) {

        return ResponseEntity.ok(
                issueRecordService.issueTheBook(bookId)
        );
    }

    // USER can return book
    @PostMapping("/returnbook/{issuerecordId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<IssueRecord> returnTheBook(
            @PathVariable Long issuerecordId) {

        return ResponseEntity.ok(
                issueRecordService.returnTheBook(issuerecordId)
        );
    }
}

