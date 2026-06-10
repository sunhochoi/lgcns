package com.lgcns.jpadsl.post;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/post")
public class PostController {
    public String getFolderName() {
        return "자유게시판";
    }
}
