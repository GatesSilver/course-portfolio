//Name: Steve Gray

import static java.lang.System.out;
import java.util.ArrayList;
import java.util.List;
class GraphNode {
	int id;
	List<GraphNode> children = new ArrayList<>();
	boolean isExit = false;
	public GraphNode (int id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return ((Integer) id).toString();
	}
}
public class Graphs {
	public static void main(String[] args) {
		List<GraphNode> nodes = new ArrayList<>();
		for (int i = 0; i < 20; i++)
			nodes.add(new GraphNode (i+1));
		nodes.get(15).isExit = true;
		nodes.get(9).isExit = true;
		nodes.get(19).isExit = true;
		System.out.println("For exits 16, 10, and 20...");
//		nodes.get(8).isExit = true;
//		nodes.get(5).isExit = true;
		// Connect nodes.
		connect (nodes, 1, 2);
		connect (nodes, 2, 3);
		connect (nodes, 3, 4);
		connect(nodes, 4, 5);
		connect(nodes, 1, 6);
		connect(nodes, 3, 8);
		connect (nodes, 4, 9);
		connect (nodes, 7, 8);
		connect(nodes, 6, 11);
		connect (nodes, 7, 12);
		connect (nodes, 9, 14);
		connect (nodes, 10, 15);
		connect(nodes, 11, 12); 
		connect(nodes, 14, 15);
		connect (nodes, 13, 18);
		connect(nodes, 15, 20); 
		connect(nodes, 16, 17);
		connect (nodes, 17, 18);
		connect (nodes, 18, 19);
		connect(nodes, 19, 20);
		List<GraphNode> visited = new ArrayList<>();
		List<GraphNode> path = new ArrayList<>();
		List<List<GraphNode>> pathList = new ArrayList<>();
		// Pass a list of paths, pathList, to write to
		solve(nodes.get(2), visited, path, pathList);
		out.println(pathList.size() > 0 ? "These exit paths have been found:" : "No exit paths found.");
		// Print all of the paths
		for (List<GraphNode> p : pathList) {
			for (GraphNode pathNode: p) out.print(pathNode.id +" ");
			System.out.println();
		}
	}
	// Method takes a list of paths to write to
	private static boolean solve(GraphNode node, List<GraphNode> visited, List<GraphNode> path, List<List<GraphNode>> paths) {
		visited.add(node);
		path.add(node);
		// If this node is an exit
		if (node.isExit) {
			// Add to the passed-in list of exit paths 
			paths.add(new ArrayList<>(path));
		}
		for (GraphNode child: node.children)
			if (!visited. contains (child))
				if (solve(child, visited, path, paths))
					return true;
		path.remove(path.size()-1);
		return false;
	}
	private static void connect (List<GraphNode> nodes, int nodeId1, int nodeId2) {
		nodes.get(nodeId1 - 1).children.add(nodes.get(nodeId2 - 1));
		nodes.get(nodeId2 - 1).children.add(nodes.get(nodeId1 - 1));
	}
}