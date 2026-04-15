package hooks;
import io.cucumber.java.After;
import base.BaseTest;
public class Hooks extends BaseTest{
@After public void end(){tearDown();}
}