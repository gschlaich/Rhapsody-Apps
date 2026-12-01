package de.schlaich.gunnar.aiTools.mcp.jsonModels;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.telelogic.rhapsody.core.IRPModelElement;
import com.telelogic.rhapsody.core.IRPProject;
import com.telelogic.rhapsody.core.IRPTemplateParameter;
import com.telelogic.rhapsody.core.IRPVariable;

import de.schlaich.gunnar.aiTools.mcp.jsonModels.JsonModelElementBase.ImportMode;

public class JsonTemplateParameter extends JsonVariable
{
	
	@JsonProperty("parameterKind")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected String parameterKind = null;
	
	public JsonTemplateParameter(IRPModelElement aModelElement, int level)
	{
		super(aModelElement, level);
		if (aModelElement == null)
		{
			return;
		}
		

		if (aModelElement instanceof IRPTemplateParameter)
		{
			IRPTemplateParameter theParam = (IRPTemplateParameter) aModelElement;
			
			parameterKind = theParam.getParameterKind().toString();
			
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
		
		if (modelElement instanceof IRPTemplateParameter)
		{
			IRPTemplateParameter theParam = (IRPTemplateParameter) modelElement;
			
			theParam.setParameterKind(parameterKind);
			
		}
			
	}
	
	public JsonTemplateParameter() {
		
	}
	

}
