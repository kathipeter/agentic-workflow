package agentic.workflow.llm;

import java.util.Arrays;

public class StructuredOutput{
    private final SchemaType[] schemaTypes;

    public StructuredOutput(SchemaType[] schemaType){
        if(schemaType.length == 0 || schemaType == null){
            throw new IllegalArgumentException("Legalabb egy sematipust meg kell adni!");
        }
        for(SchemaType s : schemaType){
            if(s == null){
                throw new NullPointerException("A megadott sematípusok kozott nem lehet `null`!");
            }
        }
        this.schemaTypes = Arrays.copyOf(schemaType, schemaType.length);
    }

    public StructuredOutput(StructuredOutput other){
        this.schemaTypes = Arrays.copyOf(other.schemaTypes, other.schemaTypes.length);
    }

    public SchemaType[] getSchemaTypes(){
        return schemaTypes.clone();
    }

    public boolean contains(SchemaType schemaType){
        for(SchemaType s : this.schemaTypes){
            if(schemaType.equals(s)){
                return true;
            }
        }
        return false;
    }

    public int size(){
        return schemaTypes.length;
    }
}