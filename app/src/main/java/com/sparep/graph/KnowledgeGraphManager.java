package com.sparep.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class KnowledgeGraphManager {
    public static class Node {
        public String id;
        public String title;
        public double mastery; // 0.0 to 1.0

        public Node(String id, String title, double mastery) {
            this.id = id;
            this.title = title;
            this.mastery = mastery;
        }
    }

    public static class Link {
        public String id;
        public String sourceId;
        public String targetId;
        public String type;

        public Link(String id, String sourceId, String targetId, String type) {
            this.id = id;
            this.sourceId = sourceId;
            this.targetId = targetId;
            this.type = type;
        }
    }

    private List<Node> nodes = new ArrayList<>();
    private List<Link> links = new ArrayList<>();

    public void addNode(Node node) {
        nodes.add(node);
    }

    public Link connectNodes(String sourceId, String targetId, String type) {
        Link link = new Link(UUID.randomUUID().toString(), sourceId, targetId, type);
        links.add(link);
        return link;
    }

    public List<Node> getNodes() {
        return nodes;
    }

    public List<Link> getLinks() {
        return links;
    }
}
