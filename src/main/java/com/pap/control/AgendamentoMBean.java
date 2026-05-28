package com.pap.control;

import java.io.Serializable;
import java.util.List;

import com.pap.dao.AgendamentoDao;
import com.pap.entity.Agendamento;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named("agendamentoMBean")
@ViewScoped
public class AgendamentoMBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Agendamento agendamento;
    private AgendamentoDao agendamentoDao;
    private List<Agendamento> agendamentos;

    @PostConstruct
    public void init() {
        agendamento = new Agendamento();
        agendamentoDao = new AgendamentoDao();
        carregarAgendamentos();
    }

    public void novo() {
        agendamento = new Agendamento();
    }

    public void salvar() {
        agendamentoDao.salvarOuAtualizar(agendamento);
        agendamento = new Agendamento();
        carregarAgendamentos();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Agendamento salvo com sucesso."));
    }

    public void editar(Agendamento agendamentoSelecionado) {
        this.agendamento = agendamentoSelecionado;
    }

    public void excluir(Agendamento agendamentoSelecionado) {
        agendamentoDao.excluir(agendamentoSelecionado);
        carregarAgendamentos();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Agendamento excluído com sucesso."));
    }

    private void carregarAgendamentos() {
        agendamentos = agendamentoDao.listar();
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public void setAgendamento(Agendamento agendamento) {
        this.agendamento = agendamento;
    }

    public List<Agendamento> getAgendamentos() {
        return agendamentos;
    }
}
