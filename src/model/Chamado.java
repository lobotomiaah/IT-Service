package model;
import service.ChamadoService;
import java.util.Scanner;

public class Chamado {
    private int id;
    private String nomeSolicitante;
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private Status status;

    public Chamado(int id, String nomeSolicitante, String titulo,String descricao, Prioridade prioridade){
        this.id = id;
        this.nomeSolicitante = nomeSolicitante;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.status = Status.ABERTO;
    }
    public int getId(){
        return id;
    }
    public String getNomeSolicitante(){
        return nomeSolicitante;
    }
    public String getTitulo(){
        return titulo;
    }
    public  String getDescricao(){
        return descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }
    public Status getStatus(){return status;}
    public void setStatus(Status status){
        this.status = status;
    }
    @Override
    public String toString(){
        return "ID: " + id +
                " | Solicitante: " + nomeSolicitante +
                " | Título: " + titulo +
                " | Prioridade: " + prioridade +
                " | Status: " + status +
                "\n   Descrição: " + descricao;
    }
    }

