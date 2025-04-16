package ca.uqam.info.solanum.students.halma.view;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import ca.uqam.info.solanum.inf2050.f24halma.view.InteractiveMoveSelector;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import ca.uqam.info.solanum.inf2050.f24halma.view.TextualVisualizer;
import ca.uqam.info.solanum.students.halma.ai.KeksliMoveSelector;
import ca.uqam.info.solanum.students.halma.ai.MadMaxMoveSelector;
import ca.uqam.info.solanum.students.halma.controller.ControllerImpl;
import ca.uqam.info.solanum.students.halma.controller.StarModelFactory;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import java.util.Arrays;
import java.util.List;


/**
 * Sample console launcher, to start TP code.
 */
public class DefaultConsoleLauncher {
  /**
   * Default Constructor.
   */
  public DefaultConsoleLauncher() {
  }

  /**
   * Main class for the console launcher.
   *
   * @param args no arguments required.
   */
  public static void main(String[] args) {
    runTp04(args);
  }

  // Plus tard (TP4), quand on utilise des IAs, il y aura des autres
  private static void runTp04(String[] args) {
    // Parse runtime parameters
    int baseSize = Integer.parseInt(args[0]);
    String[] playerNames = Arrays.copyOfRange(args, 1, args.length);
    ModelFactory modelFactory = playerNamesToModelFactory(playerNames);

    // Set move selectors (InteractiveMoveSelector for human players, AI implementing MoveSelector
    // depending on current build profile)
    MoveSelector[] moveSelectors = playerNamesToMoveSelectors(playerNames);

    // Initialize controller
    Controller controller = new ControllerImpl(modelFactory, baseSize, playerNames);

    // Initialize visualizer
    boolean useColours = true;
    TextualVisualizer visualizer = new TextualVisualizer(useColours);

    // Proceed until game end
    while (!controller.isGameOver()) {
      printAndRequestAndPerformAction(controller, visualizer, moveSelectors);
    }

    System.out.println(visualizer.stringifyModel(controller.getModel()));
    System.out.println("GAME OVER!");
  }

  private static ModelFactory playerNamesToModelFactory(String[] playerNames) {
    return new StarModelFactory();
  }

  // "MoveSelectors" qui ne sont pas interactifs, mais font leur propre choix.
  private static MoveSelector[] playerNamesToMoveSelectors(String[] playerNames) {
    MoveSelector[] moveSelectors = new MoveSelector[playerNames.length];
    for (int i = 0; i < playerNames.length; i++) {
      if (playerNames[i].equals("AI")) {
        String aiProfile = System.getProperty("ai.profile", "madmax"); //par defaut
        if (aiProfile.equals("keksli")) {
          moveSelectors[i] = new KeksliMoveSelector();
        } else {
          moveSelectors[i] = new MadMaxMoveSelector();
        }
      } else {
        moveSelectors[i] = new InteractiveMoveSelector();
      }
    }
    return moveSelectors;
  }


  /**
   * Prints mode, possible moves and requests player interaction.
   */
  private static void printAndRequestAndPerformAction(Controller controller,
                                                      TextualVisualizer visualizer,
                                                      MoveSelector[] moveSelectors) {
    // Clear the screen (Works only on native ANSI terminals, not in IDE / windows)
    visualizer.clearScreen(); // Comment out this line if you're on windows.
    // Retrieve and visualize model
    System.out.println(visualizer.stringifyModel(controller.getModel()));
    // Print all possibles action:
    System.out.println(visualizer.getCurrentPlayerAnnouncement(controller.getModel()));
    System.out.println(visualizer.announcePossibleMoves(controller.getPlayerMoves()));
    // Request action and visualize choice (for current player)
    int currentPlayer = controller.getModel().getCurrentPlayer();
    List<Move> availableMoves = controller.getPlayerMoves();
    if (availableMoves.isEmpty()) {
      ((ModelImpl) controller.getModel()).setCurrentPlayer((currentPlayer + 1)
          % controller.getModel().getPlayerNames().length);
      return;
    }
    // if more than one move, ask selector
    Move selectedMove = null;
    if (availableMoves.size() > 1) {
      selectedMove = moveSelectors[currentPlayer].selectMove(availableMoves);
    } else {
      // If only one move available, directly apply it.
      selectedMove = availableMoves.getFirst();
    }
    System.out.println(visualizer.getChoseMoveAnnouncement(selectedMove, currentPlayer));
    // Perform selected action:
    controller.performMove(selectedMove);
    System.out.println("\n\n");
  }
}