public class TestBST {

	public static void main(String[] args) {
		BST<Integer> bst = new BST<>();
		
		System.out.println("Initial size: " + bst.size()); //should be 0
		
		//add elements
		bst.add(10);
		bst.add(5);
		bst.add(16);
		bst.add(3);
		bst.add(6);
		bst.add(12);
		bst.add(20);
		
		System.out.println("Size after adding 7 elements: " + bst.size());
		
		String inorderResult = bst.inorder();
		System.out.println("Inorder traversal: " + inorderResult);
		
		System.out.println("Contains 20? " + bst.contains(20));
		System.out.println("Contains 15? " + bst.contains(15));
		
		bst.remove(3);
		System.out.println("Inorder after removing 3: " + bst.inorder());
		System.out.println("Size: " + bst.size()); //should be 6
		
		bst.remove(16);
		System.out.println("Inorder after removing 16: " + bst.inorder());
		System.out.println("Size: " + bst.size()); //should be 5
		
		bst.remove(5);
		System.out.println("Inorder after removing 5: " + bst.inorder());
		System.out.println("Size: " + bst.size()); //should be 4
		
		bst.remove(10);
		System.out.println("Inorder after removing 10: " + bst.inorder());
		System.out.println("Size: " + bst.size()); //should be 3
		
		bst.remove(100);
		System.out.println("Inorder after removing 100: " + bst.inorder());
		System.out.println("Size: " + bst.size()); //should be 3 (100 is not there)
		
		bst.remove(6);
		System.out.println("Inorder after removing 6: " + bst.inorder());
		System.out.println("Size: " + bst.size()); //should be 2
	}

}
