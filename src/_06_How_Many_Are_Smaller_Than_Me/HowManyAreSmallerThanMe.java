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
	int count = 0;

	public int howManyAreSmallerThanMe(AVLTree<Integer> avlTree, int me) {
		Boolean end = false;
		AVLNode<Integer> temp = avlTree.getRoot();
		AVLNode<Integer> og = avlTree.search(me);
		while (end == false) {
			if(temp.getValue()<og.getValue()) {
				count+=1;
				temp=temp.getRight();
			}
		}
		return count;

	}

	public void smallerThan(AVLNode<Integer> node) {
		boolean end = false;
		AVLNode<Integer> temp = node;
		AVLNode<Integer> getLeft = temp;
		AVLNode<Integer> getRight = temp;
	
		while(true) {
			if(temp.getLeft()!=null) {
				getLeft=temp.getLeft();
				count+=1;
			}
			else {
				break;
			}
			if(temp.getRight()!=null) {
				getRight=temp.getRight();
				count+=1;
			}
			else {
				break;
			}
			temp=temp.getLeft();
		}
	}
	public void greaterThan(AVLNode<Integer> node) {
		boolean end = false;
		AVLNode<Integer> temp = node;
		AVLNode<Integer> getLeft = temp;
		AVLNode<Integer> getRight = temp;
		while(end == false) {
			if(temp.getLeft()!=null) {
				getLeft=temp.getLeft();
				count+=1;
			}
			if(temp.getRight()!=null) {
				getRight=temp.getRight();
				count+=1;
			}
			temp=temp.getLeft();
		}
	}
}
