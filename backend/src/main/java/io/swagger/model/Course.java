package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.ArrayList;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.openapitools.jackson.nullable.JsonNullable;
import io.swagger.configuration.NotUndefined;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * Course
 */
@Validated
@NotUndefined
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2024-11-20T12:57:54.407517633Z[GMT]")


public class Course   {
  @JsonProperty("id")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private Integer id = null;

  @JsonProperty("trainer_id")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private Integer trainerId = null;

  @JsonProperty("name")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private String name = null;

  @JsonProperty("description")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private String description = null;

  /**
   * The type of this training course
   */
  public enum TypeEnum {
    PART_TIME("part_time"),
    
    FULL_TIME("full_time");

    private String value;

    TypeEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static TypeEnum fromValue(String text) {
      for (TypeEnum b : TypeEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }
  @JsonProperty("type")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private TypeEnum type = null;

  @JsonProperty("location")
  @Valid
  private List<String> location = null;
  /**
   * The work model of this training course
   */
  public enum WorkModelEnum {
    ON_SITE("on_site"),
    
    REMOTE("remote"),
    
    HYBRID("hybrid");

    private String value;

    WorkModelEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static WorkModelEnum fromValue(String text) {
      for (WorkModelEnum b : WorkModelEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }
  @JsonProperty("work_model")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private WorkModelEnum workModel = null;

  @JsonProperty("hours_per_week")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private Integer hoursPerWeek = null;

  /**
   * The minimum level of experience required for this training course
   */
  public enum ExperienceNeededEnum {
    NONE("none"),
    
    GCSE_OR_LVL_1("gcse_or_lvl_1"),
    
    A_LEVEL_OR_LVL_3("a_level_or_lvl_3"),
    
    BACHELORS_OR_LVL_5("bachelors_or_lvl_5"),
    
    MASTERS_OR_CHARTERED("masters_or_chartered");

    private String value;

    ExperienceNeededEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static ExperienceNeededEnum fromValue(String text) {
      for (ExperienceNeededEnum b : ExperienceNeededEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }
  @JsonProperty("experience_needed")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private ExperienceNeededEnum experienceNeeded = null;

  @JsonProperty("contact_name")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private String contactName = null;

  @JsonProperty("contact_number")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private String contactNumber = null;

  @JsonProperty("contact_email")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private String contactEmail = null;


  public Course id(Integer id) { 

    this.id = id;
    return this;
  }

  /**
   * The numerical ID of this training course
   * @return id
   **/
  
  @Schema(example = "22", accessMode = Schema.AccessMode.READ_ONLY, description = "The numerical ID of this training course")
  
  public Integer getId() {  
    return id;
  }



  public void setId(Integer id) { 
    this.id = id;
  }

  public Course trainerId(Integer trainerId) { 

    this.trainerId = trainerId;
    return this;
  }

  /**
   * The ID of the trainer providing this training course
   * @return trainerId
   **/
  
  @Schema(example = "9", description = "The ID of the trainer providing this training course")
  
  public Integer getTrainerId() {  
    return trainerId;
  }



  public void setTrainerId(Integer trainerId) { 
    this.trainerId = trainerId;
  }

  public Course name(String name) { 

    this.name = name;
    return this;
  }

  /**
   * The name of this training course
   * @return name
   **/
  
  @Schema(example = "All About Metal", description = "The name of this training course")
  
  public String getName() {  
    return name;
  }



  public void setName(String name) { 
    this.name = name;
  }

  public Course description(String description) { 

    this.description = description;
    return this;
  }

  /**
   * The description of this training course
   * @return description
   **/
  
  @Schema(example = "We will teach you everything you need to know about Metal™", description = "The description of this training course")
  
  public String getDescription() {  
    return description;
  }



  public void setDescription(String description) { 
    this.description = description;
  }

  public Course type(TypeEnum type) { 

    this.type = type;
    return this;
  }

  /**
   * The type of this training course
   * @return type
   **/
  
  @Schema(example = "full_time", description = "The type of this training course")
  
  public TypeEnum getType() {  
    return type;
  }



  public void setType(TypeEnum type) { 
    this.type = type;
  }

  public Course location(List<String> location) { 

    this.location = location;
    return this;
  }

  public Course addLocationItem(String locationItem) {
    if (this.location == null) {
      this.location = new ArrayList<String>();
    }
    this.location.add(locationItem);
    return this;
  }

  /**
   * Get location
   * @return location
   **/
  
  @Schema(example = "[\"22 Skills Avenue\",\"Trainingland\",\"BT7 1PS\"]", description = "")
  
@Size(min=2)   public List<String> getLocation() {  
    return location;
  }



  public void setLocation(List<String> location) { 
    this.location = location;
  }

  public Course workModel(WorkModelEnum workModel) { 

    this.workModel = workModel;
    return this;
  }

  /**
   * The work model of this training course
   * @return workModel
   **/
  
  @Schema(example = "on_site", description = "The work model of this training course")
  
  public WorkModelEnum getWorkModel() {  
    return workModel;
  }



  public void setWorkModel(WorkModelEnum workModel) { 
    this.workModel = workModel;
  }

  public Course hoursPerWeek(Integer hoursPerWeek) { 

    this.hoursPerWeek = hoursPerWeek;
    return this;
  }

  /**
   * How many work hours per week are expected in this training course
   * @return hoursPerWeek
   **/
  
  @Schema(example = "40", description = "How many work hours per week are expected in this training course")
  
  public Integer getHoursPerWeek() {  
    return hoursPerWeek;
  }



  public void setHoursPerWeek(Integer hoursPerWeek) { 
    this.hoursPerWeek = hoursPerWeek;
  }

  public Course experienceNeeded(ExperienceNeededEnum experienceNeeded) { 

    this.experienceNeeded = experienceNeeded;
    return this;
  }

  /**
   * The minimum level of experience required for this training course
   * @return experienceNeeded
   **/
  
  @Schema(example = "none", description = "The minimum level of experience required for this training course")
  
  public ExperienceNeededEnum getExperienceNeeded() {  
    return experienceNeeded;
  }



  public void setExperienceNeeded(ExperienceNeededEnum experienceNeeded) { 
    this.experienceNeeded = experienceNeeded;
  }

  public Course contactName(String contactName) { 

    this.contactName = contactName;
    return this;
  }

  /**
   * The name of the person the user should contact for this training course
   * @return contactName
   **/
  
  @Schema(example = "Trainer Magee", description = "The name of the person the user should contact for this training course")
  
  public String getContactName() {  
    return contactName;
  }



  public void setContactName(String contactName) { 
    this.contactName = contactName;
  }

  public Course contactNumber(String contactNumber) { 

    this.contactNumber = contactNumber;
    return this;
  }

  /**
   * The phone number of the person the user should contact for this training course
   * @return contactNumber
   **/
  
  @Schema(example = "07749366527", description = "The phone number of the person the user should contact for this training course")
  
  public String getContactNumber() {  
    return contactNumber;
  }



  public void setContactNumber(String contactNumber) { 
    this.contactNumber = contactNumber;
  }

  public Course contactEmail(String contactEmail) { 

    this.contactEmail = contactEmail;
    return this;
  }

  /**
   * The emaill address the user should contact for this training course
   * @return contactEmail
   **/
  
  @Schema(example = "courses@skillscentre.com", description = "The emaill address the user should contact for this training course")
  
  public String getContactEmail() {  
    return contactEmail;
  }



  public void setContactEmail(String contactEmail) { 
    this.contactEmail = contactEmail;
  }

  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Course course = (Course) o;
    return Objects.equals(this.id, course.id) &&
        Objects.equals(this.trainerId, course.trainerId) &&
        Objects.equals(this.name, course.name) &&
        Objects.equals(this.description, course.description) &&
        Objects.equals(this.type, course.type) &&
        Objects.equals(this.location, course.location) &&
        Objects.equals(this.workModel, course.workModel) &&
        Objects.equals(this.hoursPerWeek, course.hoursPerWeek) &&
        Objects.equals(this.experienceNeeded, course.experienceNeeded) &&
        Objects.equals(this.contactName, course.contactName) &&
        Objects.equals(this.contactNumber, course.contactNumber) &&
        Objects.equals(this.contactEmail, course.contactEmail);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, trainerId, name, description, type, location, workModel, hoursPerWeek, experienceNeeded, contactName, contactNumber, contactEmail);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Course {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    trainerId: ").append(toIndentedString(trainerId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    workModel: ").append(toIndentedString(workModel)).append("\n");
    sb.append("    hoursPerWeek: ").append(toIndentedString(hoursPerWeek)).append("\n");
    sb.append("    experienceNeeded: ").append(toIndentedString(experienceNeeded)).append("\n");
    sb.append("    contactName: ").append(toIndentedString(contactName)).append("\n");
    sb.append("    contactNumber: ").append(toIndentedString(contactNumber)).append("\n");
    sb.append("    contactEmail: ").append(toIndentedString(contactEmail)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
