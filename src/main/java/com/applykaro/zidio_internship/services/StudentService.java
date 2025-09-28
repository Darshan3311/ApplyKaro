package com.applykaro.zidio_internship.services;

import com.applykaro.zidio_internship.dtos.StudentDTO;
import com.applykaro.zidio_internship.entities.Student;
import com.applykaro.zidio_internship.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // CREATE or UPDATE student
    public StudentDTO createOrUpdateStudent(StudentDTO dto) {
        Student student = mapToEntity(dto);
        Student saved = studentRepository.save(student);
        return mapToDTO(saved);
    }

    // Upload resume file
    public String uploadResume(Long studentId, MultipartFile file) throws IOException {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + studentId));
        String fileName = studentId + "_" + file.getOriginalFilename();
        Path filePath = Paths.get("uploads/resumes/" + fileName);
        Files.createDirectories(filePath.getParent());
        Files.write(filePath, file.getBytes());
        student.setResumeURL("/uploads/resumes/" + fileName);
        studentRepository.save(student);
        return student.getResumeURL();
    }

    // Upload profile image
    public String uploadProfileImage(Long studentId, MultipartFile file) throws IOException {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + studentId));
        String fileName = studentId + "_" + file.getOriginalFilename();
        Path filePath = Paths.get("uploads/images/" + fileName);
        Files.createDirectories(filePath.getParent());
        Files.write(filePath, file.getBytes());
        student.setProfileImageUrl("/uploads/images/" + fileName);
        studentRepository.save(student);
        return student.getProfileImageUrl();
    }

    // DELETE student
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with ID: " + id);
        }
        studentRepository.deleteById(id);
    }

    // GET by ID
    @Cacheable("students")
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
        return mapToDTO(student);
    }

    // GET by Email
    @Cacheable("students")
    public StudentDTO getStudentByEmail(String email) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found with Email: " + email));
        return mapToDTO(student);
    }

    // GET by Full Name
    public StudentDTO getByFullName(String firstName, String middleName, String lastName) {
        Student student = studentRepository.findByFirstNameAndMiddleNameAndLastName(firstName, middleName, lastName)
                .orElseThrow(() -> new RuntimeException("Student not found with full name"));
        return mapToDTO(student);
    }

    // GET by Phone Number
    public StudentDTO getByPhoneNumber(String phoneNumber) {
        Student student = studentRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("Student not found with phone number: " + phoneNumber));
        return mapToDTO(student);
    }

    // SEARCH by First Name
    @Cacheable("students")
    public List<StudentDTO> searchByFirstName(String firstName) {
        return studentRepository.findByFirstNameContainingIgnoreCase(firstName)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // SEARCH by Last Name
    @Cacheable("students")
    public List<StudentDTO> searchByLastName(String lastName) {
        return studentRepository.findByLastNameContainingIgnoreCase(lastName)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // SEARCH by City
    @Cacheable("students")
    public List<StudentDTO> searchByCity(String city) {
        return studentRepository.findByCityIgnoreCase(city)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // SEARCH by State
    @Cacheable("students")
    public List<StudentDTO> searchByState(String state) {
        return studentRepository.findByStateIgnoreCase(state)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // SEARCH by Country
    @Cacheable("students")
    public List<StudentDTO> searchByCountry(String country) {
        return studentRepository.findByCountryIgnoreCase(country)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // SEARCH by Qualification
    @Cacheable("students")
    public List<StudentDTO> searchByQualification(String qualification) {
        return studentRepository.findByQualificationIgnoreCase(qualification)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // SEARCH by Skill (Paginated)
    public Page<StudentDTO> searchBySkill(String skill, Pageable pageable) {
        return studentRepository.findBySkillsContainingIgnoreCase(skill, pageable)
                .map(this::mapToDTO);
    }

    // SEARCH by CGPA (Paginated)
    public Page<StudentDTO> searchByCgpaGreaterThanEqual(Double cgpa, Pageable pageable) {
        return studentRepository.findByCgpaGreaterThanEqual(cgpa, pageable)
                .map(this::mapToDTO);
    }

    // ADVANCED: Search by City & Qualification
    @Cacheable("students")
    public List<StudentDTO> searchByCityAndQualification(String city, String qualification) {
        return studentRepository.findByCityAndQualificationAllIgnoreCase(city, qualification)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // ADVANCED: Search by State & Qualification
    @Cacheable("students")
    public List<StudentDTO> searchByStateAndQualification(String state, String qualification) {
        return studentRepository.findByStateAndQualificationAllIgnoreCase(state, qualification)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // ADVANCED: Search by Country & State
    @Cacheable("students")
    public List<StudentDTO> searchByCountryAndState(String country, String state) {
        return studentRepository.findByCountryAndStateAllIgnoreCase(country, state)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // =================== MAPPERS ===================
    private StudentDTO mapToDTO(Student s) {
        StudentDTO dto = new StudentDTO();
        dto.setId(s.getId());
        dto.setFirstName(s.getFirstName());
        dto.setMiddleName(s.getMiddleName());
        dto.setLastName(s.getLastName());
        dto.setEmail(s.getEmail());
        dto.setPhoneNumber(s.getPhoneNumber());
        dto.setQualification(s.getQualification());
        dto.setSpecialization(s.getSpecialization());
        dto.setCgpa(s.getCgpa());
        dto.setGraduationYear(s.getGraduationYear());
        dto.setSkills(s.getSkills());
//        dto.setExperiences(s.getExperiences());
//        dto.setCertifications(s.getCertifications());
        dto.setResumeURL(s.getResumeURL());
        dto.setLinkedInURL(s.getLinkedInURL());
        dto.setGithubURL(s.getGithubURL());
        dto.setDateOfBirth(s.getDateOfBirth());
        dto.setGender(s.getGender());
        dto.setAddress(s.getAddress());
        dto.setCity(s.getCity());
        dto.setState(s.getState());
        dto.setCountry(s.getCountry());
        dto.setPreferredJobType(s.getPreferredJobType());
        dto.setPreferredLocation(s.getPreferredLocation());
        dto.setUniversity(s.getUniversity());
        dto.setDegree(s.getDegree());
        dto.setProfileImageUrl(s.getProfileImageUrl());
        dto.setHeadline(s.getHeadline());
        dto.setBio(s.getBio());
        dto.setProfileComplete(s.isProfileComplete());
        dto.setStatus(s.getStatus().name());
        dto.setCreatedAt(s.getCreatedAt());
        dto.setUpdatedAt(s.getUpdatedAt());
        return dto;
    }

    private Student mapToEntity(StudentDTO dto) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setFirstName(dto.getFirstName());
        student.setMiddleName(dto.getMiddleName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setQualification(dto.getQualification());
        student.setSpecialization(dto.getSpecialization());
        student.setCgpa(dto.getCgpa());
        student.setGraduationYear(dto.getGraduationYear());
        student.setSkills(dto.getSkills());
//        student.setExperiences(dto.getExperiences());
//        student.setCertifications(dto.getCertifications());
        student.setResumeURL(dto.getResumeURL());
        student.setLinkedInURL(dto.getLinkedInURL());
        student.setGithubURL(dto.getGithubURL());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setGender(dto.getGender());
        student.setAddress(dto.getAddress());
        student.setCity(dto.getCity());
        student.setState(dto.getState());
        student.setCountry(dto.getCountry());
        student.setPreferredJobType(dto.getPreferredJobType());
        student.setPreferredLocation(dto.getPreferredLocation());
        student.setUniversity(dto.getUniversity());
        student.setDegree(dto.getDegree());
        student.setProfileImageUrl(dto.getProfileImageUrl());
        student.setHeadline(dto.getHeadline());
        student.setBio(dto.getBio());
        student.setProfileComplete(dto.isProfileComplete());
        student.setStatus(dto.getStatus() != null ? Student.StudentStatus.valueOf(dto.getStatus()) : Student.StudentStatus.ACTIVE);
        return student;
    }
}