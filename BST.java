import java.util.Stack;

public class BST<T extends Comparable<? super T>>{

	class Node<T extends Comparable<? super T>>{
		Node<T> left, right;
		T elem;
		
		Node(){
			this.left = null;
			this.right = null;
		}
		
		
		
		public String toString(){
			String leftString = "[Left: ";
			String rightString = "[Right: ";
			String str = "";
			
			if(left != null){
				leftString = leftString + left.toString();
			}
			
			if(right != null){
				rightString = rightString + right.toString();
			}
			
			leftString += "]";
			rightString += "]";
			
			return leftString + ", " + elem + ", " + rightString;
			
		}
	}
	
	private Node<T> root;
	
	private int size = 0;
	
	
	/**
	 * @param elem: The element to insert into the tree
	 *
	 * Implement a method to insert elem into the BST.
	 */ 
	public void add(T elem){
		Node<T> newNode = new Node<>();
		newNode.elem = elem;
		
		//empty tree
		if(root == null) {
			root = newNode;
			size++;
			return;
		}
		
		Node<T> current = root;
		Node<T> parent = null;
		
		while(current != null) {
			parent = current;
			int compare = elem.compareTo(current.elem);
			
			if(compare < 0) {
				current = current.left;
			}
			else {
				//duplicates and compare > 0
				current = current.right;
			} 
			
		}
		
		if(elem.compareTo(parent.elem)< 0) 
		{
			parent.left = newNode;
		}
		else 
		{
			parent.right = newNode;
		}
		size++;
	}
	
	
	
	/**
	 * @param elem: The element to remove from the tree.
	 * 
	 * Removes the first instance of elem found in the tree, as follows
	 *		- If elem is at the root, then remove the root
	 *		- Else if elem is in the left subtree, then remove elem from the left subtree (applying this rule to the left subtree)
	 *		- Else if elem is in the right subtree, then remove elem from the right subtree (applying this rule to the right subtree)
	 *
	 * Implement method **iteratively** rather than using recursion
	 */
	public void remove(T elem){
		Node<T> parent = null;
		Node<T> current = root;
		
		//find node to remove
		while(current != null && !current.elem.equals(elem)) {
			
			parent = current;
			
			if(elem.compareTo(current.elem)< 0) 
			{
				current = current.left;
			}
			else 
			{
				current = current.right;
			}
		}
		
		if(current == null) return; // element not found
		
		// no child
		if(current.left == null && current.right == null) {
			
			if(current == root) 
			{
				root = null;
			}
			else if(parent.left == current) 
			{
				parent.left = null;
			}
			else 
			{
				parent.right = null;
			}
			
		}
		//only left child
		else if(current.left!= null && current.right == null) {
			
			if(current == root) {
				
				root = current.left;
			}
			else if(parent.left == current) {
				
				parent.left = current.left;
			}
			else 
			{
				parent.right = current.left;
			}
		}
		// only right child 
		else if(current.left == null && current.right != null) {
			
			if(current == root) {
				root = current.right;
			} 
			else if (parent.left == current) {
				parent.left = current.right;
			}
			else {
				parent.right = current.right;
			}
		}
		// two children
		else {
			
			//find smallest element in the right subtree
			Node<T> nextParent = current;
			Node<T> next = current.right;
			
			while(next.left != null) {
				nextParent = next;
				next = next.left;
			}
			
			//replace current element with next element
			current.elem = next.elem;
			
			//remove the next node
			if(nextParent.left == next) 
			{
				
				nextParent.left = next.right;
			}
			else 
			{
				nextParent.right = next.right;
			}
		}
		
		size--;
		
	}
	
	
	/**
	 * @param elem: The element to search for in the tree
	 * @return boolean: true if elem exists, and false otherwise
	 *
	 **iteratively** rather than using recursion
	 */
	public boolean contains(T elem){
		Node<T> current = root;
		
		while(current != null) {
			int compare = elem.compareTo(current.elem);
			if(compare == 0) 
			{
				return true;
			}
			else if(compare < 0)
			{
				current = current.left;
			}
			else 
			{
				current = current.right;
			}
		}
		return false;
	}
	
	
	/**
	 * @return int, the number of elements in the tree
	 *
	 * This method should take O(1) steps; think about how to use a 
	 * size instance variable.
	 */
	public int size(){
		return size;
	}
	
	
	/**
	 * @return String: A comma-separated sequence corresponding 
	 *				   to the inorder traversal of the tree
	 */ 
	public String inorder(){
		if (root == null) {
			return "";
		}
		
		Stack<Node<T>> stack = new Stack<>();
		Node<T> current = root;
		String result = "";
		
		while(current != null || !stack.isEmpty()) {
			
			while(current != null) {
				
				stack.push(current);
				current = current.left;
			}
			current = stack.pop();
			
			if(result.isEmpty()) 
			{
				result += current.elem;
			}
			else 
			{
				result += "," + current.elem;
			}
			
			current = current.right;
		}
		
		return result;
		
	}
	
	
	public String toString(){ 
		if(root == null){
			return "[]";
		}
		
		return root.toString(); 
	}
	
}