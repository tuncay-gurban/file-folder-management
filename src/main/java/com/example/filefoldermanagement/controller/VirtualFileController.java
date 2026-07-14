package com.example.filefoldermanagement.controller;

import com.example.filefoldermanagement.dto.FileRequest;
import com.example.filefoldermanagement.service.VirtualFileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class VirtualFileController {
    private final VirtualFileService service;

    @PostMapping("/folder")
    public ResponseEntity<Boolean> createFolder(@RequestBody String yol) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createFolder(yol));
    }

    @PostMapping("/file")
    public ResponseEntity<Boolean> createFile(@RequestBody FileRequest request) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createFile(request.getYol(), request.getContent()));
    }

    @DeleteMapping("/file")
    public ResponseEntity<Boolean> delete(@RequestParam String yol) throws IOException {
        return ResponseEntity.ok(service.delete(yol));
    }

    @GetMapping
    public ResponseEntity<String> getTree() {
        return ResponseEntity.ok(service.tree());
    }

    @GetMapping("/search")
    public ResponseEntity<List<String>> findByName(@RequestParam String name) {
        return ResponseEntity.ok(service.search(name));
    }

    @GetMapping("/read")
    public ResponseEntity<String> readFile(@RequestParam String yol) throws IOException{
        return ResponseEntity.ok(service.read(yol));
    }

    @PostMapping("/copy")
    public ResponseEntity<Boolean> copy(@RequestParam String menbeYol,
                                        @RequestParam String hedefYol) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.copy(menbeYol, hedefYol));
    }


    @PutMapping("/rename")
    public ResponseEntity<Boolean> rename(@RequestParam String menbeYol,
                                          @RequestParam String hedefYol) throws IOException {
        return ResponseEntity.ok(service.rename(menbeYol, hedefYol));
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> info(@RequestParam String yol) throws IOException {
        return ResponseEntity.ok(service.info(yol));
    }

}
