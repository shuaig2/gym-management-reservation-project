package com.gym.appointment.service;

import com.gym.appointment.entity.Announcement;
import com.gym.appointment.entity.Course;
import com.gym.appointment.entity.Equipment;
import com.gym.appointment.entity.User;
import com.gym.appointment.repository.AnnouncementRepository;
import com.gym.appointment.repository.CourseRepository;
import com.gym.appointment.repository.EquipmentRepository;
import com.gym.appointment.repository.UserRepository;
import com.gym.appointment.util.PasswordUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final AnnouncementRepository announcementRepository;
    private final EquipmentRepository equipmentRepository;

    public DataInitializer(UserRepository userRepository,
                           CourseRepository courseRepository,
                           AnnouncementRepository announcementRepository,
                           EquipmentRepository equipmentRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.announcementRepository = announcementRepository;
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public void run(String... args) {
        initAdmin();
        initSampleCourses();
        initAnnouncements();
        initEquipment();
        normalizeExistingContentToEnglish();
    }

    private void initAdmin() {
        if (userRepository.findByUsername("admin").isPresent()) {
            return;
        }
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(PasswordUtil.encode("123456"));
        admin.setRealName("System Administrator");
        admin.setPhone("13800000000");
        admin.setRole("ADMIN");
        admin.setEnabled(true);
        userRepository.save(admin);
    }

    private void initSampleCourses() {
        if (courseRepository.count() > 0) {
            return;
        }
        courseRepository.save(buildCourse("Sunrise Mobility Flow", "Lena Foster", "A low-impact mobility session focused on posture and flexibility.",
                LocalDate.now().plusDays(1), LocalTime.of(7, 30), LocalTime.of(8, 20), 18, "Studio A"));
        courseRepository.save(buildCourse("Power Cycle Sprint", "Marcus Lee", "A high-energy interval ride designed for cardio performance.",
                LocalDate.now().plusDays(2), LocalTime.of(18, 30), LocalTime.of(19, 20), 16, "Cycling Lab"));
        courseRepository.save(buildCourse("Core Stability Lab", "Sophia Hart", "Core training for balance, stability and injury prevention.",
                LocalDate.now().plusDays(3), LocalTime.of(17, 0), LocalTime.of(17, 50), 20, "Strength Hall"));
    }

    private Course buildCourse(String name, String coach, String description, LocalDate date,
                               LocalTime start, LocalTime end, int capacity, String location) {
        Course course = new Course();
        course.setName(name);
        course.setCoachName(coach);
        course.setDescription(description);
        course.setCourseDate(date);
        course.setStartTime(start);
        course.setEndTime(end);
        course.setCapacity(capacity);
        course.setLocation(location);
        course.setStatus("OPEN");
        return course;
    }

    private void initAnnouncements() {
        if (announcementRepository.count() > 0) {
            return;
        }
        Announcement announcement = new Announcement();
        announcement.setTitle("Online Booking Center Is Live");
        announcement.setContent("Members can now reserve classes and training equipment online, review upcoming bookings, and manage their schedule in one place.");
        announcement.setPublishTime(LocalDateTime.now());
        announcementRepository.save(announcement);
    }

    private void initEquipment() {
        if (equipmentRepository.count() > 0) {
            return;
        }
        equipmentRepository.save(buildEquipment("Bench Press Rack", "Strength", "Competition-style rack for heavy chest and upper-body training.", "/equipment-images/bench-press-rack.png", "Strength Zone", "06:00-22:00", 3));
        equipmentRepository.save(buildEquipment("Smith Machine", "Strength", "Guided bar path setup ideal for solo lifting and accessory work.", "/equipment-images/smith-machine.png", "Performance Bay", "06:00-22:00", 2));
        equipmentRepository.save(buildEquipment("Concept2 Rower", "Cardio", "Rowing machine for interval conditioning and endurance sessions.", "/equipment-images/concept2-rower.png", "Cardio Deck", "06:00-22:00", 4));
        equipmentRepository.save(buildEquipment("Cable Functional Station", "Functional", "Dual-pulley station for mobility, rehab and functional strength.", "/equipment-images/cable-functional-station.png", "Functional Turf", "08:00-21:00", 2));
    }

    private Equipment buildEquipment(String name, String category, String description, String imageUrl,
                                     String location, String availabilityWindow, int quantity) {
        Equipment equipment = new Equipment();
        equipment.setName(name);
        equipment.setCategory(category);
        equipment.setDescription(description);
        equipment.setImageUrl(imageUrl);
        equipment.setLocation(location);
        equipment.setAvailabilityWindow(availabilityWindow);
        equipment.setQuantity(quantity);
        equipment.setStatus("ACTIVE");
        return equipment;
    }

    private void normalizeExistingContentToEnglish() {
        normalizeAdminProfile();
        normalizeAnnouncements();
        normalizeCourses();
        normalizeEquipment();
    }

    private void normalizeAdminProfile() {
        userRepository.findByUsername("admin").ifPresent(admin -> {
            if (containsNonAscii(admin.getRealName())) {
                admin.setRealName("System Administrator");
                userRepository.save(admin);
            }
        });
    }

    private void normalizeAnnouncements() {
        List<Announcement> announcements = announcementRepository.findAll().stream()
                .sorted(Comparator.comparing(Announcement::getId))
                .toList();
        for (int i = 0; i < announcements.size(); i++) {
            Announcement announcement = announcements.get(i);
            if (!containsNonAscii(announcement.getTitle()) && !containsNonAscii(announcement.getContent())) {
                continue;
            }
            if (i == 0) {
                announcement.setTitle("Online Booking Center Is Live");
                announcement.setContent("Members can now reserve classes and training equipment online, review upcoming bookings, and manage their schedule in one place.");
            } else {
                announcement.setTitle("Facility Service Update " + i);
                announcement.setContent("This announcement has been normalized to English content so the interface remains fully English across the system.");
            }
            announcementRepository.save(announcement);
        }
    }

    private void normalizeCourses() {
        List<Course> courses = courseRepository.findAll().stream()
                .sorted(Comparator.comparing(Course::getId))
                .toList();
        for (int i = 0; i < courses.size(); i++) {
            Course course = courses.get(i);
            if (!containsNonAscii(course.getName())
                    && !containsNonAscii(course.getCoachName())
                    && !containsNonAscii(course.getDescription())
                    && !containsNonAscii(course.getLocation())) {
                continue;
            }
            applyEnglishCourseTemplate(course, i);
            courseRepository.save(course);
        }
    }

    private void applyEnglishCourseTemplate(Course course, int index) {
        switch (index % 4) {
            case 0 -> {
                course.setName("Sunrise Mobility Flow");
                course.setCoachName("Lena Foster");
                course.setDescription("A low-impact mobility session focused on posture and flexibility.");
                course.setLocation("Studio A");
            }
            case 1 -> {
                course.setName("Power Cycle Sprint");
                course.setCoachName("Marcus Lee");
                course.setDescription("A high-energy interval ride designed for cardio performance.");
                course.setLocation("Cycling Lab");
            }
            case 2 -> {
                course.setName("Core Stability Lab");
                course.setCoachName("Sophia Hart");
                course.setDescription("Core training for balance, stability and injury prevention.");
                course.setLocation("Strength Hall");
            }
            default -> {
                course.setName("Strength Fundamentals");
                course.setCoachName("Daniel Brooks");
                course.setDescription("An introductory strength session covering movement quality and technique.");
                course.setLocation("Training Deck");
            }
        }
    }

    private void normalizeEquipment() {
        List<Equipment> equipmentList = equipmentRepository.findAll().stream()
                .sorted(Comparator.comparing(Equipment::getId))
                .toList();
        for (int i = 0; i < equipmentList.size(); i++) {
            Equipment equipment = equipmentList.get(i);
            boolean hasNonAsciiContent = containsNonAscii(equipment.getName())
                    || containsNonAscii(equipment.getCategory())
                    || containsNonAscii(equipment.getDescription())
                    || containsNonAscii(equipment.getLocation())
                    || containsNonAscii(equipment.getAvailabilityWindow());

            if (hasNonAsciiContent) {
                applyEnglishEquipmentTemplate(equipment, i);
                equipmentRepository.save(equipment);
                continue;
            }

            if (equipment.getImageUrl() == null || equipment.getImageUrl().isBlank()) {
                equipment.setImageUrl(defaultEquipmentImage(equipment.getName(), i));
                equipmentRepository.save(equipment);
                continue;
            }

            if (requiresImagePathNormalization(equipment.getImageUrl())) {
                equipment.setImageUrl(defaultEquipmentImage(equipment.getName(), i));
                equipmentRepository.save(equipment);
            }
        }
    }

    private void applyEnglishEquipmentTemplate(Equipment equipment, int index) {
        switch (index % 4) {
            case 0 -> {
                equipment.setName("Bench Press Rack");
                equipment.setCategory("Strength");
                equipment.setDescription("Competition-style rack for heavy chest and upper-body training.");
                equipment.setImageUrl("/equipment-images/bench-press-rack.png");
                equipment.setLocation("Strength Zone");
                equipment.setAvailabilityWindow("06:00-22:00");
            }
            case 1 -> {
                equipment.setName("Smith Machine");
                equipment.setCategory("Strength");
                equipment.setDescription("Guided bar path setup ideal for solo lifting and accessory work.");
                equipment.setImageUrl("/equipment-images/smith-machine.png");
                equipment.setLocation("Performance Bay");
                equipment.setAvailabilityWindow("06:00-22:00");
            }
            case 2 -> {
                equipment.setName("Concept2 Rower");
                equipment.setCategory("Cardio");
                equipment.setDescription("Rowing machine for interval conditioning and endurance sessions.");
                equipment.setImageUrl("/equipment-images/concept2-rower.png");
                equipment.setLocation("Cardio Deck");
                equipment.setAvailabilityWindow("06:00-22:00");
            }
            default -> {
                equipment.setName("Cable Functional Station");
                equipment.setCategory("Functional");
                equipment.setDescription("Dual-pulley station for mobility, rehab and functional strength.");
                equipment.setImageUrl("/equipment-images/cable-functional-station.png");
                equipment.setLocation("Functional Turf");
                equipment.setAvailabilityWindow("08:00-21:00");
            }
        }
    }

    private String defaultEquipmentImage(String equipmentName, int index) {
        if (equipmentName == null || equipmentName.isBlank()) {
            return "/equipment-images/equipment-fallback.svg";
        }
        String normalized = equipmentName.trim().toLowerCase();
        if (normalized.contains("bench")) {
            return "/equipment-images/bench-press-rack.png";
        }
        if (normalized.contains("smith")) {
            return "/equipment-images/smith-machine.png";
        }
        if (normalized.contains("rower") || normalized.contains("rowing")) {
            return "/equipment-images/concept2-rower.png";
        }
        if (normalized.contains("cable") || normalized.contains("functional")) {
            return "/equipment-images/cable-functional-station.png";
        }
        return switch (index % 4) {
            case 0 -> "/equipment-images/bench-press-rack.png";
            case 1 -> "/equipment-images/smith-machine.png";
            case 2 -> "/equipment-images/concept2-rower.png";
            case 3 -> "/equipment-images/cable-functional-station.png";
            default -> "/equipment-images/equipment-fallback.svg";
        };
    }

    private boolean requiresImagePathNormalization(String imageUrl) {
        String normalized = imageUrl.trim().toLowerCase();
        return normalized.endsWith(".svg")
                || normalized.contains("concept2-rowerg.png")
                || normalized.contains("bench-press-rack.svg")
                || normalized.contains("smith-machine.svg")
                || normalized.contains("concept2-rower.svg")
                || normalized.contains("cable-functional-station.svg");
    }

    private boolean containsNonAscii(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }
        return value.chars().anyMatch(ch -> ch > 127);
    }
}
