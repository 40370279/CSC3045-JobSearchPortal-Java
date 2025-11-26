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
 * Job
 */
@Validated
@NotUndefined
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2024-11-20T12:57:54.407517633Z[GMT]")


public class Job   {
  @JsonProperty("id")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private Integer id = null;

  @JsonProperty("employer_id")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private Integer employerId = null;

  @JsonProperty("title")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private String title = null;

  @JsonProperty("description")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private String description = null;

  /**
   * The type of this job listing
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
   * The work model of this job listing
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
   * The minimum level of experience required for this job listing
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


  public Job id(Integer id) { 

    this.id = id;
    return this;
  }

  /**
   * The numerical ID of this listing
   * @return id
   **/
  
  @Schema(example = "17", accessMode = Schema.AccessMode.READ_ONLY, description = "The numerical ID of this listing")
  
  public Integer getId() {  
    return id;
  }



  public void setId(Integer id) { 
    this.id = id;
  }

  public Job employerId(Integer employerId) { 

    this.employerId = employerId;
    return this;
  }

  /**
   * The employer this job listing belongs to
   * @return employerId
   **/
  
  @Schema(example = "8", description = "The employer this job listing belongs to")
  
  public Integer getEmployerId() {  
    return employerId;
  }



  public void setEmployerId(Integer employerId) { 
    this.employerId = employerId;
  }

  public Job title(String title) { 

    this.title = title;
    return this;
  }

  /**
   * The job title of this listing
   * @return title
   **/
  
  @Schema(example = "Junior Metal Worker", description = "The job title of this listing")
  
  public String getTitle() {  
    return title;
  }



  public void setTitle(String title) { 
    this.title = title;
  }

  public Job description(String description) { 

    this.description = description;
    return this;
  }

  /**
   * The description of this job listing
   * @return description
   **/
  
  @Schema(example = "You will be working with Metal™", description = "The description of this job listing")
  
  public String getDescription() {  
    return description;
  }



  public void setDescription(String description) { 
    this.description = description;
  }

  public Job type(TypeEnum type) { 

    this.type = type;
    return this;
  }

  /**
   * The type of this job listing
   * @return type
   **/
  
  @Schema(example = "full_time", description = "The type of this job listing")
  
  public TypeEnum getType() {  
    return type;
  }



  public void setType(TypeEnum type) { 
    this.type = type;
  }

  public Job location(List<String> location) { 

    this.location = location;
    return this;
  }

  public Job addLocationItem(String locationItem) {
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
  
  @Schema(example = "[\"190 Forge Road\",\"Metalville\",\"BT9 5BN\"]", description = "")
  
@Size(min=2)   public List<String> getLocation() {  
    return location;
  }



  public void setLocation(List<String> location) { 
    this.location = location;
  }

  public Job workModel(WorkModelEnum workModel) { 

    this.workModel = workModel;
    return this;
  }

  /**
   * The work model of this job listing
   * @return workModel
   **/
  
  @Schema(example = "on_site", description = "The work model of this job listing")
  
  public WorkModelEnum getWorkModel() {  
    return workModel;
  }



  public void setWorkModel(WorkModelEnum workModel) { 
    this.workModel = workModel;
  }

  public Job hoursPerWeek(Integer hoursPerWeek) { 

    this.hoursPerWeek = hoursPerWeek;
    return this;
  }

  /**
   * How many work hours per week are expected in this job listing
   * @return hoursPerWeek
   **/
  
  @Schema(example = "40", description = "How many work hours per week are expected in this job listing")
  
  public Integer getHoursPerWeek() {  
    return hoursPerWeek;
  }



  public void setHoursPerWeek(Integer hoursPerWeek) { 
    this.hoursPerWeek = hoursPerWeek;
  }

  public Job experienceNeeded(ExperienceNeededEnum experienceNeeded) { 

    this.experienceNeeded = experienceNeeded;
    return this;
  }

  /**
   * The minimum level of experience required for this job listing
   * @return experienceNeeded
   **/
  
  @Schema(example = "gcse", description = "The minimum level of experience required for this job listing")
  
  public ExperienceNeededEnum getExperienceNeeded() {  
    return experienceNeeded;
  }



  public void setExperienceNeeded(ExperienceNeededEnum experienceNeeded) { 
    this.experienceNeeded = experienceNeeded;
  }

  public Job contactName(String contactName) { 

    this.contactName = contactName;
    return this;
  }

  /**
   * The name of the person the user should contact for this job listing
   * @return contactName
   **/
  
  @Schema(example = "Joe Forge", description = "The name of the person the user should contact for this job listing")
  
  public String getContactName() {  
    return contactName;
  }



  public void setContactName(String contactName) { 
    this.contactName = contactName;
  }

  public Job contactNumber(String contactNumber) { 

    this.contactNumber = contactNumber;
    return this;
  }

  /**
   * The phone number of the person the user should contact for this job listing
   * @return contactNumber
   **/
  
  @Schema(example = "07954829965", description = "The phone number of the person the user should contact for this job listing")
  
  public String getContactNumber() {  
    return contactNumber;
  }



  public void setContactNumber(String contactNumber) { 
    this.contactNumber = contactNumber;
  }

  public Job contactEmail(String contactEmail) { 

    this.contactEmail = contactEmail;
    return this;
  }

  /**
   * The emaill address the user should contact for this job listing
   * @return contactEmail
   **/
  
  @Schema(example = "joeforge@metal.com", description = "The emaill address the user should contact for this job listing")
  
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
    Job job = (Job) o;
    return Objects.equals(this.id, job.id) &&
        Objects.equals(this.employerId, job.employerId) &&
        Objects.equals(this.title, job.title) &&
        Objects.equals(this.description, job.description) &&
        Objects.equals(this.type, job.type) &&
        Objects.equals(this.location, job.location) &&
        Objects.equals(this.workModel, job.workModel) &&
        Objects.equals(this.hoursPerWeek, job.hoursPerWeek) &&
        Objects.equals(this.experienceNeeded, job.experienceNeeded) &&
        Objects.equals(this.contactName, job.contactName) &&
        Objects.equals(this.contactNumber, job.contactNumber) &&
        Objects.equals(this.contactEmail, job.contactEmail);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, employerId, title, description, type, location, workModel, hoursPerWeek, experienceNeeded, contactName, contactNumber, contactEmail);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Job {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    employerId: ").append(toIndentedString(employerId)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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
