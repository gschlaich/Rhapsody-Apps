package de.schlaich.gunnar.aiTools.mcp.jsonModels;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.util.DefaultIndenter;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JsonModelSerializer
{

	public enum JsonFormat
	{
		FULL, COMPACT, INTERFACE;

		public static JsonFormat fromString(String value)
		{
			if (value == null)
			{
				return FULL;
			}

			try
			{
				return valueOf(value.toUpperCase(java.util.Locale.ROOT));
			}
			catch(IllegalArgumentException e)
			{
				throw new IllegalArgumentException("Unsupported JSON format: " + value);
			}
		}
	}

	private final ObjectMapper mapper = new ObjectMapper();

	// Rhapsody management properties not needed by Copilot.
	private static final Set<String> EXCLUDED_FIELDS_COMPACT = new HashSet<>(
			Arrays.asList(
					"addToModelMode", 
					"cMHeader", 
					"cMState", 
					"currentDirectory", 
					"filename", 
					"includeInNextLoad",
					"lastModifiedTime", 
					"isReadOnly", 
					"isReferenceUnit", 
					"isSeparateSaveUnit", 
					"isStub", 
					"external",
					"owner",
					"fullName"
					));
	
	private static final Set<String> EXCLUDED_FIELDS_INTERFACE = new HashSet<>(
			Arrays.asList(
					"body",
					"Statechart",
					"EventReception",
					"returns",
					"Argument"
				
					));

	

	public String serialize(JsonModelElementBase element, JsonFormat format) throws JsonProcessingException
	{

		if (format == JsonFormat.FULL)
		{
			// Preserve existing serialization behavior.
			return mapper.writeValueAsString(element);
		}
		
		// Convert DTO into a mutable JSON tree.
		JsonNode tree = mapper.valueToTree(element);
		
		if(format == JsonFormat.COMPACT)
		{
			serializeCompact(tree);
		}
		else if(format == JsonFormat.INTERFACE)
		{
			serializeInterface(tree);
		}

		return mapper.writeValueAsString(tree);
	}

	private void serializeCompact(JsonNode node)
	{

		if (node.isObject())
		{
			ObjectNode object = (ObjectNode) node;

			Iterator<Map.Entry<String, JsonNode>> iterator = object.fields();

			while (iterator.hasNext())
			{
				Map.Entry<String, JsonNode> entry = iterator.next();

				String name = entry.getKey();
				JsonNode value = entry.getValue();

				if (EXCLUDED_FIELDS_COMPACT.contains(name))
				{
					iterator.remove();
					continue;
				}

				// Keep operation bodies, even when empty.
				if ("body".equals(name))
				{
					continue;
				}

				
				// Recursively process nested DTOs.
				serializeCompact(value);

				if (value.isContainerNode() && value.size() == 0)
				{
					iterator.remove();
				}
			}
		}
		else if (node.isArray())
		{
			ArrayNode array = (ArrayNode) node;

			for (JsonNode child : array)
			{
				serializeCompact(child);
			}
		}
	}
	
	private void serializeInterface(JsonNode node)
	{

		if (node.isObject())
		{
			ObjectNode object = (ObjectNode) node;

			Iterator<Map.Entry<String, JsonNode>> iterator = object.fields();

			while (iterator.hasNext())
			{
				Map.Entry<String, JsonNode> entry = iterator.next();

				String name = entry.getKey();
				JsonNode value = entry.getValue();

				if (EXCLUDED_FIELDS_COMPACT.contains(name))
				{
					iterator.remove();
					continue;
				}
				
				if (EXCLUDED_FIELDS_INTERFACE.contains(name))
				{
					iterator.remove();
					continue;
				}
				
				// Filter: nur öffentliche Operations und Attribute serialisieren
				if (isNonPublicOperationOrAttribute(value))
				{
					iterator.remove();
					continue;
				}

				
				// Recursively process nested DTOs.
				serializeInterface(value);

				if (value.isContainerNode() && value.size() == 0)
				{
					iterator.remove();
				}
			}
		}
		else if (node.isArray())
		{
			ArrayNode array = (ArrayNode) node;

			for (JsonNode child : array)
			{
				serializeInterface(child);
			}
		}
	}
	
	private boolean isNonPublicOperationOrAttribute(JsonNode value)
	{
		if (!value.isObject())
		{
			return false;
		}
		
		ObjectNode object = (ObjectNode) value;
		JsonNode typeNode = object.get("Type");
		
		// Check if it's an Operation or Attribute
		if (typeNode != null)
		{
			String type = typeNode.asText();
			if ("Operation".equals(type) || "Attribute".equals(type))
			{
				// Get visibility field
				JsonNode visibilityNode = object.get("visibility");
				if (visibilityNode != null)
				{
					String visibility = visibilityNode.asText();
					// Return true if NOT public (meaning we should filter it out)
					return !visibility.equals("public");
				}
			}
		}
		
		return false;
	}
	
	private String formatJson(String json) throws JsonProcessingException
	{
		JsonNode tree = mapper.readTree(json);
		DefaultPrettyPrinter printer = new DefaultPrettyPrinter();
		DefaultIndenter indenter = new DefaultIndenter("  ", "\n");
		printer.indentArraysWith(indenter);
		printer.indentObjectsWith(indenter);
		return mapper.writer(printer).writeValueAsString(tree);
	}

	public String serializeFormatted(JsonModelElementBase element, JsonFormat format) throws JsonProcessingException
	{
		String json = serialize(element, format);
		return formatJson(json);
	}
	
}