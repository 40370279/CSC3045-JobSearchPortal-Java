package io.swagger.api;

import dev.team16.filters.JobFilter;
import io.swagger.model.Job;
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
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2024-11-20T12:57:54.407517633Z[GMT]")
@RestController
public class JobApiController implements JobApi {

    private static final Logger log = LoggerFactory.getLogger(JobApiController.class);

    private final ObjectMapper objectMapper;

    private final HttpServletRequest request;

    @org.springframework.beans.factory.annotation.Autowired
    public JobApiController(ObjectMapper objectMapper, HttpServletRequest request) {
        this.objectMapper = objectMapper;
        this.request = request;
    }

    public ResponseEntity<List<Job>> jobFilteredGet(@Parameter(in = ParameterIn.QUERY, description = "The minimum number of hours per week" ,schema=@Schema()) @Valid @RequestParam(value = "minHours", required = false) Integer minHours
,@Parameter(in = ParameterIn.QUERY, description = "The maximum number of hours per week (inclusive)" ,schema=@Schema()) @Valid @RequestParam(value = "maxHours", required = false) Integer maxHours
,@Parameter(in = ParameterIn.QUERY, description = "" ,schema=@Schema(allowableValues={ "on_site", "remote", "hybrid" }
)) @Valid @RequestParam(value = "workModel", required = false) String workModel
,@Parameter(in = ParameterIn.QUERY, description = "" ,schema=@Schema(allowableValues={ "part_time", "full_time" }
)) @Valid @RequestParam(value = "type", required = false) String type
,@Parameter(in = ParameterIn.QUERY, description = "" ,schema=@Schema(allowableValues={ "gcse_or_lvl_1", "a_level_or_lvl_3", "bachelors_or_lvl_5", "masters_or_chartered" }
)) @Valid @RequestParam(value = "minAwards", required = false) String minAwards
) {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<List<Job>>(objectMapper.readValue("[ {\n  \"contact_name\" : \"Joe Forge\",\n  \"description\" : \"You will be working with Metal™\",\n  \"experience_needed\" : \"gcse\",\n  \"location\" : [ \"190 Forge Road\", \"Metalville\", \"BT9 5BN\" ],\n  \"id\" : 17,\n  \"work_model\" : \"on_site\",\n  \"title\" : \"Junior Metal Worker\",\n  \"type\" : \"full_time\",\n  \"employer_id\" : 8,\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07954829965\",\n  \"contact_email\" : \"joeforge@metal.com\"\n}, {\n  \"contact_name\" : \"Joe Forge\",\n  \"description\" : \"You will be working with Metal™\",\n  \"experience_needed\" : \"gcse\",\n  \"location\" : [ \"190 Forge Road\", \"Metalville\", \"BT9 5BN\" ],\n  \"id\" : 17,\n  \"work_model\" : \"on_site\",\n  \"title\" : \"Junior Metal Worker\",\n  \"type\" : \"full_time\",\n  \"employer_id\" : 8,\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07954829965\",\n  \"contact_email\" : \"joeforge@metal.com\"\n} ]", List.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<List<Job>>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<List<Job>>(Arrays.asList(new JobFilter().filterJobs(
                minHours, maxHours, workModel, type, minAwards
        )), HttpStatus.OK);
    }

    public ResponseEntity<List<Job>> jobGet() {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<List<Job>>(objectMapper.readValue("[ {\n  \"contact_name\" : \"Joe Forge\",\n  \"description\" : \"You will be working with Metal™\",\n  \"experience_needed\" : \"gcse\",\n  \"location\" : [ \"190 Forge Road\", \"Metalville\", \"BT9 5BN\" ],\n  \"id\" : 17,\n  \"work_model\" : \"on_site\",\n  \"title\" : \"Junior Metal Worker\",\n  \"type\" : \"full_time\",\n  \"employer_id\" : 8,\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07954829965\",\n  \"contact_email\" : \"joeforge@metal.com\"\n}, {\n  \"contact_name\" : \"Joe Forge\",\n  \"description\" : \"You will be working with Metal™\",\n  \"experience_needed\" : \"gcse\",\n  \"location\" : [ \"190 Forge Road\", \"Metalville\", \"BT9 5BN\" ],\n  \"id\" : 17,\n  \"work_model\" : \"on_site\",\n  \"title\" : \"Junior Metal Worker\",\n  \"type\" : \"full_time\",\n  \"employer_id\" : 8,\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07954829965\",\n  \"contact_email\" : \"joeforge@metal.com\"\n} ]", List.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<List<Job>>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<List<Job>>(Arrays.asList(new JobFilter().getJobs()), HttpStatus.OK);
    }

    public ResponseEntity<Void> jobIdDelete() {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<Job> jobIdGet(int jobID) {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<Job>(objectMapper.readValue("{\n  \"contact_name\" : \"Joe Forge\",\n  \"description\" : \"You will be working with Metal™\",\n  \"experience_needed\" : \"gcse\",\n  \"location\" : [ \"190 Forge Road\", \"Metalville\", \"BT9 5BN\" ],\n  \"id\" : 17,\n  \"work_model\" : \"on_site\",\n  \"title\" : \"Junior Metal Worker\",\n  \"type\" : \"full_time\",\n  \"employer_id\" : 8,\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07954829965\",\n  \"contact_email\" : \"joeforge@metal.com\"\n}", Job.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<Job>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        for (Job job : new JobFilter().getJobs()) {
            if (job.getId().equals(jobID)) {
                return new ResponseEntity<Job>(job, HttpStatus.OK);
            }
        }

        return new ResponseEntity<Job>(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<Void> jobIdPut(@Parameter(in = ParameterIn.DEFAULT, description = "", required=true, schema=@Schema()) @Valid @RequestBody Job body
) {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<Void> jobPost(@Parameter(in = ParameterIn.DEFAULT, description = "", required=true, schema=@Schema()) @Valid @RequestBody Job body
) {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

}
