package application;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 */
public class CalcController {
  private CalcModel myModel;
  private ViewInterface myView;
  private boolean isInfix;

  void handleCalculation() throws InvalidExpression, BadTypeException, EmptyStackException {
    myView.setAnswer("" + myModel.evaluate(myView.getExpression(), isInfix));
  }

  private void handleTypeChange(OpType op) {
    if (op == OpType.REV_POLISH) {
      isInfix = false;
    } else {
      isInfix = true;
    }
  }

  CalcController(CalcModel model, ViewInterface view) {
    myModel = model;
    myView = view;
    view.addTypeObserver(this::handleTypeChange);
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
