package com.nagesh.bank.app.RealTimeBankProject.controller;

import com.nagesh.bank.app.RealTimeBankProject.entity.UploadedFile;
import com.nagesh.bank.app.RealTimeBankProject.service.FileUploadService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    private final FileUploadService fileService;
    public FileUploadController(FileUploadService fileService) {
        this.fileService=fileService;
    }

    // Upload file
    @PostMapping("/upload")
    public UploadedFile uploadFile(@RequestParam("file") MultipartFile file) throws Exception {
        return fileService.saveFile(file);
    }

    // Download file
    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long id) {
        UploadedFile file = fileService.getFile(id);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(file.getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFileName() + "\"")
                .body(file.getData());
    }
}