package com.lma.LibraryManagementApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lma.LibraryManagementApplication.entity.IssueRecord;

public interface IssueRecordRepository extends JpaRepository<IssueRecord, Long>{

}
