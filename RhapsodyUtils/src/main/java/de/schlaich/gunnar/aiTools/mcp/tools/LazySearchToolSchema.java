package de.schlaich.gunnar.aiTools.mcp.tools;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;

/**
 * JSON Schema definition for LazySearchTool parameters using @JsonProperty.
 */
public class LazySearchToolSchema
{
	@JsonProperty("$schema")
	private String schema = "http://json-schema.org/draft-07/schema#";

	@JsonProperty("type")
	private String type = "object";

	@JsonProperty("additionalProperties")
	private Boolean additionalProperties = Boolean.FALSE;

	@JsonProperty("properties")
	private Map<String, Object> properties;

	@JsonProperty("required")
	private List<String> required;

	public LazySearchToolSchema()
	{
		this.properties = new LinkedHashMap<>();
		
		// Query parameter
		Map<String, Object> queryProp = new LinkedHashMap<>();
		queryProp.put("type", "string");
		queryProp.put("description", "text to search for in name, qualified name or stereotype");
		properties.put("query", queryProp);

		// top_k parameter
		Map<String, Object> topKProp = new LinkedHashMap<>();
		topKProp.put("type", "integer");
		topKProp.put("default", 20);
		properties.put("top_k", topKProp);

		// kinds parameter
		Map<String, Object> kindsProp = new LinkedHashMap<>();
		kindsProp.put("type", "array");
		Map<String, Object> itemsProp = new LinkedHashMap<>();
		itemsProp.put("type", "string");
		kindsProp.put("items", itemsProp);
		properties.put("kinds", kindsProp);

		// under parameter
		Map<String, Object> underProp = new LinkedHashMap<>();
		underProp.put("type", "string");
		properties.put("under", underProp);

		// Required fields
		this.required = Arrays.asList("query");
	}

	/**
	 * Convert this schema object to a Map<String, Object> for the Tool.
	 */
	public Map<String, Object> toMap()
	{
		Map<String, Object> result = new LinkedHashMap<>();
		result.put("$schema", schema);
		result.put("type", type);
		result.put("additionalProperties", additionalProperties);
		result.put("properties", properties);
		result.put("required", required);
		return result;
	}

	// Getters and setters
	public String getSchema()
	{
		return schema;
	}

	public void setSchema(String schema)
	{
		this.schema = schema;
	}

	public String getType()
	{
		return type;
	}

	public void setType(String type)
	{
		this.type = type;
	}

	public Boolean getAdditionalProperties()
	{
		return additionalProperties;
	}

	public void setAdditionalProperties(Boolean additionalProperties)
	{
		this.additionalProperties = additionalProperties;
	}

	public Map<String, Object> getProperties()
	{
		return properties;
	}

	public void setProperties(Map<String, Object> properties)
	{
		this.properties = properties;
	}

	public List<String> getRequired()
	{
		return required;
	}

	public void setRequired(List<String> required)
	{
		this.required = required;
	}
}
