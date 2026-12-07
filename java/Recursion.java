//Name: Steve Gray

import java.util.ArrayList;
import java.util.List;
import static java.lang.System.out;
import java.util.HashMap;
import java.util.Map;
public class Recursion {
	public static void main(String[] args) {
		DepartmentNode node1 = new DepartmentNode("Bonneville Power Administration", 21, 150000);
		DepartmentNode node2 = new DepartmentNode("Southeastern Power Administration", 11, 190000);
		DepartmentNode node3= new DepartmentNode("Southwestern Power Administration", 15, 110000);
		DepartmentNode node4= new DepartmentNode("Western Area Power Administration", 14, 120000);
		DepartmentNode node5= new DepartmentNode ("Assistant Secretary for Electricity", 12, 191000, node1, node2, node3, node4);
		DepartmentNode node6= new DepartmentNode("Assistant Secretary for Fossil Energy", 10, 100000);
		DepartmentNode node7= new DepartmentNode("Assistant Secretary for Nuclear Energy", 10, 100000);
		DepartmentNode node8= new DepartmentNode("Assistant Secretary for Energy Efficiency and Renewable Energy", 10, 100000);
		DepartmentNode node9 = new DepartmentNode("Office of the Undersecretary of Energy", 10, 100000, node5, node6, node7, node8);
		DepartmentNode node10= new DepartmentNode("Office of Science", 15, 110000);
		DepartmentNode node11 = new DepartmentNode("Office of Artificial Intelligence and Technology", 14, 120000);
		DepartmentNode node12= new DepartmentNode("Office of the Undersecretary for Science", 12, 191000, node10, node11);
		DepartmentNode node13= new DepartmentNode("Chief of Staff", 1, 50000);
		DepartmentNode node14= new DepartmentNode("Ombudsman", 1, 50000);
		DepartmentNode root = new DepartmentNode("Office of the Secretary", 12, 191000, node12, node9, node13, node14);
		// printTreeIterative (root);
		// out.println("Total budget is " + totalBudget (root));
		root.printSubtree(0);
		out.println("Total budget is " + root.totalBudget());
		out.println("The tree has " + root.nodeCount() + " nodes");
		out.println("The average number of employees per tree node is: " + root.employeeCount() / root.nodeCount()
				+ " (" + root.employeeCount() + " employees, " + root.nodeCount() + " nodes" + ")");
	}
	private static void printTreeIterative (DepartmentNode root) {
		Map<DepartmentNode, Integer> nodeLevelMap = new HashMap<>();
		List<DepartmentNode> stack = new ArrayList<>();
		stack.add(root);
		nodeLevelMap.put(root, 0);
		while (!stack.isEmpty()) {
			// pop a node from the stack
			DepartmentNode currentNode = stack.remove(stack.size() - 1);
			// process the node
			int currentNodeLevel = nodeLevelMap.get(currentNode);
			for (int i = 0; i < currentNodeLevel; i++)
				out.print(" ");
			out.println(currentNode.name);
			// push each of the current node's children on to the stack
			for (DepartmentNode child : currentNode.children) {
				stack.add(child);
				nodeLevelMap.put(child, currentNodeLevel + 1);
			}
		}
	}
	private static int totalBudget (DepartmentNode root) { 
		List<DepartmentNode> stack = new ArrayList<>();
		stack.add(root);
		int totalBudget = 0;
		while (!stack.isEmpty()) {
			// pop a node from the stack 
			DepartmentNode currentNode = stack.remove(stack.size() - 1);
			// process the node
			totalBudget += currentNode.budget;
			// push each of the current node's children on to the stack
			for (DepartmentNode child : currentNode.children) {
				stack.add(child);
			}
		}
		return totalBudget;
	}
}
class DepartmentNode {
	String name; 
	int employees;
	int budget;
	List<DepartmentNode> children = new ArrayList<>();
	public DepartmentNode(String name, int employees, int budget, DepartmentNode... children) {
		super();
		this.name = name;
		this.employees = employees;
		this.budget = budget;
		for (DepartmentNode child : children) 
			this.children.add(child);
	}
	public void printSubtree (int level) { 
		for (int i = 0; i < level; i++)
			out.print(" ");
		out.println(name);

		for (DepartmentNode child : children)
			child.printSubtree(level + 1);
	}
	public int totalBudget() {
		int answer = budget;
		for (DepartmentNode child : children) answer += child. totalBudget();
		return answer;
	}
	public int nodeCount() {
		int answer = 1;
		for (DepartmentNode child : children)
			answer += child.nodeCount();
		return answer;
	}
	public int employeeCount() {
		int answer = employees;
		for (DepartmentNode child : children)
			answer += child.employeeCount();
		return answer;
	}
}