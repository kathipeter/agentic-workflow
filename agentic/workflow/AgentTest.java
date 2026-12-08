package agentic.workflow;

import static org.junit.jupiter.api.Assertions.*;
import module org.junit.jupiter;
import agentic.workflow.llm.*;
import agentic.workflow.*;
import java.io.IOException;

public class AgentTest{

    @Test
    public void testStepCount(){
        Agent agent = new Agent("agentName");
        assertEquals(0,agent.getStepCount());
        SchemaType[] s = {SchemaType.STRING};
        agent.addStep(new WorkflowStep("testName", "testPrompt", "testSystemPrompt", (new StructuredOutput(s))));
        assertEquals(1,agent.getStepCount());
    }

    @Test
    public void testAddDuplicateStepRejected(){
        Agent agent = new Agent("agentName");
        SchemaType[] s = {SchemaType.STRING};
        agent.addStep(new WorkflowStep("testName", "testPrompt", "testSystemPrompt", (new StructuredOutput(s))));
        try{
            agent.addStep(new WorkflowStep("testName", "testPrompt", "testSystemPrompt", (new StructuredOutput(s))));
            fail("A metódus kivételt kellet volna dobjon");
        }
        catch(IllegalArgumentException e){
            assertEquals("Ez a lépés már létezik", e.getMessage());
        }
    }

    @Test
    public void findStepByName(){
        Agent agent = new Agent("agentName");
        SchemaType[] s = {SchemaType.STRING};
        agent.addStep(new WorkflowStep("testName", "testPrompt", "testSystemPrompt", (new StructuredOutput(s))));
        SchemaType[] i = {SchemaType.INT};
        WorkflowStep result = new WorkflowStep("a", "b", "c", (new StructuredOutput(i)));
        result = agent.findStepByName("testName");

        assertEquals("testName", result.getName());
        assertEquals("testPrompt", result.getPrompt());
        assertEquals("testSystemPrompt", result.getSystemPrompt());
        SchemaType[] expected = {SchemaType.STRING};
        assertArrayEquals(expected, result.getStructuredOutput().getSchemaTypes());
    }

    @Test
    public void findStepByNameMissing(){
        Agent agent = new Agent("agentName");
        assertEquals(null, agent.findStepByName("missingName"));
    }

    @Test
    public void testLoadAgentSuccess() throws IOException{
        Agent agent = new Agent("Calculator Helper");
        try{
            agent = Agent.loadAgent("agent_CalcHelper.txt");
        }
        catch(WorkflowFormatException e){
            fail("Nem várt exception");
        }

        assertEquals("Calculator Helper", agent.getName());
        assertEquals(2, agent.getStepCount());
    }

    @Test
    public void testLoadAgentRejectsMissingHeader() throws IOException{
        Agent agent = new Agent("Calculator Helper");
        try{
            agent = Agent.loadAgent("agent_CalcHelperMissingHeader.txt");
        }
        catch(WorkflowFormatException e){
            assertEquals("A fájl tartalma hibás formátumú", e.getMessage());
        }
    }

    @Test
    public void testLoadAgentRejectsDuplicateStepNames() throws IOException{
        Agent agent = new Agent("Calculator Helper");
        try{
            agent = Agent.loadAgent("agent_CalcHelperDuplicateNames.txt");
        }
        catch(WorkflowFormatException e){
            assertEquals("Ilyen névvel már létezik lépés", e.getMessage());
        }
    }
}