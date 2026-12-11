package de.schlaich.gunnar.aiTools.mcp.tools;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.telelogic.rhapsody.core.IRPModelElement;

import de.schlaich.gunnar.aiTools.mcp.RhapsodyClient;
import de.schlaich.gunnar.aiTools.mcp.jsonModels.JsonSearchQuery;

/**
 * Unified MCP search tool based on {@link JsonSearchQuery}, the JSON mirror of the Rhapsody
 * {@code IRPSearchQuery} interface. This tool replaces the former {@code SearchTool} and
 * {@code LazySearchTool}.
 * <p>
 * Request: {@code { "query": <JsonSearchQuery>, "topK": <int>, "detail": <boolean> } }.<br>
 * Response: {@code { "content": [ ... ], "count": <int>, "totalMatches": <int> } }, where each content
 * item is either a lightweight summary (default) or the full JSON model of the matching element,
 * depending on the {@code detail} flag.
 */
public class SearchQueryTool extends Tool
{

	private final RhapsodyClient rh;

	public SearchQueryTool(RhapsodyClient rh, Consumer<String> aTraceAction)
	{
		super("rhapsody-search",
				"Search model elements using a structured query (JSON mirror of Rhapsody's IRPSearchQuery): text, element types, search fields, stereotypes, scope elements, and more.",
				new SearchQueryToolSchema().toMap(), aTraceAction);
		this.rh = rh;
	}

	@Override
	public Object call(Map<String, Object> args) throws Exception
	{
		trace("call with args: " + args);

		Object queryObj = args.get("query");
		if (queryObj == null)
		{
			throw new IllegalArgumentException("query is required");
		}

		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		JsonSearchQuery query = mapper.convertValue(queryObj, JsonSearchQuery.class);

		int topK = ((Number) args.getOrDefault("topK", 100)).intValue();
		boolean detail = Boolean.TRUE.equals(args.get("detail"));

		List<IRPModelElement> results = rh.executeSearch(query);

		List<Map<String, Object>> items = new ArrayList<Map<String, Object>>();
		int count = 0;
		for (IRPModelElement el : results)
		{
			if (count >= topK)
			{
				break;
			}

			Map<String, Object> m = detail ? rh.serializeToJsonObject(el, false) : rh.serializeToJsonBaseObject(el);
			items.add(m);
			count++;
		}

		Map<String, Object> out = new LinkedHashMap<String, Object>();
		out.put("content", items);
		out.put("count", items.size());
		out.put("totalMatches", results.size());

		trace("result count=" + items.size() + " of total " + results.size());

		return out;
	}

}
