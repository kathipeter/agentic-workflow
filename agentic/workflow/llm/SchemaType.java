package agentic.workflow.llm;

import java.util.ArrayList;
import java.util.Arrays;

public enum SchemaType{
        INT,
        STRING,
        BOOLEAN,
        LIST_INT,
        LIST_STRING,
        MAP_STRING_STRING;

        public static SchemaType fromString(String text){
                for(SchemaType s : SchemaType.values()){
                        if(text.equals(s.name())){
                                return s;
                        }
                }
                return null;
        }
}