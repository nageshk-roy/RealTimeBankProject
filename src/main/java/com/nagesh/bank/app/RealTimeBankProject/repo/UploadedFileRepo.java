package com.nagesh.bank.app.RealTimeBankProject.repo;

import com.nagesh.bank.app.RealTimeBankProject.entity.UploadedFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UploadedFileRepo extends JpaRepository<UploadedFile, Long> {
}
