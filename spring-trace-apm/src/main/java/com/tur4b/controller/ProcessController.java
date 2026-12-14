package com.tur4b.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/process")
public class ProcessController {

    @GetMapping
    public Map<String, Object> getProcessInfo() {
        ProcessHandle processHandle = ProcessHandle.current();
        ProcessHandle.Info info = processHandle.info();
        
        return Map.of(
               "processId", processHandle.pid(),
               "processInfo",
                        Map.of("user", info.user(),
                                "command", info.command(),
                               "arguments", info.arguments(),
                               "startInstant", info.startInstant(),
                               "totalCpuDuration", info.totalCpuDuration()
                        ),
               "isAlive", processHandle.isAlive(),
                "childrenPids", processHandle.children().map(ProcessHandle::pid).toList()
       );
    }
}
