
package controller;

import view.HelpSupportforuser_s;
import view.Settingforuser;

public class HelpSupportController {

    private final HelpSupportforuser_s view;

    public HelpSupportController(HelpSupportforuser_s view) {
        this.view = view;

        this.view.getBackButton().addActionListener(e -> goBack());
    }

    private void goBack() {
        new Settingforuser().setVisible(true);
        view.dispose();
    }
}
