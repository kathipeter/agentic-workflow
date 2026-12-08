package agentic.workflow;

import java.util.ArrayList;
import java.util.List;
import java.io.*;
import agentic.workflow.llm.*;
import java.lang.NullPointerException;

public class Agent{
    private String name;
    private final List<WorkflowStep> steps;

    public String getName(){ return name; }
    public void setName(String name){
        if(name == null || name.isEmpty() || name.isBlank()){
            throw new IllegalArgumentException("Érvénytelen név");
        }
        this.name = name;
    }

    public List<WorkflowStep> getSteps(){
        ArrayList<WorkflowStep> stepsCopy = new ArrayList<WorkflowStep>();
        for(int i = 0; i < steps.size(); i++){
            stepsCopy.add(new WorkflowStep(steps.get(i)));
        }
        return stepsCopy;
    }

    public Agent(String name){
        if(name == null || name.isEmpty() || name.isBlank()){
            throw new IllegalArgumentException("Érvénytelen név");
        }
        this.name = name;
        this.steps = new ArrayList<WorkflowStep>();
    }

    public Agent(){
        this.steps = new ArrayList<WorkflowStep>();
    }


    public void addStep(WorkflowStep step){
        WorkflowStep stepCopy = new WorkflowStep(step);
        if(step == null){
            throw new IllegalArgumentException("A lépés nem lehet `null`");
        }
        for(WorkflowStep w : steps){
            if(w.getName().equals(step.getName())){
                throw new IllegalArgumentException("Ez a lépés már létezik");
            }
        }
        steps.add(stepCopy);
    }

    public int getStepCount(){
        return steps.size();
    }

    public WorkflowStep findStepByName(String stepName){
        if(stepName == null || stepName.isEmpty() || stepName.isBlank()){
            throw new IllegalArgumentException("Érvénytelen név");
        }
        String searchName = stepName.strip();
        for(WorkflowStep w : steps){
            if(w.getName().equals(searchName)){
                return new WorkflowStep(w);
            }
        }
        return null;
    }

    public void run(){
        for(WorkflowStep w : steps){
            System.out.println("Lépés neve: " + w.getName() + ", mintaválasz: " + w.simulateResponse());
        }
    }

    public static Agent loadAgent(String filename) throws IOException, WorkflowFormatException{
        Agent agent = new Agent();
        if(filename == null || filename.isEmpty() || filename.isBlank()){
            throw new IllegalArgumentException("Érvénytelen fájlnév");
        }
        try(BufferedReader br = new BufferedReader(new FileReader(filename))){
            String line;
            while((line = br.readLine()) != null){
                if(line.strip().isEmpty()){
                    continue;
                }
                if(!line.startsWith("AGENT: ")){
                    throw new WorkflowFormatException("A fájl tartalma hibás formátumú");
                }
                String name = line.substring(7);
                agent.setName(name);
                break;
            }
            if(line == null){
                throw new WorkflowFormatException("A fájl tartalma hibás formátumú");
            }
            WorkflowStep workflowStep;
            while((workflowStep = parseStep(br)) != null){
                for(WorkflowStep w : agent.steps){
                    if(w.getName().equals(workflowStep.getName())){
                        throw new WorkflowFormatException("Ilyen névvel már létezik lépés");
                    }
                }
                agent.addStep(workflowStep);
            }
            return agent;
        }
    }

    private static WorkflowStep parseStep(BufferedReader reader) throws IOException, WorkflowFormatException {
        String stepLine = reader.readLine();
        if(stepLine == null){return null;}
        stepLine = stepLine.strip();
        if (!stepLine.equals("STEP")) {
            throw new WorkflowFormatException("Hiányzó STEP kulcsszó!");
        }

        String nameLine = reader.readLine().strip();
        String name = nameLine.substring(5).strip(); 

        String promptLine = reader.readLine().strip();
        String prompt = promptLine.substring(7).strip(); 

        String sysPromptLine = reader.readLine().strip();
        String systemPrompt = sysPromptLine.substring(13).strip(); 

        String outputLine = reader.readLine().strip();
        String outputStr = outputLine.substring(7).strip(); 
        SchemaType[] outputType = {SchemaType.fromString(outputStr)};
        
        if (outputType == null) {
            throw new WorkflowFormatException("Ismeretlen kimeneti típus: " + outputStr);
        }

        String endLine = reader.readLine().strip();
        if (!endLine.equals("ENDSTEP")) {
            throw new WorkflowFormatException("Hiányzó ENDSTEP kulcsszó!");
        }

        return new WorkflowStep(name, prompt, systemPrompt, new StructuredOutput(outputType));
    }

}