package io.swagger.api;

import dev.team16.filters.CourseFilter;
import io.swagger.model.Course;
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
public class CourseApiController implements CourseApi {

    private static final Logger log = LoggerFactory.getLogger(CourseApiController.class);

    private final ObjectMapper objectMapper;

    private final HttpServletRequest request;

    @org.springframework.beans.factory.annotation.Autowired
    public CourseApiController(ObjectMapper objectMapper, HttpServletRequest request) {
        this.objectMapper = objectMapper;
        this.request = request;
    }

    public ResponseEntity<List<Course>> courseFilteredGet(@Parameter(in = ParameterIn.QUERY, description = "The minimum number of hours per week" ,schema=@Schema()) @Valid @RequestParam(value = "minHours", required = false) Integer minHours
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
                return new ResponseEntity<List<Course>>(objectMapper.readValue("[ {\n  \"contact_name\" : \"Trainer Magee\",\n  \"name\" : \"All About Metal\",\n  \"description\" : \"We will teach you everything you need to know about Metal™\",\n  \"experience_needed\" : \"none\",\n  \"location\" : [ \"22 Skills Avenue\", \"Trainingland\", \"BT7 1PS\" ],\n  \"id\" : 22,\n  \"work_model\" : \"on_site\",\n  \"type\" : \"full_time\",\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07749366527\",\n  \"trainer_id\" : 9,\n  \"contact_email\" : \"courses@skillscentre.com\"\n}, {\n  \"contact_name\" : \"Trainer Magee\",\n  \"name\" : \"All About Metal\",\n  \"description\" : \"We will teach you everything you need to know about Metal™\",\n  \"experience_needed\" : \"none\",\n  \"location\" : [ \"22 Skills Avenue\", \"Trainingland\", \"BT7 1PS\" ],\n  \"id\" : 22,\n  \"work_model\" : \"on_site\",\n  \"type\" : \"full_time\",\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07749366527\",\n  \"trainer_id\" : 9,\n  \"contact_email\" : \"courses@skillscentre.com\"\n} ]", List.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<List<Course>>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<List<Course>>(Arrays.asList(new CourseFilter().filterCourses(
                minHours, maxHours, workModel, type, minAwards
        )), HttpStatus.OK);
    }

    public ResponseEntity<List<Course>> courseGet() {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<List<Course>>(objectMapper.readValue("[ {\n  \"contact_name\" : \"Trainer Magee\",\n  \"name\" : \"All About Metal\",\n  \"description\" : \"We will teach you everything you need to know about Metal™\",\n  \"experience_needed\" : \"none\",\n  \"location\" : [ \"22 Skills Avenue\", \"Trainingland\", \"BT7 1PS\" ],\n  \"id\" : 22,\n  \"work_model\" : \"on_site\",\n  \"type\" : \"full_time\",\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07749366527\",\n  \"trainer_id\" : 9,\n  \"contact_email\" : \"courses@skillscentre.com\"\n}, {\n  \"contact_name\" : \"Trainer Magee\",\n  \"name\" : \"All About Metal\",\n  \"description\" : \"We will teach you everything you need to know about Metal™\",\n  \"experience_needed\" : \"none\",\n  \"location\" : [ \"22 Skills Avenue\", \"Trainingland\", \"BT7 1PS\" ],\n  \"id\" : 22,\n  \"work_model\" : \"on_site\",\n  \"type\" : \"full_time\",\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07749366527\",\n  \"trainer_id\" : 9,\n  \"contact_email\" : \"courses@skillscentre.com\"\n} ]", List.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<List<Course>>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<List<Course>>(Arrays.asList(new CourseFilter().getCourses()), HttpStatus.OK);
    }

    public ResponseEntity<Void> courseIdDelete() {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<Course> courseIdGet(int courseID) {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<Course>(objectMapper.readValue("{\n  \"contact_name\" : \"Trainer Magee\",\n  \"name\" : \"All About Metal\",\n  \"description\" : \"We will teach you everything you need to know about Metal™\",\n  \"experience_needed\" : \"none\",\n  \"location\" : [ \"22 Skills Avenue\", \"Trainingland\", \"BT7 1PS\" ],\n  \"id\" : 22,\n  \"work_model\" : \"on_site\",\n  \"type\" : \"full_time\",\n  \"hours_per_week\" : 40,\n  \"contact_number\" : \"07749366527\",\n  \"trainer_id\" : 9,\n  \"contact_email\" : \"courses@skillscentre.com\"\n}", Course.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<Course>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
        for (Course course : new CourseFilter().getCourses()) {
            if (course.getId().equals(courseID)) {
                return new ResponseEntity<Course>(course, HttpStatus.OK);
            }
        }

        return new ResponseEntity<Course>(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<Void> courseIdPut(@Parameter(in = ParameterIn.DEFAULT, description = "", required=true, schema=@Schema()) @Valid @RequestBody Course body
) {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<Void> coursePost(@Parameter(in = ParameterIn.DEFAULT, description = "", required=true, schema=@Schema()) @Valid @RequestBody Course body
) {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

}
