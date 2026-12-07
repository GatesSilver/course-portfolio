// Name: Steve Gray

#include <iostream>
#include <string>
using namespace std;

//Define the stuct that will be the nodes in the linked list
struct nodeType {
	string name;  //stores a string
	nodeType *next; //pointer to the next link in the node, which is of type nodeType
};

//function prototypes
void insert(string, nodeType*);
void printList(nodeType*);
void wipeList(nodeType*);
int remove(string, nodeType*);
void printMenu();

int main()
{

	string studentName;
	bool cont=true;
	int returnedValue, menuSelection;

	//create the first node and initialize it to an empty string
	nodeType *headNode;
	headNode = new nodeType;
	headNode->name = " ";
	headNode->next = nullptr;

	while (cont) {
		printMenu();

		cin >> menuSelection;

		switch (menuSelection) {
			case 1:
				cin.ignore();
				cout << "Enter the student name" << endl;
				getline(cin, studentName);
				insert(studentName, headNode);
				break;
			case 2:
				cout << "\n\nThe current list contains \n";
				printList(headNode);
				break;
			case 3:
				cin.ignore();
				cout << "\n\nPlease type a name to be remove from the list\n";
				getline(cin, studentName);
				returnedValue = remove(studentName, headNode);
				switch (returnedValue) {
					case 1:
						cout << "\n\nThe node containing "<<studentName<<" was removed.";
						break;
					case 2:
						cout << "\n\nThe node containing "<<studentName<<" has been removed. The list is now empty.";
						break;
					case 3:
						cout << "\n\nRemove failed because the list is empty.";
						break;
					case 4:
						cout << "\n\nRemoved failed: a student named " << studentName << " does not exist. ";
						break;
					default:
						cout << "Unknown return type";
				} //end switch
				break;
			case 4:
				cout << "\n\nDeleting the list";
				wipeList(headNode);
				break;
			case 5:
				cont = false;
				break;
			default:
				cout << "Invalid Selection";
		} //end switch
	} //end while

	system("pause");
    return 0;
}

//insert() adds a string onto the end of the list
void insert(string studentName, nodeType *head) {
	nodeType *temp, *traverse;

	if (head->name == " ")
	{
		//if the name field in the head of the list is empty then this is the first name entered
		head->name = studentName;
	}
	else
	{
		temp = new nodeType; //allocate the memory
		temp->name = studentName;
		temp->next = nullptr;

		traverse = head;
		while (traverse->next != nullptr)
			traverse = traverse->next;

		traverse->next = temp;
	}
}


//printList() traverses the list and outputs the string in each node to the output device
void printList(nodeType *head) {
	nodeType *traverse;
	traverse = head;

	if (traverse->name == " ")
		cout << "The list is empty" << endl;
	else
	{
		while (true)
		{
			cout << traverse->name << endl;
			if (traverse->next != nullptr)
				traverse = traverse->next;
			else break;
		}
	}
}

//wipeList() will traverse the linked list and delete all items in the list, freeing the memory
//a double linked list would make this much more efficient, but we have a single linked list

void wipeList(nodeType *head) {
	nodeType *traverse1, *traverse2;  //pointers used to traverse the linked list

	while (true)
	{
		if (head->next != nullptr)
		{
			traverse1 = head;  //point to head of the linked list
			traverse2 = traverse1->next; //point to the next item in the list
		}
		else
		{
			//if head->next is null then the head is the only node in the list
			cout << "... Not deleting the head node " << head->name << endl;
//			delete head;
			head->name = " "; // Just set the name to a blank space.
			break;
		}

		while (traverse2->next != nullptr)
		{
			//cycle through to the end of the list
			//keep traverse1 one link behind traverse2
			traverse1 = traverse2;
			traverse2 = traverse2->next;
		}

		//now traverse2 is at the end of the list
		cout << "Deleting " << traverse2->name << endl;
		delete traverse2; //delete the item
		traverse1->next = nullptr; //make this is the end of the list now
		}
}


int remove(string name, nodeType *node) {
	/*
	Assumes that first node in list being blank means that the list is empty.
    Returns 1 - The node containing <studentName> has been removed
    Returns 2 - The node containing <studentName> has been removed. The list is now empty.
    Returns 3 - Remove failed because the list is empty.
    Returns 4 - Removed failed: a student named <studentName> does not exist.

	*/
	if (node->name == " ") return 3; // If the head is empty, return code for "list already empty."
	nodeType *currentNode = node; // Keep track of current node for iteration later.
	nodeType *previousNode = node; // Keep track of previous node for setting later.
	if (node->name == name && node->next == nullptr) { // If the head node is a match, and is the only list item
		node->name = " "; // Set head to blank since bypassing cannot not apply.
		return 2; // Return code for "removed, list empty."
	}
	else while (currentNode != nullptr) { // Iterate through all nodes
		if (currentNode->name == name) { // Compare search name to node name
			if (node == currentNode) { // If the first node is the match, set it to the next node instead.
				node->name = node->next->name; // Set this node "to" the next node. Head isn't passed by reference, but members are writable.
				nodeType *toDelete = node->next; // Next node will be unreachable if not saved.
				node->next = node->next->next; // Set the next node
				delete toDelete;
				return 1;
			}
			else {
			previousNode->next = currentNode->next; // Set the previous node to bypass this node and go to the next node.
			delete currentNode; // Free currentNode since it is not the head element.
			return 1; // Return code for "removed, list not empty."
			}
		}
		previousNode = currentNode; // The current node is now the previous node since we will iterate.
		currentNode = currentNode->next; // Go to the next node.
	}
	return 4; // If this code is reached, the search name wasn't found. Return code for "not found."
}

void printMenu() {
	//prints the menu for the user to choose what to do

	cout << "\n\nPlease choose one of the following:\n";
	cout << "1. Enter a new student.\n";
	cout << "2. Print the list.\n";
	cout << "3. Remove a student.\n";
	cout << "4. Wipe the list.\n";
	cout << "5. Exit.\n";
}
