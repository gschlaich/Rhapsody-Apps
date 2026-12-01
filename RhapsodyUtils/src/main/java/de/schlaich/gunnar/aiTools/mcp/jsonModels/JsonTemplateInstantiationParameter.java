package de.schlaich.gunnar.aiTools.mcp.jsonModels;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.telelogic.rhapsody.core.IRPClassifier;
import com.telelogic.rhapsody.core.IRPModelElement;
import com.telelogic.rhapsody.core.IRPProject;
import com.telelogic.rhapsody.core.IRPTemplateInstantiationParameter;

public class JsonTemplateInstantiationParameter extends JsonModelElement
{
	
	@JsonProperty("argValue")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected String argValue = null;
	
	@JsonProperty("vtype")
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	protected JsonModelElementBase vType = null;

	public JsonTemplateInstantiationParameter(IRPModelElement aModelElement, int level)
	{
		super(aModelElement, level);
		if (aModelElement == null)
		{
			return;
		}

		if (aModelElement instanceof IRPTemplateInstantiationParameter)
		{
			IRPTemplateInstantiationParameter theParam = (IRPTemplateInstantiationParameter) aModelElement;

			// Add any specific attributes for template instantiation parameters here
			argValue = theParam.getArgValue();
			
			IRPModelElement type = theParam.getType();
			
			if(type == null)
			{
				return;
			}
			
			if(!(type instanceof IRPClassifier))
			{
				return;
			}
			
			
			vType = getJsonModelElementBase(theParam.getType());
			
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
		
		if (modelElement instanceof IRPTemplateInstantiationParameter)
		{
			IRPTemplateInstantiationParameter theParam = (IRPTemplateInstantiationParameter) modelElement;

			if(argValue != null && !argValue.isEmpty())
			{
				theParam.setArgValue(argValue);
			}
			
			if (vType != null)
			{

				theParam.setType((IRPClassifier) vType.getReference(project));
			}

		}
			
	}
	
	public JsonTemplateInstantiationParameter() {
		
	}

}
