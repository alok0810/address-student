package com.infybuzz.service;

import com.infybuzz.feignClients.AddressFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.infybuzz.entity.Student;
import com.infybuzz.repository.StudentRepository;
import com.infybuzz.request.CreateStudentRequest;
import com.infybuzz.response.AddressResponse;
import com.infybuzz.response.StudentResponse;
import reactor.core.publisher.Mono;
import org.slf4j.Logger;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    WebClient webClient;


	@Autowired
	CommonService commonService;
    Logger logger = org.slf4j.LoggerFactory.getLogger(StudentService.class);

    public StudentResponse createStudent(CreateStudentRequest createStudentRequest) {

        Student student = new Student();
        student.setFirstName(createStudentRequest.getFirstName());
        student.setLastName(createStudentRequest.getLastName());
        student.setEmail(createStudentRequest.getEmail());
        student.setId(createStudentRequest.getId());
        student.setAddressId(createStudentRequest.getAddressId());
        student = studentRepository.save(student);

        StudentResponse studentResponse = new StudentResponse(student);
        //studentResponse.setAddressResponse(getAddressById(student.getAddressId()));
        studentResponse.setAddressResponse(commonService.getAddressById1((int) student.getAddressId()));

        return studentResponse;
    }

    public StudentResponse getById(int id) {
        Student student = studentRepository.findById(id).get();
        StudentResponse studentResponse = new StudentResponse(student);
        logger.info("Inside Student getById {}", studentResponse.getAddressResponse());
        studentResponse.setAddressResponse(commonService.getAddressById1(student.getAddressId()));
        //studentResponse.setAddressResponse(addressFeignClient.getById((int)student.getAddressId()));

        return studentResponse;
    }

    public AddressResponse getAddressById(long addressId) {
        Mono<AddressResponse> addressResponse =
                webClient.get().uri("/getById/" + addressId)
                        .retrieve().bodyToMono(AddressResponse.class);

        return addressResponse.block();
    }
}
