package com.devon.controller;


import com.devon.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    @PostMapping("/upload")
    public Result uploadDemo(MultipartFile image) throws IOException {
        log.info("{} ", image);
        String fileName = UUID.randomUUID() + image.getOriginalFilename().substring(image.getOriginalFilename().lastIndexOf('.'));
        File filePath = new File("D:\\Code\\web-management\\src\\main\\resources\\upload\\" + fileName);
        image.transferTo(filePath);
        return Result.success(filePath);
    }
}
