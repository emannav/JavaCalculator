package application;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 * 
 * @author zlac358
 */
public class CalcController {
  private CalcModel myModel;
  private ViewInterface myView;
  private boolean isInfix;

  /**
   * Connects View and Model as necessary to get an answer and display it.
   */
  void handleCalculation() throws InvalidExpression, BadTypeException, EmptyStackException {
    myView.setAnswer("" + myModel.evaluate(myView.getExpression(), isInfix));
  }

  /**
   * Sets relevant data from CalcView locally.
   * 
   * @param op is taken from the Observer set in CalcView.
   */
  private void handleTypeChange(OpType op) {
    if (op == OpType.REV_POLISH) {
      isInfix = false;
    } else {
      isInfix = true;
    }
  }

  /**
   * Constructor for CalcController.
   * 
   * @param model initialised in Driver
   * @param view initialised in Driver
   */
  CalcController(CalcModel model, ViewInterface view) {
    myModel = model;
    myView = view;

    // assigns the OpType taken from the Observer in View
    view.addTypeObserver(this::handleTypeChange);

    // connects Calculate Button to the calculation function
    view.addCalculateObserver(() -> {
      try {
        handleCalculation();
      } catch (InvalidExpression e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
      } catch (BadTypeException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
      } catch (EmptyStackException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
      }
    });
  }
}
