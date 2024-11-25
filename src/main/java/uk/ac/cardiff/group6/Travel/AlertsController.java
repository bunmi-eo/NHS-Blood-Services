package uk.ac.cardiff.group6.Travel;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class AlertsController {

    private AlertsCreator alertsCreator;
    private AlertsProcessor alertsProcessor;

    public AlertsController(AlertsCreator alertsCreator, AlertsProcessor alertsProcessor) {
        this.alertsCreator = alertsCreator;
        this.alertsProcessor = alertsProcessor;

    }

    private Alerts getAlertsInProgress(HttpSession session, Alerts alerts) {
        if (alerts == null) {
            alerts = alertsCreator.createAlerts();
            session.setAttribute("alerts", alerts);
        }
        return alerts;
    }

    /**@GetMapping("/alerts/add/{id}") public ModelAndView (@PathVariable("id") Long id, HttpSession session) {
    ModelAndView modelAndView = new ModelAndView("redirect:/order");

    OrderInProgress order = (OrderInProgress) session.getAttribute("order");

    order = getOrderInProgress(session, order);

    order = orderCreator.updateOrder(order, id);
    session.setAttribute("order", order);
    return modelAndView;
    }

     @GetMapping("/order/checkout") public ModelAndView getCustomerName() {
     ModelAndView modelAndView = new ModelAndView("order/order-customer-name");
     return modelAndView;
     }


     */

    /**
     * //mappings for the alerts form
     *
     * @GetMapping("/alertsform") public ModelAndView getAlertsForm() {
     * ModelAndView modelAndView = new ModelAndView("/alertsForm");
     * return modelAndView;
     * }
     * @PostMapping("/alertsform") public ModelAndView submitAlert() {
     * // You'll want to add logic here to handle the form data
     * ModelAndView modelAndView = new ModelAndView("redirect:/");
     * return modelAndView;
     * }
     */

    @GetMapping("/alerts/submission")
    public ModelAndView getAlertsName() {
        ModelAndView modelAndView = new ModelAndView("alerts/alerts-disease-name");
        return modelAndView;
    }

    @PostMapping("/order/alerts-name")
    public ModelAndView postCustomerName(String customerName, HttpSession session, RedirectAttributes redirectAttributes) {


        AlertsInProgress order = (AlertsInProgress) session.getAttribute("alerts");
        order.getAlertsName(alertsName);

        AlertsSummary alSummary = alertsProcessor.processAlerts(order);
        session.removeAttribute("order");

        redirectAttributes.addFlashAttribute("alertsSummary", alertsSummary);


        ModelAndView modelAndView = new ModelAndView("redirect:/alerts/confirmation");
        return modelAndView;

    }

    @GetMapping("/alerts/confirmation")
    public ModelAndView getAlertsConfirmation(Model model) {
        ModelAndView modelAndView = new ModelAndView("alerts/confirmation");
        modelAndView.addObject("AlertsSummary", model.asMap().get("alertsSummary"));
        return modelAndView;

    }
}




