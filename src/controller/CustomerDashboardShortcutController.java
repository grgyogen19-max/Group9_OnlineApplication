
package controller;

import view.Dashboardforuser;
import view.Categoriesforusers;
import view.OrderDetailsforuser;
import view.Whislistforuserframe;
import view.Couponsforuser_Activebutton;

import javax.swing.JFrame;

public class CustomerDashboardShortcutController {

    private final Dashboardforuser view;

    public CustomerDashboardShortcutController(Dashboardforuser view) {

        this.view = view;

        view.getCategoriesShortcutButton().addActionListener(
                e -> openPage(new Categoriesforusers())
        );

        view.getOrdersShortcutButton().addActionListener(
                e -> openPage(new OrderDetailsforuser())
        );

        view.getWishlistShortcutButton().addActionListener(
                e -> openPage(new Whislistforuserframe())
        );

        view.getCouponsShortcutButton().addActionListener(
                e -> openPage(new Couponsforuser_Activebutton())
        );
    }

    private void openPage(JFrame page) {

        page.setLocationRelativeTo(view);
        page.setVisible(true);
        view.dispose();
    }
}
