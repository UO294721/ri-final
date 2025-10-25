package uo.ri.cws.application.ui.manager.contracts.professionalgroup.action;

import uo.ri.util.console.Console;
import uo.ri.util.exception.BusinessException;
import uo.ri.util.menu.Action;

public class AddProfessionalGroupAction implements Action {

    @Override
    public void execute() throws BusinessException {

        @SuppressWarnings("unused")
		String name = Console.readString("Professional group name");
        @SuppressWarnings("unused")
		double trienniumPayment = Console.readDouble("Triennium payment");
        @SuppressWarnings("unused")
		double productivityRate = Console.readDouble("Productivity rate");

        throw new UnsupportedOperationException("Not yet implemented");

//        Console.println("Professional group registered");
    }
}