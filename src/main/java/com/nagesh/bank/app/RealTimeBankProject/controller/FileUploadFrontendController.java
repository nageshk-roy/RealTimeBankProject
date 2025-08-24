package com.nagesh.bank.app.RealTimeBankProject.controller;


import com.nagesh.bank.app.RealTimeBankProject.entity.UploadedFile;
import com.nagesh.bank.app.RealTimeBankProject.service.FileUploadService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class FileUploadFrontendController {

    private final FileUploadService fileService;
    public FileUploadFrontendController(FileUploadService fileService) {
            this.fileService=fileService;
    }

    @GetMapping("/files")
    public String viewFiles(Model model) {
        model.addAttribute("files", fileService.getAllFiles());
        return "file-upload"; // Thymeleaf template name
    }

    @PostMapping("/files/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) throws Exception {
        UploadedFile uploadedFile = fileService.saveFile(file);
        model.addAttribute("message", "File uploaded successfully: " + uploadedFile.getFileName());
        model.addAttribute("files", fileService.getAllFiles());
        return "file-upload";
    }
}
