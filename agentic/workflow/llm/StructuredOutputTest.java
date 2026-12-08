package agentic.workflow.llm;

import static org.junit.jupiter.api.Assertions.*;
import module org.junit.jupiter;

public class StructuredOutputTest{
    @Test
    public void testContainsExistingType(){
        SchemaType[] s = {SchemaType.INT};
        assertEquals(true, new StructuredOutput(s).contains(SchemaType.INT));
    }

    @Test
    public void testContainsMissingType(){
        SchemaType[] s = {SchemaType.INT};
        assertEquals(false, new StructuredOutput(s).contains(SchemaType.STRING));
    }

    @Test
    public void testSize(){
        SchemaType[] s = {SchemaType.INT, SchemaType.STRING};
        assertEquals(2, new StructuredOutput(s).size());
    }
}