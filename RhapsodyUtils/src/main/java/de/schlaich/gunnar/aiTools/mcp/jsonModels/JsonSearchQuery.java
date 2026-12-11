package de.schlaich.gunnar.aiTools.mcp.jsonModels;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * JSON mirror of the Rhapsody {@code com.telelogic.rhapsody.core.IRPSearchQuery} interface.
 * <p>
 * Instances of this class are used as the structured input of the MCP search tool
 * ({@code de.schlaich.gunnar.aiTools.mcp.tools.SearchQueryTool}) and are translated into a native
 * {@code IRPSearchQuery} by {@code RhapsodyClient#executeSearch(JsonSearchQuery)}.
 * <p>
 * Note on scope: saved sub-queries ({@code IRPSearchQuery#addFilterSubQuery}) and view lists
 * (diagrams/tables/matrices to search) are intentionally not mirrored here, since the MCP search tool
 * operates on model elements rather than on UI views or persisted query definitions.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class JsonSearchQuery
{

	/** Type of search to use for a text criterion. Mirrors {@code SearchFindAsEnum}. */
	public enum FindAs
	{
		exact, wildcard, regex, emptyOnly
	}

	/** Mirrors {@code IRPSearchQuery.UnresolvedKind}. */
	public enum UnresolvedKind
	{
		ignoreUnresolved, showUnresolved, onlyUnresolvedOrUnloaded
	}

	/**
	 * Constants mirroring {@code IRPSearchQuery.SearchInField}, for use in {@link #searchInFields}.
	 */
	public static final class SearchInField
	{
		public static final String NAME = "Name";
		public static final String DESCRIPTIONS = "Descriptions";
		public static final String STEREOTYPE = "Stereotype";
		public static final String LABEL = "Label";
		public static final String TAG_VALUE = "TagValue";
		public static final String OPERATION_BODIES = "OperationBodies";
		public static final String NOTES_AND_TEXT = "NotesAndText";
		public static final String REQUIREMENT_ID = "RequirementId";
		public static final String REQUIREMENT_SPECIFICATION = "RequirementSpecification";
		public static final String CONSTRAINT_SPECIFICATION = "ConstraintSpecification";
		public static final String COMMENT_SPECIFICATION = "CommentSpecification";
		public static final String INITIAL_VALUE = "InitialValue";
		public static final String ENUMERATION_LITERAL_VALUE = "EnumerationLiteralValue";
		public static final String TRANSITION_LABEL = "TransitionLabel";
		public static final String TEXT_FRAGMENT = "TextFragment";
		public static final String TYPE_DECLARATIONS_AND_REFERENCES = "TypeDeclarationsAndReferences";
		public static final String MULTIPLICITY = "Multiplicity";
		public static final String CONFIGURATION_INITIALIZATION = "ConfigurationInitialization";
		public static final String LOCALLY_OVERRIDDEN_PROPERTY = "LocallyOverriddenProperty";
		public static final String GROUP_ALL = "GroupAll";
		public static final String GROUP_ELEMENT_NAME = "GroupElementName";
		public static final String GROUP_CODE = "GroupCode";
		public static final String GROUP_OTHER_TEXT = "GroupOtherText";

		private SearchInField()
		{
		}
	}

	/**
	 * Optional tag name/value criterion. Mirrors {@code IRPSearchQuery#setFilterTag}.
	 */
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class FilterTag
	{
		@JsonProperty("tagName")
		@JsonInclude(JsonInclude.Include.NON_EMPTY)
		protected String tagName;

		@JsonProperty("tagValue")
		@JsonInclude(JsonInclude.Include.NON_EMPTY)
		protected String tagValue;

		@JsonProperty("matchCase")
		protected boolean matchCase = false;

		@JsonProperty("matchWholeWord")
		protected boolean matchWholeWord = false;

		@JsonProperty("findAs")
		@JsonInclude(JsonInclude.Include.NON_NULL)
		protected FindAs findAs = FindAs.wildcard;

		@JsonProperty("localOnly")
		protected boolean localOnly = false;

		public String getTagName()
		{
			return tagName;
		}

		public void setTagName(String aTagName)
		{
			tagName = aTagName;
		}

		public String getTagValue()
		{
			return tagValue;
		}

		public void setTagValue(String aTagValue)
		{
			tagValue = aTagValue;
		}

		public boolean isMatchCase()
		{
			return matchCase;
		}

		public void setMatchCase(boolean aMatchCase)
		{
			matchCase = aMatchCase;
		}

		public boolean isMatchWholeWord()
		{
			return matchWholeWord;
		}

		public void setMatchWholeWord(boolean aMatchWholeWord)
		{
			matchWholeWord = aMatchWholeWord;
		}

		public FindAs getFindAs()
		{
			return findAs;
		}

		public void setFindAs(FindAs aFindAs)
		{
			findAs = aFindAs;
		}

		public boolean isLocalOnly()
		{
			return localOnly;
		}

		public void setLocalOnly(boolean aLocalOnly)
		{
			localOnly = aLocalOnly;
		}
	}

	/**
	 * Optional reference-based criterion (number and kind of references). Mirrors
	 * {@code IRPSearchQuery#setFilterReference}.
	 */
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class FilterReference
	{
		/** Mirrors {@code IRPSearchQuery.References.QuantityOperator}. */
		public enum QuantityOperator
		{
			exactly, lessThan, moreThan
		}

		/** Mirrors {@code IRPSearchQuery.References.RelationKind}. */
		public static final class RelationKind
		{
			public static final String AGGREGATE = "Aggregate";
			public static final String INCOMING_RELATION = "IncomingRelation";
			public static final String OUTGOING_RELATION = "OutgoingRelation";
			public static final String REFERENCE = "Reference";
			public static final String DIAGRAM_ELEMENT = "DiagramElement";
			public static final String UNDEFINED_RELATION = "UndefinedRelation";

			private RelationKind()
			{
			}
		}

		@JsonProperty("quantityOperator")
		@JsonInclude(JsonInclude.Include.NON_NULL)
		protected QuantityOperator quantityOperator;

		@JsonProperty("numberOfReferences")
		protected int numberOfReferences;

		@JsonProperty("relationKind")
		@JsonInclude(JsonInclude.Include.NON_EMPTY)
		protected String relationKind;

		@JsonProperty("typeOfReferencedElements")
		@JsonInclude(JsonInclude.Include.NON_EMPTY)
		protected String typeOfReferencedElements;

		@JsonProperty("stereotypeOfReferencedElements")
		@JsonInclude(JsonInclude.Include.NON_EMPTY)
		protected String stereotypeOfReferencedElements;

		@JsonProperty("nameOfReferencedElements")
		@JsonInclude(JsonInclude.Include.NON_EMPTY)
		protected String nameOfReferencedElements;

		@JsonProperty("includeReferencedElementsInSearchResults")
		protected boolean includeReferencedElementsInSearchResults = false;

		public QuantityOperator getQuantityOperator()
		{
			return quantityOperator;
		}

		public void setQuantityOperator(QuantityOperator aQuantityOperator)
		{
			quantityOperator = aQuantityOperator;
		}

		public int getNumberOfReferences()
		{
			return numberOfReferences;
		}

		public void setNumberOfReferences(int aNumberOfReferences)
		{
			numberOfReferences = aNumberOfReferences;
		}

		public String getRelationKind()
		{
			return relationKind;
		}

		public void setRelationKind(String aRelationKind)
		{
			relationKind = aRelationKind;
		}

		public String getTypeOfReferencedElements()
		{
			return typeOfReferencedElements;
		}

		public void setTypeOfReferencedElements(String aTypeOfReferencedElements)
		{
			typeOfReferencedElements = aTypeOfReferencedElements;
		}

		public String getStereotypeOfReferencedElements()
		{
			return stereotypeOfReferencedElements;
		}

		public void setStereotypeOfReferencedElements(String aStereotypeOfReferencedElements)
		{
			stereotypeOfReferencedElements = aStereotypeOfReferencedElements;
		}

		public String getNameOfReferencedElements()
		{
			return nameOfReferencedElements;
		}

		public void setNameOfReferencedElements(String aNameOfReferencedElements)
		{
			nameOfReferencedElements = aNameOfReferencedElements;
		}

		public boolean isIncludeReferencedElementsInSearchResults()
		{
			return includeReferencedElementsInSearchResults;
		}

		public void setIncludeReferencedElementsInSearchResults(boolean aIncludeReferencedElementsInSearchResults)
		{
			includeReferencedElementsInSearchResults = aIncludeReferencedElementsInSearchResults;
		}
	}

	/** Text to search for. Mirrors {@code IRPSearchQuery#setSearchText}. */
	@JsonProperty("searchText")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected String searchText;

	/** Type of search for {@link #searchText}: exact, wildcard, regex or empty-only. */
	@JsonProperty("findAs")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	protected FindAs findAs = FindAs.wildcard;

	/** Whether {@link #searchText} matching should be case sensitive. */
	@JsonProperty("matchCase")
	protected boolean matchCase = false;

	/** Whether {@link #searchText} matching requires whole word matches. */
	@JsonProperty("matchWholeWord")
	protected boolean matchWholeWord = false;

	/**
	 * true (default) = return elements that match the specified criteria; false = return elements
	 * that do NOT match the specified criteria.
	 */
	@JsonProperty("matchSpecifiedCriteria")
	protected boolean matchSpecifiedCriteria = true;

	/**
	 * Element types (MetaClass names, e.g. "Class", "Operation", "Package") to limit the search to.
	 * Empty/null means all element types are searched.
	 */
	@JsonProperty("elementTypes")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected List<String> elementTypes;

	/**
	 * Element fields to search {@link #searchText} in, e.g. {@link SearchInField#NAME} or
	 * {@link SearchInField#DESCRIPTIONS}. Empty/null means all fields are searched.
	 */
	@JsonProperty("searchInFields")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected List<String> searchInFields;

	/**
	 * Stereotypes to filter by. Each entry is a reference (resolved by GUID or full qualified name)
	 * to an existing Stereotype element. Empty/null means no stereotype filter is applied.
	 */
	@JsonProperty("stereotypes")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected List<JsonModelElementBase> stereotypes;

	/**
	 * Model elements that define the scope (search roots) of the search. Each entry is a reference
	 * (resolved by GUID or full qualified name). Empty/null means the entire project is searched.
	 */
	@JsonProperty("scopeElements")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected List<JsonModelElementBase> scopeElements;

	/** Whether descendants of the {@link #scopeElements} should be included in the search. */
	@JsonProperty("includeDescendants")
	protected boolean includeDescendants = true;

	/** Whether the search should be limited to model elements that are saved units. */
	@JsonProperty("filterUnitsOnly")
	protected boolean filterUnitsOnly = false;

	/** How unresolved elements should be handled in the search. */
	@JsonProperty("filterUnresolvedKind")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	protected UnresolvedKind filterUnresolvedKind = UnresolvedKind.ignoreUnresolved;

	/** Optional tag name/value criterion. */
	@JsonProperty("filterTag")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	protected FilterTag filterTag;

	/** Optional reference-based criterion (number/kind of references). */
	@JsonProperty("filterReference")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	protected FilterReference filterReference;

	public JsonSearchQuery()
	{
	}

	public String getSearchText()
	{
		return searchText;
	}

	public void setSearchText(String aSearchText)
	{
		searchText = aSearchText;
	}

	public FindAs getFindAs()
	{
		return findAs;
	}

	public void setFindAs(FindAs aFindAs)
	{
		findAs = aFindAs;
	}

	public boolean isMatchCase()
	{
		return matchCase;
	}

	public void setMatchCase(boolean aMatchCase)
	{
		matchCase = aMatchCase;
	}

	public boolean isMatchWholeWord()
	{
		return matchWholeWord;
	}

	public void setMatchWholeWord(boolean aMatchWholeWord)
	{
		matchWholeWord = aMatchWholeWord;
	}

	public boolean isMatchSpecifiedCriteria()
	{
		return matchSpecifiedCriteria;
	}

	public void setMatchSpecifiedCriteria(boolean aMatchSpecifiedCriteria)
	{
		matchSpecifiedCriteria = aMatchSpecifiedCriteria;
	}

	public List<String> getElementTypes()
	{
		return elementTypes;
	}

	public void setElementTypes(List<String> aElementTypes)
	{
		elementTypes = aElementTypes;
	}

	public List<String> getSearchInFields()
	{
		return searchInFields;
	}

	public void setSearchInFields(List<String> aSearchInFields)
	{
		searchInFields = aSearchInFields;
	}

	public List<JsonModelElementBase> getStereotypes()
	{
		return stereotypes;
	}

	public void setStereotypes(List<JsonModelElementBase> aStereotypes)
	{
		stereotypes = aStereotypes;
	}

	public List<JsonModelElementBase> getScopeElements()
	{
		return scopeElements;
	}

	public void setScopeElements(List<JsonModelElementBase> aScopeElements)
	{
		scopeElements = aScopeElements;
	}

	public boolean isIncludeDescendants()
	{
		return includeDescendants;
	}

	public void setIncludeDescendants(boolean aIncludeDescendants)
	{
		includeDescendants = aIncludeDescendants;
	}

	public boolean isFilterUnitsOnly()
	{
		return filterUnitsOnly;
	}

	public void setFilterUnitsOnly(boolean aFilterUnitsOnly)
	{
		filterUnitsOnly = aFilterUnitsOnly;
	}

	public UnresolvedKind getFilterUnresolvedKind()
	{
		return filterUnresolvedKind;
	}

	public void setFilterUnresolvedKind(UnresolvedKind aFilterUnresolvedKind)
	{
		filterUnresolvedKind = aFilterUnresolvedKind;
	}

	public FilterTag getFilterTag()
	{
		return filterTag;
	}

	public void setFilterTag(FilterTag aFilterTag)
	{
		filterTag = aFilterTag;
	}

	public FilterReference getFilterReference()
	{
		return filterReference;
	}

	public void setFilterReference(FilterReference aFilterReference)
	{
		filterReference = aFilterReference;
	}

}