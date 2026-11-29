package _06_How_Many_Are_Smaller_Than_Me;


public class HowManyAreSmallerThanMe {

    /*
     * Given an AVLTree filled with the random numbers from 1 to 20, and a
     * single number within the AVL Tree, figure out how many numbers in the
     * AVLTree are smaller than the provided number and return the result.
     * 
     * You may want to create a helper method to search through the AVLTree and
     * count iteratively or recursively.
     */

    public int howManyAreSmallerThanMe(AVLTree<Integer> avlTree, int me) {
    	int count = 0;
    	Node<AVLTree> temp;
    	while(true) {
    		avlTree.search(me).getLeft();
    	}
        return 0;

    }

}
