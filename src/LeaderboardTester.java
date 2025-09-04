/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: Leaderboard tester class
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
/**
 * Tester class for testing the functionality of the player, Leaderboard, and LeaderboardIterator
 * classes
 */
public class LeaderboardTester {

  /////////////////////////////////////////// COMPARE TO ///////////////////////////////////////////
  /**
   * Check multiple senarios of how a player could be compared
   *
   * @return true if all senarios return expected result else false 
   */
  public static boolean testPlayerCompareTo() {
    boolean test1 = testCompareToDiffScore();
    boolean test2 = testCompareToSameScoreDiffName();
    boolean test3 = testCompareToEqual();
    if (!test1)
      System.out.print("diffScore FAIL ");
    if (!test2)
      System.out.print("diffName FAIL ");
    if (!test3)
      System.out.print("equals FAIL ");
    return test1 && test2 && test3;
  }
  /**
   * Check if two players with different scores results in expected result
   *
   * @return true if the result was expected else false 
   */
  private static boolean testCompareToDiffScore() {
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Alexa", 2000);
    if (player2.compareTo(player1) <= 0) {
      return false;
    }
    return true;
  }
  /**
   * Check if two players with same scores but different names results in expected result
   *
   * @return true if the result was expected else false 
   */
  private static boolean testCompareToSameScoreDiffName() {
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Eve", 1000);
    if (player2.compareTo(player1) <= 0) {
      return false;
    }
    return true;
  }
  /**
   * Check if two players with same scores and names results in expected result
   *
   * @return true if the result was expected else false 
   */
  private static boolean testCompareToEqual() {
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Alexa", 1000);
    if (player2.compareTo(player1) != 0) {
      return false;
    }
    return true;
  }

  ///////////////////////////////////////// LOOKUP: NAME /////////////////////////////////////////
  /**
   * Check multiple senarios of how a player could be lookup in a leaderboard object
   *
   * @return true if all senarios return expected result else false 
   */
  public static boolean testNameLookup() {
    boolean test1 = testLookupRoot();
    boolean test2 = testLookupLeft();
    boolean test3 = testLookupRight();
    boolean test4 = testLookupNotPresent();
    if (!test1)
      System.out.print("lookupRoot FAIL ");
    if (!test2)
      System.out.print("lookupLeft FAIL ");
    if (!test3)
      System.out.print("lookupRight FAIL ");
    if (!test4)
      System.out.print("lookupNotPresent FAIL");
    return test1 && test2 && test3 && test4;
  }

  // HINT: for these testers, add one Player at the root and then build the rest of the tree
  // manually
  // using the reference returned by getRoot(), so that you are not relying on the correctness of
  // the addPlayer() method.

  private static boolean testLookupRoot() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);
    leaderboard.addPlayer(player1);
    if (leaderboard.lookup(player1.getName()) == null) {
      return false;
    }
    return true;
  }
  /**
   * Check if second player with lower score is returned properly 
   *
   * @return true if the result was expected else false 
   */
  private static boolean testLookupLeft() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 3000);
    Player player2 = new Player("Eve", 2000);
    leaderboard.addPlayer(player1);
    BSTNode<Player> left = new BSTNode<>(player2);
    leaderboard.getRoot().setLeft(left);
    if (leaderboard.lookup(player2.getName()) == null) {
      return false;
    }
    return true;
  }
  /**
   * Check if second player with higher score is returned properly 
   *
   * @return true if the result was expected else false 
   */
  private static boolean testLookupRight() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 3000);
    Player player2 = new Player("Adam", 4000);
    leaderboard.addPlayer(player1);
    BSTNode<Player> right = new BSTNode<>(player2);
    leaderboard.getRoot().setRight(right);
    if (leaderboard.lookup(player2.getName()) == null) {
      return false;
    }
    return true;
  }
  /**
   * Check if a non existing second player is not returned properly 
   *
   * @return true if the result was expected else false 
   */
  private static boolean testLookupNotPresent() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 3000);
    Player player2 = new Player("Adam", 4000);
    Player player3 = new Player("Eve", 2000);
    leaderboard.addPlayer(player1);
    BSTNode<Player> right = new BSTNode<>(player2);
    leaderboard.getRoot().setRight(right);
    if (leaderboard.lookup(player3.getName()) != null) {
      return false;
    }
    return true;
  }

  //////////////////////////////////////////// ADD ////////////////////////////////////////////
  /**
   * Check multiple senarios of how a player could be added to a leaderbaord object
   *
   * @return true if all senarios return expected result else false 
   */
  public static boolean testAdd() {
    boolean test1 = testAddPlayerEmpty();
    boolean test2 = testAddPlayer();
    boolean test3 = testAddPlayerDuplicate();
    if (!test1)
      System.out.print("addEmpty FAIL ");
    if (!test2)
      System.out.print("addPlayer FAIL ");
    if (!test3)
      System.out.print("addDuplicate FAIL ");
    return test1 && test2 && test3;
  }
  /**
   * Check if properly add player to empty leaderboard
   *
   * @return true if the result was expected else false 
   */
  private static boolean testAddPlayerEmpty() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);

    if (!leaderboard.addPlayer(player1)) {
      return false;
    }

    return leaderboard.getRoot().getData().equals(player1);
  }
  /**
   * Check if properly add player to non-empty leaderboard
   *
   * @return true if the result was expected else false 
   */
  private static boolean testAddPlayer() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Eve", 2000);
    Player player3 = new Player("Bob", 3000);

    if (!leaderboard.addPlayer(player2)) {
      return false;
    }
    if (!leaderboard.addPlayer(player1)) {
      return false;
    }
    if (!leaderboard.addPlayer(player3)) {
      return false;
    }

    if (!leaderboard.getRoot().getData().equals(player2)
        || !leaderboard.getRoot().getLeft().getData().equals(player1)
        || !leaderboard.getRoot().getRight().getData().equals(player3)) {
      return false;
    }

    if (leaderboard.getRoot().getLeft().getData()
        .compareTo(leaderboard.getRoot().getRight().getData()) >= 0) {
      return false;
    }

    return leaderboard.lookup("Alexa") != null && leaderboard.lookup("Eve") != null
        && leaderboard.lookup("Bob") != null && leaderboard.size() == 3;
  }
  /**
   * Check if properly same player player already existing in leaderboard
   *
   * @return true if the result was expected else false 
   */
  private static boolean testAddPlayerDuplicate() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);

    if (!leaderboard.addPlayer(player1)) {
      System.out.println("Fail: Cannot add test2");
      return false;
    }

    try {
      if (leaderboard.addPlayer(player1))
        return false;
    } catch (Exception e) {
      return false;
    }

    return true;
  }

  //////////////////////////////////////////// REMOVE ////////////////////////////////////////////
  /**
   * Check multiple senarios of how a player could be removed from a leaderbaord object
   *
   * @return true if all senarios return expected result else false 
   */
  public static boolean testRemove() {
    boolean test1 = testRemoveLeaf();
    boolean test2 = testRemoveOneChild();
    boolean test3 = testRemoveTwoChildren();
    boolean test4 = testRemoveNotInTree();
    if (!test1)
      System.out.print("remove FAIL ");
    if (!test2)
      System.out.print("removeOneChild FAIL ");
    if (!test3)
      System.out.print("removeTwoChildren FAIL ");
    if (!test4)
      System.out.print("removeNotInTree FAIL ");
    return test1 && test2 && test3 && test4;
  }
  /**
   * Check if properly remove player from a  leaderboard
   *
   * @return true if the result was expected else false 
   */
  private static boolean testRemoveLeaf() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Eve", 2000);
    Player player3 = new Player("Bob", 3000);
    Player player4 = new Player("Adam", 4000);
    leaderboard.addPlayer(player1);
    leaderboard.addPlayer(player2);
    leaderboard.addPlayer(player3);
    leaderboard.addPlayer(player4);
    if (!leaderboard.removePlayer(player1)) {
      return false;
    }
    if (leaderboard.size() != 3) {
      return false;
    }
    if (leaderboard.count() != 3) {
      return false;
    }
    return true;
  }
  /**
   * Check if properly remove a child of a node in leaderboard
   *
   * @return true if the result was expected else false 
   */
  private static boolean testRemoveOneChild() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Eve", 2000);
    Player player3 = new Player("Bob", 3000);
    Player player4 = new Player("Adam", 4000);
    leaderboard.addPlayer(player1);
    leaderboard.addPlayer(player2);
    leaderboard.addPlayer(player3);
    leaderboard.addPlayer(player4);
  //System.out.println(leaderboard.prettyPrint());
    if (!leaderboard.removePlayer(player2)) {
      return false;
    }
    if (leaderboard.size() != 3) {
      return false;
    }
    return true;
  }
  /**
   * Check if properly remove two child of a node in leaderboard
   *
   * @return true if the result was expected else false 
   */
  private static boolean testRemoveTwoChildren() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Eve", 2000);
    Player player3 = new Player("Bob", 3000);
    Player player4 = new Player("Adam", 4000);
    leaderboard.addPlayer(player1);
    leaderboard.addPlayer(player2);
    leaderboard.addPlayer(player3);
    leaderboard.addPlayer(player4);
  //System.out.println(leaderboard.prettyPrint());
    if (!leaderboard.removePlayer(player2)) {
      return false;
    }
    if (leaderboard.size() != 3) {
      return false;
    }
    if (leaderboard.count() != 3) {
      return false;
    }
    if (!leaderboard.removePlayer(player3)) {
      return false;
    }
    if (leaderboard.size() != 2) {
      return false;
    }
    if (leaderboard.count() != 2) {
      return false;
    }
    return true;
  }
  /**
   * Check if properly does not remove anything in leaderboard when no player with same qualities exist
   *
   * @return true if the result was expected else false 
   */
  private static boolean testRemoveNotInTree() {
    try {
      Leaderboard leaderboard = new Leaderboard();
      Player player1 = new Player("Alexa", 1000);
      Player player2 = new Player("Eve", 2000);
      leaderboard.addPlayer(player1);
      int size = leaderboard.size();
      int count = leaderboard.count();
      if (leaderboard.removePlayer(player2)) {
        return false;
      }
      if (leaderboard.size() != size) {
        return false;
      }
      if (leaderboard.count() != count) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  //////////////////////////////////////////// GET NEXT ////////////////////////////////////////////
  /**
   * Check multiple senarios of how  the player after one player could be called
   *
   * @return true if all senarios return expected result else false 
   */
  public static boolean testGetNext() {
    boolean test1 = testGetNextAfterRoot();
    boolean test2 = testGetNextAfterLeftSubtree();
    boolean test3 = testGetNextAfterRightSubtree();
    if (!test1)
      System.out.print("afterRoot FAIL ");
    if (!test2)
      System.out.print("afterLeft FAIL ");
    if (!test3)
      System.out.print("afterRight FAIL ");
    return test1 && test2 && test3;
  }
  /**
   * checks to see if player after root is added is returned properly 
   *
   * @return true if the result was expected else false 
   */
  private static boolean testGetNextAfterRoot() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Eve", 2000);
    Player player3 = new Player("Bob", 3000);
    leaderboard.addPlayer(player1);
    leaderboard.addPlayer(player2);
    leaderboard.addPlayer(player3);
    return leaderboard.next(player1) == player2;
  }
  /**
   * checks to see if player after leftsubtree is added is returned properly 
   *
   * @return true if the result was expected else false 
   */
  private static boolean testGetNextAfterLeftSubtree() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 2000);
    Player player2 = new Player("Eve", 1000);
    Player player3 = new Player("Bob", 1500);
    leaderboard.addPlayer(player1);
    leaderboard.addPlayer(player2);
    leaderboard.addPlayer(player3);
    return leaderboard.next(player2) == player3 ;
  }
  /**
   * checks to see if player after rightsubtree is added is returned properly 
   *
   * @return true if the result was expected else false 
   */
  private static boolean testGetNextAfterRightSubtree() {
    Leaderboard leaderboard = new Leaderboard();
    Player player1 = new Player("Alexa", 1000);
    Player player2 = new Player("Eve", 2000);
    Player player3 = new Player("Bob", 3000);
    leaderboard.addPlayer(player1);
    leaderboard.addPlayer(player2);
    leaderboard.addPlayer(player3);
    return leaderboard.next(player2) == player3;
  }

  //////////////////////////////////////////// MAIN ////////////////////////////////////////////
  /**
   * makes sure all checks are completed and prints results 
   *
   */
  public static void main(String[] args) {
    System.out.print("Player compareTo(): ");
    System.out.println(testPlayerCompareTo() ? "PASS" : "");
    
    System.out.print("Leaderboard lookup(): ");
    System.out.println(testNameLookup() ? "PASS" : "");

    System.out.print("Leaderboard add(): ");
    System.out.println(testAdd() ? "PASS" : "");

    System.out.print("Leaderboard remove(): ");
    System.out.println(testRemove() ? "PASS" : "");

    System.out.print("Leaderboard next(): ");
    System.out.println(testGetNext() ? "PASS" : "");
  }
}
