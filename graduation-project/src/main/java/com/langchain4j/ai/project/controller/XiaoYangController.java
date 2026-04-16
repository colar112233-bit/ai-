package com.langchain4j.ai.project.controller;


import com.langchain4j.ai.project.assistant.XiaoYangAgent;
import com.langchain4j.ai.project.bean.ChatForm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Tag(name = "小洋")
@RestController
@RequestMapping("/xiaoyang")
public class XiaoYangController {

    @Autowired
    private XiaoYangAgent xiaoYangAgent;
    @Operation(summary = "对话")
    @PostMapping(value = "/chat", produces = "text/stream;charset=utf-8")
    public Flux<String> chat(@RequestBody ChatForm chatForm)  {
        return xiaoYangAgent.chat(chatForm.getMemoryId(), chatForm.getMessage());
    }
}
