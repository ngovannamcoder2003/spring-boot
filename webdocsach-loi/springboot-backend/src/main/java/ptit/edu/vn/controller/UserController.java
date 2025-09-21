package ptit.edu.vn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ptit.edu.vn.service.file.FileService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired 
    private FileService fileService;

    @GetMapping
    public ResponseEntity<Resource> getAvatar(@RequestParam("avatar") String avatar) {            
        return ResponseEntity.ok()
        .contentType(MediaType.IMAGE_PNG)
        .body(fileService.getAvatar(avatar));
    }
}
