package de.schlaich.gunnar.aiTools.mcp.tools;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * JSON Schema definition for {@link SearchQueryTool} parameters.
 * <p>
 * The {@code query} property documents the structure of
 * {@code de.schlaich.gunnar.aiTools.mcp.jsonModels.JsonSearchQuery}, the JSON mirror of the Rhapsody
 * {@code IRPSearchQuery} interface.
 */
public class SearchQueryToolSchema
{
	public Map<String, Object> toMap()
	{
		Map<String, Object> schema = new LinkedHashMap<>();
		schema.put("$schema", "http://json-schema.org/draft-07/schema#");
		schema.put("type", "object");
		schema.put("additionalProperties", Boolean.FALSE);

		Map<String, Object> properties = new LinkedHashMap<>();
		properties.put("query", buildQuerySchema());
		properties.put("topK", buildTopKSchema());
		properties.put("detail", buildDetailSchema());

		schema.put("properties", properties);
		schema.put("required", Arrays.asList("query"));

		return schema;
	}

	private Map<String, Object> buildTopKSchema()
	{
		Map<String, Object> topK = new LinkedHashMap<>();
		topK.put("type", "integer");
		topK.put("default", 100);
		topK.put("description", "Maximum number of matching elements to return");
		return topK;
	}

	private Map<String, Object> buildDetailSchema()
	{
		Map<String, Object> detail = new LinkedHashMap<>();
		detail.put("type", "boolean");
		detail.put("default", false);
		detail.put("description",
				"If true, return the full JSON model of each matching element; if false (default), return a lightweight summary (name/GUID/type/qualified name)");
		return detail;
	}

	/** Reference to an existing model element (e.g. a Stereotype) identified by GUID or qualified name. */
	private Map<String, Object> buildElementReferenceSchema()
	{
		Map<String, Object> ref = new LinkedHashMap<>();
		ref.put("type", "object");
		ref.put("description",
				"Reference to an existing model element, resolved by GUID (preferred) or by metaclass + fullName");
		ref.put("additionalProperties", Boolean.TRUE);

		Map<String, Object> props = new LinkedHashMap<>();

		Map<String, Object> type = new LinkedHashMap<>();
		type.put("type", "string");
		type.put("description", "Jackson polymorphic type discriminator, use \"ModelElementStub\"");
		type.put("default", "ModelElementStub");
		props.put("Type", type);

		Map<String, Object> metaclass = new LinkedHashMap<>();
		metaclass.put("type", "string");
		metaclass.put("description", "MetaClass of the referenced element, e.g. \"Stereotype\", \"Package\", \"Class\"");
		props.put("metaclass", metaclass);

		Map<String, Object> guid = new LinkedHashMap<>();
		guid.put("type", "string");
		guid.put("description", "GUID of the referenced element");
		props.put("guid", guid);

		Map<String, Object> fullName = new LinkedHashMap<>();
		fullName.put("type", "string");
		fullName.put("description", "Fully qualified name of the referenced element, used if GUID is not found");
		props.put("fullName", fullName);

		Map<String, Object> name = new LinkedHashMap<>();
		name.put("type", "string");
		name.put("description", "Name of the referenced element");
		props.put("name", name);

		ref.put("properties", props);
		ref.put("required", Arrays.asList("metaclass"));

		return ref;
	}

	private Map<String, Object> buildFilterTagSchema()
	{
		Map<String, Object> filterTag = new LinkedHashMap<>();
		filterTag.put("type", "object");
		filterTag.put("description", "Optional tag name/value criterion");
		filterTag.put("additionalProperties", Boolean.FALSE);

		Map<String, Object> props = new LinkedHashMap<>();
		props.put("tagName", stringProp("Tag name to search for"));
		props.put("tagValue", stringProp("Tag value to search for"));
		props.put("matchCase", booleanProp("Require exact case match", false));
		props.put("matchWholeWord", booleanProp("Require whole word match", false));
		props.put("findAs", findAsProp());
		props.put("localOnly", booleanProp("Limit the tag criterion to local tags only", false));
		filterTag.put("properties", props);

		return filterTag;
	}

	private Map<String, Object> buildFilterReferenceSchema()
	{
		Map<String, Object> filterReference = new LinkedHashMap<>();
		filterReference.put("type", "object");
		filterReference.put("description", "Optional criterion based on an element's references (e.g. aggregates)");
		filterReference.put("additionalProperties", Boolean.FALSE);

		Map<String, Object> props = new LinkedHashMap<>();

		Map<String, Object> quantityOperator = new LinkedHashMap<>();
		quantityOperator.put("type", "string");
		quantityOperator.put("enum", Arrays.asList("exactly", "lessThan", "moreThan"));
		quantityOperator.put("description", "How numberOfReferences should be interpreted");
		props.put("quantityOperator", quantityOperator);

		props.put("numberOfReferences", integerProp("Number of references to use as a criterion"));
		props.put("relationKind",
				stringProp("Kind of reference, e.g. Aggregate, IncomingRelation, OutgoingRelation, Reference"));
		props.put("typeOfReferencedElements", stringProp("MetaClass of the referenced elements"));
		props.put("stereotypeOfReferencedElements", stringProp("Stereotype name of the referenced elements"));
		props.put("nameOfReferencedElements", stringProp("Name of the referenced elements"));
		props.put("includeReferencedElementsInSearchResults",
				booleanProp("Also include the referenced elements in the search results", false));

		filterReference.put("properties", props);

		return filterReference;
	}

	private Map<String, Object> buildQuerySchema()
	{
		Map<String, Object> query = new LinkedHashMap<>();
		query.put("type", "object");
		query.put("description", "JSON mirror of the Rhapsody IRPSearchQuery interface");
		query.put("additionalProperties", Boolean.FALSE);

		Map<String, Object> props = new LinkedHashMap<>();
		props.put("searchText", stringProp("Text to search for"));
		props.put("findAs", findAsProp());
		props.put("matchCase", booleanProp("Require exact case match for searchText", false));
		props.put("matchWholeWord", booleanProp("Require whole word match for searchText", false));
		props.put("matchSpecifiedCriteria",
				booleanProp("true = return elements matching the criteria; false = return elements NOT matching",
						true));

		Map<String, Object> elementTypes = new LinkedHashMap<>();
		elementTypes.put("type", "array");
		elementTypes.put("items", stringProp(null));
		elementTypes.put("description",
				"MetaClass names to limit the search to (e.g. Class, Operation, Package). Empty = all types");
		props.put("elementTypes", elementTypes);

		Map<String, Object> searchInFields = new LinkedHashMap<>();
		searchInFields.put("type", "array");
		searchInFields.put("items", stringProp(null));
		searchInFields.put("description",
				"Element fields to search searchText in (e.g. Name, Descriptions, Stereotype). Empty = all fields");
		props.put("searchInFields", searchInFields);

		Map<String, Object> stereotypes = new LinkedHashMap<>();
		stereotypes.put("type", "array");
		stereotypes.put("items", buildElementReferenceSchema());
		stereotypes.put("description", "Stereotypes to filter by. Empty = no stereotype filter");
		props.put("stereotypes", stereotypes);

		Map<String, Object> scopeElements = new LinkedHashMap<>();
		scopeElements.put("type", "array");
		scopeElements.put("items", buildElementReferenceSchema());
		scopeElements.put("description",
				"Model elements that define the search scope (roots). Empty = entire project");
		props.put("scopeElements", scopeElements);

		props.put("includeDescendants", booleanProp("Include descendants of the scopeElements", true));
		props.put("filterUnitsOnly", booleanProp("Limit the search to model elements that are saved units", false));

		Map<String, Object> filterUnresolvedKind = new LinkedHashMap<>();
		filterUnresolvedKind.put("type", "string");
		filterUnresolvedKind.put("enum", Arrays.asList("ignoreUnresolved", "showUnresolved", "onlyUnresolvedOrUnloaded"));
		filterUnresolvedKind.put("description", "How unresolved elements should be handled in the search");
		props.put("filterUnresolvedKind", filterUnresolvedKind);

		props.put("filterTag", buildFilterTagSchema());
		props.put("filterReference", buildFilterReferenceSchema());

		query.put("properties", props);

		return query;
	}

	private Map<String, Object> findAsProp()
	{
		Map<String, Object> findAs = new LinkedHashMap<>();
		findAs.put("type", "string");
		findAs.put("enum", Arrays.asList("exact", "wildcard", "regex", "emptyOnly"));
		findAs.put("default", "wildcard");
		findAs.put("description", "Type of text search to perform");
		return findAs;
	}

	private Map<String, Object> stringProp(String description)
	{
		Map<String, Object> prop = new LinkedHashMap<>();
		prop.put("type", "string");
		if (description != null)
		{
			prop.put("description", description);
		}
		return prop;
	}

	private Map<String, Object> integerProp(String description)
	{
		Map<String, Object> prop = new LinkedHashMap<>();
		prop.put("type", "integer");
		if (description != null)
		{
			prop.put("description", description);
		}
		return prop;
	}

	private Map<String, Object> booleanProp(String description, boolean defaultValue)
	{
		Map<String, Object> prop = new LinkedHashMap<>();
		prop.put("type", "boolean");
		prop.put("default", defaultValue);
		if (description != null)
		{
			prop.put("description", description);
		}
		return prop;
	}
}
