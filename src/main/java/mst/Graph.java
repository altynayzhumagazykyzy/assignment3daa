package mst;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;

public class Graph {
    public List<String> nodes;
    public Map<String, List<Edge>> adjacencyList = new HashMap<>();

    public Graph(List<String> nodes) {
        this.nodes = nodes;
        for (String node : nodes) adjacencyList.put(node, new ArrayList<>());
    }

    public void addEdge(String from, String to, double weight) {
        adjacencyList.get(from).add(new Edge(from, to, weight));
        adjacencyList.get(to).add(new Edge(to, from, weight));
    }

    public static Graph fromJSON(JSONObject json) {
        List<String> nodes = new ArrayList<>();
        JSONArray nodeArray = json.getJSONArray("nodes");
        for (int i = 0; i < nodeArray.length(); i++)
            nodes.add(nodeArray.getString(i));

        Graph graph = new Graph(nodes);
        JSONArray edges = json.getJSONArray("edges");
        for (int i = 0; i < edges.length(); i++) {
            JSONObject e = edges.getJSONObject(i);
            graph.addEdge(e.getString("from"), e.getString("to"), e.getDouble("weight"));
        }
        return graph;
    }

    public JSONObject getStats() {
        JSONObject stats = new JSONObject();
        stats.put("vertices", nodes.size());
        int edgeCount = 0;
        for (List<Edge> edges : adjacencyList.values()) edgeCount += edges.size();
        stats.put("edges", edgeCount / 2);
        return stats;
    }
}

