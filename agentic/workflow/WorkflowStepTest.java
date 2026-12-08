package agentic.workflow;

import static org.junit.jupiter.api.Assertions.*;
import module org.junit.jupiter;
import agentic.workflow.llm.*;

public class WorkflowStepTest{
    @Test
    public void testExpectsStructuredOutput(){
        SchemaType[] s = {SchemaType.INT};
        WorkflowStep workflowStep = new WorkflowStep("name", "prompt", "systemPrompt", new StructuredOutput(s));
        assertEquals(true, workflowStep.expectsStructuredOutput());
    }
}