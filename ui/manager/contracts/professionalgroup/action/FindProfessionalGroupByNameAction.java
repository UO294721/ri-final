package uo.ri.cws.application.ui.manager.contracts.professionalgroup.action;

import uo.ri.util.console.Console;
import uo.ri.util.exception.BusinessException;
import uo.ri.util.menu.Action;

public class FindProfessionalGroupByNameAction implements Action {

    @Override
    public void execute() throws BusinessException {
        @SuppressWarnings("unused")
		String name = Console.readString("Professional group name");

        throw new UnsupportedOperationException("Not yet implemented");

//        Printer.printProfessionalGroup(dto);
    }
}