package de.schlaich.gunnar.aiTools.mcp.jsonModels;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.telelogic.rhapsody.core.IRPModelElement;
import com.telelogic.rhapsody.core.IRPProject;
import com.telelogic.rhapsody.core.IRPTemplateInstantiation;

public class JsonTemplateInstantiation extends JsonModelElement
{
	
	@JsonProperty("templateInstantiationParameters")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected List<JsonModelElementBase> templateInstantiationParameters = null;
	
	
	public JsonTemplateInstantiation(IRPModelElement aModelElement, int level)
	{
		super(aModelElement, level);
		if (aModelElement == null)
		{
			return;
		}
		
		if(aModelElement instanceof IRPTemplateInstantiation)
		{
			IRPTemplateInstantiation theTemplateInstantiation = (IRPTemplateInstantiation) aModelElement;
			// Add any specific attributes for template instantiations here
			
			templateInstantiationParameters = convertToJsonModelElementBaseList(theTemplateInstantiation.getTemplateInstantiationParameters());
		}
		
		
	}
	
	@Override
	public void setAttributes(IRPModelElement modelElement, IRPProject project, ImportMode importMode)
	{
		
		super.setAttributes(modelElement, project, importMode);
		
		if (modelElement == null)
		{
			return;
		}
		
		// Add any specific attributes for template instantiations here
		
		
	}

}
