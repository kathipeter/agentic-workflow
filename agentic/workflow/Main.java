package agentic.workflow;

import agentic.workflow.llm.SchemaType;
import agentic.workflow.llm.StructuredOutput;
import java.io.IOException;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        try {
            Agent agent;

            if (args.length > 0) {
                String filename = args[0];
                System.out.println("Agent betoltese fajlbol: " + filename);
                agent = Agent.loadAgent(filename);
            } else {
                System.out.println("Nincs megadott fajl, minta agent letrehozasa...");
                agent = createSampleAgent();
            }

            System.out.println("Agent neve: " + agent.getName());
            System.out.println("Lepesek szama: " + agent.getStepCount());
            System.out.println("--------------------------------------------------");
            agent.run();

            WorkflowStep firstStep = agent.getSteps().isEmpty() ? null : agent.getSteps().get(0);
            if (firstStep != null) {
                WorkflowStep found = agent.findStepByName(firstStep.getName());
                if (found != null) {
                    System.out.println("--------------------------------------------------");
                    System.out.println("Keresett lepes: " + found.getName());
                    System.out.println("Elvart strukturalt kimenet: " + found.expectsStructuredOutput());
                    System.out.println("Semtipusok: " + Arrays.toString(found.getStructuredOutput().getSchemaTypes()));
                }
            }

        } catch (WorkflowFormatException e) {
            System.err.println("Workflow formatumhiba: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Fajlbeolvasasi hiba: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Ervenytelen adat: " + e.getMessage());
        }
    }

    private static Agent createSampleAgent() {
        Agent agent = new Agent("Demo Workflow Agent");

        agent.addStep(new WorkflowStep(
                "ParseInput",
                "Alakitsd at a bemeneti szoveget szamma",
                "Szigoruan csak egesz szamot adj vissza",
                new StructuredOutput(new SchemaType[]{SchemaType.INT})
        ));

        agent.addStep(new WorkflowStep(
                "Summarize",
                "Foglald ossze az eredmenyt roviden",
                "Legyel tomor es targyilos",
                new StructuredOutput(new SchemaType[]{SchemaType.STRING})
        ));

        return agent;
    }
}