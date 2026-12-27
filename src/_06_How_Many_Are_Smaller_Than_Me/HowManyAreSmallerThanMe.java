package _06_How_Many_Are_Smaller_Than_Me;

import _03_Intro_to_Binary_Trees.Node;
import _05_Intro_to_AVL_Trees.AVLNode;
import _05_Intro_to_AVL_Trees.AVLTree;

public class HowManyAreSmallerThanMe {

	/*
	 * Given an AVLTree filled with the random numbers from 1 to 20, and a single
	 * number within the AVL Tree, figure out how many numbers in the AVLTree are
	 * smaller than the provided number and return the result.
	 * 
	 * You may want to create a helper method to search through the AVLTree and
	 * count iteratively or recursively.
	 */

	public int howManyAreSmallerThanMe(AVLTree<Integer> avlTree, int me) {
		Boolean end = false;
		AVLNode<Integer> temp = avlTree.getRoot();
		AVLNode<Integer> og = avlTree.search(me);
		
		int count = countNodes(og.getLeft());
		System.out.println(countNodes(og.getLeft()));
		if(og.getValue()<temp.getValue()) {
			while(temp!=og) {
				if(temp.getLeft().getValue() <og.getValue()) {
					countNodes(temp.getLeft());
				}
				if(temp.getRight().getValue()<og.getValue()) {
					
				}
			}
		}
				
				// check the left 
				// check the right 
				// continue until there's no more nodes.


//		
//		while (end == false) {
//			if(temp.getValue()<og.getValue()) {
//				count+=1;
//				temp=temp.getRight();
//			}
//		}
		return count;

	}
	
	public int countNodes(AVLNode node) {
		if(node.getLeft() == null && node.getRight() == null) {
			return 1;
		}
		if(node.getRight()==null) {
			return countNodes(node.getLeft())+1;
		}
		if(node.getLeft()==null) {
			return countNodes(node.getRight())+1;
		}
		
		
		return countNodes(node.getLeft()) + countNodes(node.getRight()) +1;
	}
	
	
	

//	public void smallerThan(AVLNode<Integer> node) {
//		boolean end = false;
//		AVLNode<Integer> temp = node;
//		AVLNode<Integer> getLeft = temp;
//		AVLNode<Integer> getRight = temp;
//	
//			if(temp.getLeft()!=null) {
//				getLeft=temp.getLeft();
//				count+=1;
//			}
//
//			if(temp.getRight()!=null) {
//				getRight=temp.getRight();
//				count+=1;
//			}
//
//			if(temp.getLeft()!=null && temp.getRight() !=null) {
//				smallerThan(getLeft);
//				smallerThan(getRight);
//			}
//			if(temp.getLeft()!=null) {
//				smallerThan(getLeft);
//			}
//			if(temp.getRight() !=null) {
//				smallerThan(getRight);
//			}
//			
//		}
//	

}
