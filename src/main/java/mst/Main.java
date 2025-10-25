package mst;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try {
            JSONObject input = JsonUtils.readJSON("src/main/resources/input_graphs.json");
            JSONArray graphs = input.getJSONArray("graphs");
            JSONObject params = input.getJSONObject("params");

            int graphId = params.getInt("graph_id");
            boolean printSteps = params.getBoolean("print_steps");
            double expectedCost = params.getDouble("check_total_cost");

            for (int i = 0; i < graphs.length(); i++) {
                JSONObject graphData = graphs.getJSONObject(i);
                if (graphData.getInt("id") == graphId) {
                    Graph graph = Graph.fromJSON(graphData);
                    Prim.Result result = Prim.run(graph, printSteps);

                    boolean matches = Math.abs(result.totalCost - expectedCost) < 1e-6;

                    JSONObject output = new JSONObject();
                    output.put("graph_id", graphId);
                    output.put("input_stats", graph.getStats());
                    output.put("prim", result.toJSON());
                    output.put("check", matches ? "✅ total_cost matches expected value"
                            : "❌ total_cost mismatch (expected " + expectedCost + ")");

                    JSONObject finalOutput = new JSONObject();
                    finalOutput.put("results", new JSONArray().put(output));

                    Files.write(Paths.get("src/main/resources/output_prim.json"),
                            finalOutput.toString(4).getBytes());

                    System.out.println("Graph ID: " + graphId);
                    System.out.println("MST edges:");
                    result.printEdges();
                    System.out.println("Total cost: " + result.totalCost);
                    System.out.println("Operations: " + result.operationsCount);
                    System.out.println("Execution time: " + result.executionTimeMs + " ms");
                    System.out.println(matches ? "✅ total_cost matches expected value"
                            : "❌ total_cost mismatch");
                    System.out.println("\n✅ Results saved to: src/main/resources/output_prim.json");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
