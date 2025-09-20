package com.rohithdev.spring_boot;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/software-engineers")
public class SoftwareEngineerController {

    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        return List.of(
            new SoftwareEngineer(1, "Rohith Eshwar S", Arrays.asList("JS", "Node", "Go", "Django", "Vue", "React")),
            new SoftwareEngineer(2, "James", Arrays.asList("MongoDB", "Express", "React", "Node"))
        );
    }
}