package com.example.gvmmotor.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.gvmmotor.model.car;
import com.example.gvmmotor.service.carService;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/cars")
@CrossOrigin(origins = {
    "http://localhost:4200",
    "https://gvmmotor-frontend.vercel.app"
}, allowCredentials = "true")
public class carController {
    @Autowired
    private carService service;

    // 🔹 Add new car
    @PostMapping("/add")
    public ResponseEntity<String> addCar(@RequestBody car car) {
        service.addCar(car);
        return ResponseEntity.ok("car added successfully!");
    }

    // 🔹 Get all cars
    @GetMapping("/all")
    public List<car> getAllCars() {
        return service.getAllCars();
    }

    // 🔹 Get car by id
    @GetMapping("/{id}")
    public car getCarById(@PathVariable Long id) {
        return service.getCarById(id);
    }

    // 🔹 Update car
    @PutMapping("/edit/{id}")
    public ResponseEntity<String> updateCar(@PathVariable Long id, @RequestBody car car) {
        service.updateCar(id, car);
        return ResponseEntity.ok("car updated successfully!");
    }

    // 🔹 Delete car
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCar(@PathVariable Long id) {
        service.deleteCar(id);
        return ResponseEntity.ok("car deleted successfully!");
    }

@PostMapping("/upload-image")
public ResponseEntity<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) {
    try {
        // Save uploads in an external folder (inside project directory)
        String uploadDir = System.getProperty("user.dir") + "/frontend/gvmmotor/src/assets/";
        Path uploadPath = Paths.get(uploadDir);

        // Create directory if not exists
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Save the file
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Build the URL (this path can be stored in DB)
        String imageUrl = "/frontend/gvmmotor/src/assets/" + fileName;

        Map<String, String> response = new HashMap<>();
        response.put("filePath", imageUrl);
        System.out.println("✅ Image uploaded successfully: " + filePath);

        return ResponseEntity.ok(response);

    } catch (IOException e) {
        e.printStackTrace(); // Check terminal logs
        return ResponseEntity.status(500).body(Map.of("error", "Image upload failed"));
    }
}

    @GetMapping("/available")
    public ResponseEntity<List<car>> getAvailableCars(
            @RequestParam long startMillis,
            @RequestParam long endMillis) {

        List<car> availableCars = service.findAvailableCars(startMillis, endMillis);
        return ResponseEntity.ok(availableCars);
    }
}
