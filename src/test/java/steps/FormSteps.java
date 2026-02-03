package steps;

import interactions.FormInteractions;
import io.cucumber.java.PendingException;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;

public class FormSteps {

    FormInteractions acessarForm = new FormInteractions();

    @Dado("que eu clico no formulario")
    public void que_eu_clico_no_formulario(){
        acessarForm.acessandoFormulario();
    }

    @E("clico no menu Pratice Form")
    public void clicoNoMenuPraticeForm() {
        acessarForm.clicarPraticeForm();
    }

    @E("preencho os dados do formulario")
    public void preenchoOsDadosDoFormulario() {
        acessarForm.preencherDadosForm();
    }
}
