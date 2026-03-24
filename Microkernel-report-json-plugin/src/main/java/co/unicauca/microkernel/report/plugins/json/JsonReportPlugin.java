package co.unicauca.microkernel.report.plugins.json;

import co.unicauca.microkernel.report.common.entities.Appointment;
import co.unicauca.microkernel.report.common.interfaces.IReportPlugin;

public class JsonReportPlugin implements IReportPlugin {

    @Override
    public String generateReport(Appointment appointment) {

        return "{\n"
                + "  \"paciente\": \"" + appointment.getPaciente() + "\",\n"
                + "  \"doctor\": \"" + appointment.getDoctor() + "\",\n"
                + "  \"fecha\": \"" + appointment.getFecha() + "\"\n"
                + "}";
    }
}