package ca.uqam.info.solanum.students.halma.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.integration.AbstractStarArtificialIntelligenceRunnerIntegrationTest;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import ca.uqam.info.solanum.students.halma.controller.ControllerImpl;
import ca.uqam.info.solanum.students.halma.controller.StarModelFactory;
import org.junit.Test;

public class StarArtificialIntelligenceRunnerIT extends
    AbstractStarArtificialIntelligenceRunnerIntegrationTest {

  public StarArtificialIntelligenceRunnerIT() {

  }

  @Override
  public MoveSelector getKeksli() {
    return new KeksliMoveSelector();
  }

  @Override
  public MoveSelector getMadMax(int i) {
    MadMaxMoveSelector madMax = new MadMaxMoveSelector();
    madMax.initializeRandomNumberGenerator(i);
    return madMax;
  }

  @Override
  public ModelFactory getModelFactory() {
    ModelFactory modelFactory = new StarModelFactory();
    return modelFactory;
  }

  @Override
  public Controller getHalmaController(ModelFactory modelFactory, int i, String[] strings) {
    return new ControllerImpl(modelFactory, i, strings);
  }

  @Override
  public boolean isWithTraces() {
    return false;
  }

  @Test
  public void hexaKeksliSmallStarTest() {
    int baseSize = 1;
    String[] players = new String[]{"0", "1", "2", "3", "4", "5"};
    ModelFactory modelFactory = this.getModelFactory();
    Controller controller = this.getHalmaController(modelFactory, baseSize, players);
    MoveSelector[] artificialIntelligences = new MoveSelector[]{this.getKeksli(), this.getKeksli(), this.getKeksli(), this.getKeksli(), this.getKeksli(), this.getKeksli()};
    boolean printAllTraces = true;
    this.competeArtificialIntelligences(controller, artificialIntelligences, 25, true, this.isWithTraces());
  }

}
