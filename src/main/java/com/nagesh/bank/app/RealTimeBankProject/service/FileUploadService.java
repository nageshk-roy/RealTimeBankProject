package com.nagesh.bank.app.RealTimeBankProject.service;

import com.nagesh.bank.app.RealTimeBankProject.entity.UploadedFile;
import com.nagesh.bank.app.RealTimeBankProject.repo.UploadedFileRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class FileUploadService {

    private final UploadedFileRepo fileRepo;
    public FileUploadService(UploadedFileRepo fileRepo) {
            this.fileRepo = fileRepo;
    }

    public UploadedFile saveFile(MultipartFile file) throws IOException {
        UploadedFile  uploadedFile=new UploadedFile();
        uploadedFile.setFileName(file.getOriginalFilename());
        uploadedFile.setFileType(file.getContentType());
        uploadedFile.setData(file.getBytes());
        return fileRepo.save(uploadedFile);
    }

    public UploadedFile getFile(Long id) {
        return fileRepo.findById(id).orElseThrow(() -> new RuntimeException("File not found"));
    }
    public List<UploadedFile> getAllFiles() {
        return fileRepo.findAll();
    }
}