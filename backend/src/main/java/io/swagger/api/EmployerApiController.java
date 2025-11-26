package io.swagger.api;

import io.swagger.model.Employer;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import javax.validation.constraints.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2024-11-20T12:57:54.407517633Z[GMT]")
@RestController
public class EmployerApiController implements EmployerApi {

    private static final Logger log = LoggerFactory.getLogger(EmployerApiController.class);

    private final ObjectMapper objectMapper;

    private final HttpServletRequest request;
    private final List<Employer> employers;

    @org.springframework.beans.factory.annotation.Autowired
    public EmployerApiController(ObjectMapper objectMapper, HttpServletRequest request) {
        this.objectMapper = objectMapper;
        this.request = request;
        this.employers = Arrays.asList(
                new Employer()
                        .id(60)
                        .name("The Events Company")
                        .address(Arrays.asList("123 Event Planning Lane", "Eventland", "BT9 123")),
                new Employer()
                        .id(61)
                        .name("Software Inc.")
                        .address(Arrays.asList("22 Software Lane", "Techland", "BT9 583")),
                new Employer()
                        .id(62)
                        .name("Managerial Mansion")
                        .address(Arrays.asList("64 Random Company Lane", "Companyville", "BT7 88D")),
                new Employer()
                        .id(63)
                        .name("Circus R Us")
                        .address(Arrays.asList("1 Circus Lane", "The Circus", "BT9 AB1")),
                new Employer()
                        .id(64)
                        .name("Liverpool F.C.")
                        .address(Arrays.asList("Liverpool F.C. Stadium", "Liverpool", "BT1 32A"))
        );
    }

    public ResponseEntity<List<Employer>> employerGet() {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<List<Employer>>(objectMapper.readValue("[ {\n  \"address\" : [ \"190 Forge Road\", \"Metalville\", \"BT9 5BN\" ],\n  \"name\" : \"Metal Incorporated\",\n  \"id\" : 8\n}, {\n  \"address\" : [ \"190 Forge Road\", \"Metalville\", \"BT9 5BN\" ],\n  \"name\" : \"Metal Incorporated\",\n  \"id\" : 8\n} ]", List.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<List<Employer>>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<List<Employer>>(employers, HttpStatus.OK);
    }

    public ResponseEntity<Void> employerIdDelete() {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<Employer> employerIdGet(int employerID) {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<Employer>(objectMapper.readValue("{\n  \"address\" : [ \"190 Forge Road\", \"Metalville\", \"BT9 5BN\" ],\n  \"name\" : \"Metal Incorporated\",\n  \"id\" : 8\n}", Employer.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<Employer>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        for (Employer employer : employers) {
            if (employer.getId().equals(employerID)) {
                return new ResponseEntity<Employer>(employer, HttpStatus.OK);
            }
        }

        return new ResponseEntity<Employer>(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<Void> employerIdPut(@Parameter(in = ParameterIn.DEFAULT, description = "", required=true, schema=@Schema()) @Valid @RequestBody Employer body
) {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<Void> employerPost(@Parameter(in = ParameterIn.DEFAULT, description = "", required=true, schema=@Schema()) @Valid @RequestBody Employer body
) {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

}
