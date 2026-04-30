package edu.pe.cibertec.shooping.tasks;

import edu.pe.cibertec.shooping.ui.ProfileScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class NavigateToProfile implements Task {

    public static NavigateToProfile now() {
        return new NavigateToProfile();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProfileScreen.PROFILE_MENU)
        );
    }
}