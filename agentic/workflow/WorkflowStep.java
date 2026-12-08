package agentic.workflow;

import agentic.workflow.llm.StructuredOutput;

public class WorkflowStep{
    private String name;
    private String prompt;
    private String systemPrompt;
    private StructuredOutput structuredOutput;


    public void setName(String name){ this.name = name; }
    public String getName(){ return name; }

    public void setPrompt(String prompt){ this.prompt = prompt; }
    public String getPrompt(){ return prompt; }

    public void setSystemPrompt(String systemPrompt){ this.systemPrompt = systemPrompt; }
    public String getSystemPrompt(){ return systemPrompt; }

    public void setStructuredOutput(StructuredOutput structuredOutput){
        this.structuredOutput = new StructuredOutput(structuredOutput);
    }
    public StructuredOutput getStructuredOutput(){
        return new StructuredOutput(structuredOutput);
    }


    public WorkflowStep(String name, String prompt, String systemPrompt, StructuredOutput structuredOutput){
        if(name.isEmpty() || prompt.isEmpty() || systemPrompt.isEmpty() || structuredOutput == null){
            throw new IllegalArgumentException();
        }
        else{
            this.name = name;
            this.prompt = prompt;
            this.systemPrompt = systemPrompt;
            this.structuredOutput = new StructuredOutput(structuredOutput);
        }
    }

    public WorkflowStep(WorkflowStep other){
        this.name = other.name;
        this.prompt = other.prompt;
        this.systemPrompt = other.systemPrompt;
        this.structuredOutput = new StructuredOutput(other.structuredOutput);
    }

    public boolean expectsStructuredOutput(){
        if(structuredOutput.size() > 0){
            return true;
        }
        return false;
    }

    public String simulateResponse(){
        String response;
        switch(structuredOutput.getSchemaTypes()[0]){
            case INT:
                response = "0";
                break;
            case STRING:
                response = "sample";
                break;
            case BOOLEAN:
                response = "true";
                break;
            case LIST_INT:
                response = "[1,2,3]";
                break;
            case LIST_STRING:
                response = "[\"a\",\"b\"]";
                break;
            case MAP_STRING_STRING:
                response = "{\"kulcs\":\"érték\"}";
                break;
            default:
                response = "";
                break;
        }
        return response;
    }

}