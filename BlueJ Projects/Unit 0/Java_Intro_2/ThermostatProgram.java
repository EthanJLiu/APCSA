
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class ThermostatProgram extends GraphicsProgram
{
    private static final int DISPLAY_HEIGHT = 100;
    private static final int DISPLAY_WIDTH = 120;
    private static final int BUTTON_SIZE = 60;
    private static final double WINDOW_WIDTH = 754; 
    private static final double WINDOW_HEIGHT = 492;
    GRect thermostatDisplay;
    GLabel thermostatDisplayText;
    GOval warmerButton;
    GOval colderButton;
    Thermostat thermo = new Thermostat(60,90);
    int temperature = thermo.getValue();
    String temperatureAsString = Integer.toString(temperature);
    public void run()
    {
        setThermostatDisplay();
        setWarmerButton();
        setColderButton();
        setThermostatText();
    }
    
    public void setThermostatDisplay() {
        thermostatDisplay = new GRect(WINDOW_WIDTH/2 - DISPLAY_WIDTH/2, WINDOW_HEIGHT/2-DISPLAY_WIDTH/2, DISPLAY_WIDTH, DISPLAY_HEIGHT);
        thermostatDisplay.setFilled(true);
        thermostatDisplay.setColor(Color.yellow);
        GRect thermostatDisplayBorder = new GRect(WINDOW_WIDTH/2 - DISPLAY_WIDTH/2, WINDOW_HEIGHT/2-DISPLAY_WIDTH/2, DISPLAY_WIDTH, DISPLAY_HEIGHT);
        add(thermostatDisplay);
        add(thermostatDisplayBorder);
    }
    public void setThermostatText() {
        thermostatDisplayText = new GLabel(temperatureAsString + "°F",WINDOW_WIDTH/2 - DISPLAY_WIDTH/5, WINDOW_HEIGHT/2);
        add(thermostatDisplayText);
    }
    
    public void setColderButton() {
        colderButton = new GOval(WINDOW_WIDTH/2 - BUTTON_SIZE*2, WINDOW_HEIGHT/2+BUTTON_SIZE, BUTTON_SIZE, BUTTON_SIZE);
        GLabel minusSign = new GLabel("-",WINDOW_WIDTH/2 - BUTTON_SIZE*1.65, WINDOW_HEIGHT/2+BUTTON_SIZE*1.75); 
        minusSign.setFont("Arial-Plain-45");
        add(minusSign);
        add(colderButton);
    }
    
    public void setWarmerButton() {
        warmerButton  = new GOval(WINDOW_WIDTH/2 + BUTTON_SIZE, WINDOW_HEIGHT/2+BUTTON_SIZE, BUTTON_SIZE, BUTTON_SIZE);
        GLabel plusSign = new GLabel("+", WINDOW_WIDTH/2 + BUTTON_SIZE*1.25, WINDOW_HEIGHT/2+BUTTON_SIZE*1.75);
        plusSign.setFont("Arial-Plain-45");
        add(plusSign);
        add(warmerButton);
    }
    
    public void mouseClicked(MouseEvent event) {
        if (getElementAt(event.getX(),event.getY()) == warmerButton) {
            thermo.warmer();
            temperature = thermo.getValue();
            temperatureAsString = Integer.toString(temperature);
            thermostatDisplayText.setText(temperatureAsString + "°F");
        }
        if (getElementAt(event.getX(),event.getY()) == colderButton) {
            thermo.colder();
            temperature = thermo.getValue();
            temperatureAsString = Integer.toString(temperature);
            thermostatDisplayText.setText(temperatureAsString + "°F");
        }
    }
}
