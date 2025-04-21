package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Class ControllerImpl is the interface implementation of the Controller.
 */
public class ControllerImpl implements Controller {
  private final ModelImpl model;
  private Field lastJumpedPiece = null;
  private Field previousJumpOrigin = null;
  boolean isJumping = false;
  private int playerCount;

  /**
   * ControllerImpl constructor to initialize parameter.
   *
   * @param modelFactory modelFactory
   * @param baseSize     baseSize is the size of the star
   * @param playerNames  players names
   */
  public ControllerImpl(ModelFactory modelFactory, int baseSize, String[] playerNames) {
    this.model = (ModelImpl) modelFactory.createModel(baseSize, playerNames);
    playerCount = playerNames.length;
  }

  @Override
  public ModelReadOnly getModel() {
    return model;
  }

  @Override
  public List<Move> getPlayerMoves() {
    List<Move> moves;

    do {
      Set<Move> moveSet = new HashSet<>();
      int currentPlayer = model.getCurrentPlayer();
      Set<Field> playerPositions = model.getPlayerFields(currentPlayer);

      if (isJumping && lastJumpedPiece != null) {
        addJumpMove(moveSet);
      } else {
        for (Field origin : playerPositions) {
          checkNeighbourJump(origin, moveSet, currentPlayer);
        }
      }

      moves = new ArrayList<>(moveSet);
      if (moves.isEmpty()) {
        model.setCurrentPlayer((currentPlayer + 1) % model.getPlayerNames().length);
      }
    } while (moves.isEmpty());
    Collections.sort(moves);
    //moves = new ArrayList<>(new HashSet<>(moves));
    return moves;
  }

  private void checkNeighbourJump(Field origin, Set<Move> moves, int currentPlayer) {
    for (Field neighbour : model.getBoard().getNeighbours(origin)) {
      if (model.isClear(neighbour)) {
        moves.add(new Move(origin, neighbour, false));
      } else {
        generateJumps(moves, origin);
      }
    }
  }

  private void addJumpMove(Set<Move> moves) {
    generateJumps(moves, lastJumpedPiece);
    moves.add(new Move(lastJumpedPiece, lastJumpedPiece, false));
  }

  private void generateJumps(Set<Move> moves, Field current) {
    for (Field neighbour : model.getBoard().getNeighbours(current)) {
      for (int i = 0; i < playerCount; i++) {
        if (model.getPlayerFields(i).contains(neighbour)) {
          Field jumpTarget = model.getBoard().getExtendedNeighbour(current, neighbour);
          if (jumpTarget != null && model.isClear(jumpTarget)) {
            checkAntiJump(moves, current, jumpTarget);
          }
        }
      }
    }
  }

  private void checkAntiJump(Set<Move> moves, Field current, Field jumpTarget) {
    if (!jumpTarget.equals(previousJumpOrigin)) {
      moves.add(new Move(current, jumpTarget, true));
    }
  }

  @Override
  public void performMove(Move move) {
    if (move == null) {
      int nextPlayer = (model.getCurrentPlayer() + 1) % model.getPlayerNames().length;
      model.setCurrentPlayer(nextPlayer);
      return;
    }

    if (getPlayerMoves().contains(move)) {
      model.clearField(move.origin());
      model.occupyField(model.getCurrentPlayer(), move.target());
    } else {
      throw new RuntimeException();
    }

    if (isJumping && move.origin().equals(move.target())) {
      previousJumpOrigin = null;
      lastJumpedPiece = null;
      isJumping = false;
      model.setCurrentPlayer((model.getCurrentPlayer() + 1) % model.getPlayerNames().length);
      return;
    }

    if (move.jump()) {
      previousJumpOrigin = move.origin();
      lastJumpedPiece = move.target();
      Set<Move> possibleJumps = new HashSet<>();
      generateJumps(possibleJumps, lastJumpedPiece);
      if (possibleJumps.isEmpty()) {
        isJumping = true;
      } else {
        isJumping = true;
      }
    } else {
      previousJumpOrigin = null;
      lastJumpedPiece = null;
      isJumping = false;
      model.setCurrentPlayer((model.getCurrentPlayer() + 1) % model.getPlayerNames().length);
    }
  }

  @Override
  public boolean isGameOver() {
    for (int player = 0; player < model.getPlayerNames().length; player++) {
      Set<Field> playerFields = model.getPlayerFields(player);
      Set<Field> targetFields = model.getBoard().getTargetFieldsForPlayer(player);
      if (playerFields.equals(targetFields)) {
        return true;
      }
    }
    return false;
  }

  /**
   * Returns the last piece that performed a jump.
   *
   * @return the object representing the piece
   */
  public Object getLastJumpedPiece() {
    return this.lastJumpedPiece;
  }

  /**
   * Returns the original position of the previous jump.
   *
   * @return the object representing the origin coordinate
   */
  public Object getPreviousJumpOrigin() {
    return previousJumpOrigin;
  }
}