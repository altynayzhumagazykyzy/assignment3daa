package mst;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;

public class Prim {

    public static class Result {
        List<Edge> mstEdges = new ArrayList<>();
        double totalCost = 0;
        int operationsCount = 0;
        double executionTimeMs = 0;

        public JSONObject toJSON() {
            JSONArray edgeArray = new JSONArray();
            for (Edge e : mstEdges) {
                JSONObject edgeObj = new JSONObject();
                edgeObj.put("from", e.from);
                edgeObj.put("to", e.to);
                edgeObj.put("weight", e.weight);
                edgeArray.put(edgeObj);
            }
            JSONObject obj = new JSONObject();
            obj.put("mst_edges", edgeArray);
            obj.put("total_cost", totalCost);
            obj.put("execution_time_ms", executionTimeMs);
            obj.put("operations_count", operationsCount);
            return obj;
        }

        public void printEdges() {
            for (Edge e : mstEdges)
                System.out.println(e.from + " - " + e.to + " (" + e.weight + ")");
        }
    }

    public static Result run(Graph graph, boolean printSteps) {
        long start = System.nanoTime();
        Result result = new Result();

        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingDouble(e -> e.weight));
        String startNode = graph.nodes.get(0);
        visited.add(startNode);
        pq.addAll(graph.adjacencyList.get(startNode));

        while (!pq.isEmpty() && visited.size() < graph.nodes.size()) {
            Edge edge = pq.poll();
            result.operationsCount++;
            if (visited.contains(edge.to)) continue;

            result.mstEdges.add(edge);
            result.totalCost += edge.weight;
            visited.add(edge.to);

            if (printSteps) {
                System.out.println("Selected edge: " + edge.from + " - " + edge.to + " (" + edge.weight + ")");
            }

            for (Edge next : graph.adjacencyList.get(edge.to)) {
                if (!visited.contains(next.to)) pq.offer(next);
            }
        }

        long end = System.nanoTime();
        result.executionTimeMs = (end - start) / 1_000_000.0;
        return result;
    }
}
