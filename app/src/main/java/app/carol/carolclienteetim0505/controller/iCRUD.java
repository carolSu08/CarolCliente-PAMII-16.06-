package app.carol.carolclienteetim0505.controller;

public interface iCRUD<T>{
    public boolean inserir(T obj);
    public boolean alterar(T obj);
    public boolean deletar(T obj);
    public void listar(T obj);

}
