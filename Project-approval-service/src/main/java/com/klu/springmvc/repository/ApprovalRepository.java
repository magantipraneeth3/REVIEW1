package com.klu.springmvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.springmvc.entity.Approval;

public interface ApprovalRepository extends JpaRepository<Approval, Long> {

}