#include <iostream>
#include <vector>
#include <memory>
using namespace std;

// Node structure for Binary Tree
struct Node {
    int data;
    Node* left;
    Node* right;
    Node(int val) : data(val), left(NULL), right(NULL) {}
};

// Function to create a simple binary tree from vector data
Node* createBinaryTree(const vector<int>& data) {
    if (data.empty()) return NULL;

    Node* root = new Node(data[0]);
    Node* current = root;
    for (size_t i = 1; i < data.size(); ++i) {
        if (!current->left)
            current->left = new Node(data[i]);
        else if (!current->right)
            current->right = new Node(data[i]);
        else
            current = current->left;  // continue linking nodes
    }
    return root;
}

int main() {
    // Test Case 1: Small Data
    vector<int> smallData = {10, 20, 30};
    cout << "Test Case 1 – Small Data (10, 20, 30)\n";
    
    // Array
    cout << "Array: Less memory, fixed size.\n";
    int arr1[3] = {10, 20, 30};

    // Binary Tree
    Node* tree1 = createBinaryTree(smallData);
    cout << "Binary Tree: Slightly more memory (pointers), but flexible.\n\n";

    // Test Case 2: Large Data
    vector<int> largeData = {100, 200, 300};
    cout << "Test Case 2 – Large Data (100, 200, 300)\n";

    // Array
    cout << "Array: High memory use, fixed size, resizing wastes space.\n";
    int arr2[3] = {100, 200, 300};

    // Binary Tree
    Node* tree2 = createBinaryTree(largeData);
    cout << "Binary Tree: Moderate memory, dynamic growth, efficient use.\n";

    return 0;
}
