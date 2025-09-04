/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: Leaderboard Iterator class
// Course: CS 300 Fall 2024
//
// Author: Praneeth Gorrepati
// Email: pgorrepati@wisc.edu
// Lecturer: Blerina Gkotse
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: none
// Online Sources: docs.oracle.com,javapoint.com, and geeksforgeeks.org to check to find certain
/////////////////////////////// methods and understand
/////////////////////////////// what some methods did
//
//
///////////////////////////////////////////////////////////////////////////////
import java.util.Iterator;
import java.util.NoSuchElementException;
/**
 * the Leaderboard Iterator class returns the next iterated node for the given leaderboard.
 *
 */
public class LeaderboardIterator implements Iterator<Player> {
  private LinkedStack<BSTNode<Player>> stack;
  private int left;

  /**
   * Constructs a new iterator for the given leaderboard.
   *
   * @param BSTNode<Player> root The root node of the leaderboard tree.
   * @param int             size The total number of nodes in the leaderboard.
   */
  public LeaderboardIterator(BSTNode<Player> root, int size) {
    stack = new LinkedStack<>();
    left = size;
    pushLeft(root);
  }

  /**
   * adds all left children of the given node onto the stack.
   *
   * @param BSTNode<Player>node for the starting node.
   */
  private void pushLeft(BSTNode<Player> node) {
    while (node != null) {
      stack.push(node);
      node = node.getLeft();
    }
  }

  /**
   * returns the Player of the node that comes was added last to the LinkedStack
   * 
   * @Override hasNext method in Iterator class
   * @return Player represented by node added last
   */
  @Override
  public boolean hasNext() {
    return left > 0;
  }

  @Override
  /**
   * returns the Player of the node that comes was added last to the LinkedStack
   * 
   * @Override next method in Iterator class
   * @return Player represented by node added last
   */
  public Player next() {
    if (!hasNext()) {
      throw new NoSuchElementException();
    }

    BSTNode<Player> current = stack.pop();
    pushLeft(current.getRight());
    left--;
    return current.getData();
  }

  /**
   * all codes for each method create and store a Linked List based on StackADT
   */
  private static class LinkedStack<T> {
    private LinkedNode<T> top;

    /**
     * adds the value of class T as a node in the LinkedList
     * 
     * @param an object in the same class of T
     */
    public void push(T data) {
      top = new LinkedNode<>(data, top);
    }

    /**
     * removes a node in the LinkedNode in the queue following LIFO
     * 
     * @return the data of a node which has be removed more linkedList
     */
    public T pop() {
      if (top == null) {
        throw new NoSuchElementException();
      }
      T data = top.data;
      top = top.next;
      return data;
    }
    /**
     * An class describing a single element of a linkedList. It is comprised of data and a pointer
     * to the next node.
     * 
     * @param <T> the type of data contained in this queue
     */
    private static class LinkedNode<T> {
      private T data;
      private LinkedNode<T> next;

      /**
       * Constructor to initialize a node with data and a reference to the next node.
       *
       * @param data The data to store in this node.
       * @param next Reference to the next node in the list.
       */
      public LinkedNode(T data, LinkedNode<T> next) {
        this.data = data;
        this.next = next;
      }
    }
  }
}
