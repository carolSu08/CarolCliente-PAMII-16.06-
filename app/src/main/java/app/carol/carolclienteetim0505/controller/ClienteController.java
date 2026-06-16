package app.carol.carolclienteetim0505.controller;

import static android.provider.SyncStateContract.Helpers.insert;

import android.content.ContentValues;
import android.content.Context;

import app.carol.carolclienteetim0505.datamodel.ClienteDataModel;
import app.carol.carolclienteetim0505.datasource.AppDataBase;
import app.carol.carolclienteetim0505.model.Cliente;

public class ClienteController extends AppDataBase implements iCRUD<Cliente> {
    ContentValues dados;
    public ClienteController(Context context) {
        super(context);
    }

    @Override
    public boolean inserir(Cliente obj) {
        dados = new ContentValues();
        dados.put(ClienteDataModel.NOME, obj .getNome());
        dados.put(ClienteDataModel.EMAIL, obj .getEmail());

        String tabela = ClienteDataModel.TABELA;
        return insert(tabela, dados);
    }

    @Override
    public boolean alterar(Cliente obj) {
        return false;
    }

    @Override
    public boolean deletar(Cliente obj) {
        return false;
    }

    @Override
    public void listar(Cliente obj) {

    }
}
