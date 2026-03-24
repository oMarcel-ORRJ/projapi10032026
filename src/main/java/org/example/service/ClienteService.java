package org.example.service;
import org.example.model.Cliente;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class ClienteService {

    private final List<Cliente> clientes = new ArrayList<>();

    public ClienteService(){
        clientes.add(new Cliente(1L, "André Silva",
                "andre@teste.com", "16 9 88887777"));
        clientes.add(new Cliente(2L, "Luis Silva", "Luiz@teste.com",
                "(16) 9 77776666"));
        clientes.add(new Cliente(3L, "Ana Silva", "ana@teste.com",
                "(16) 9 66665555"));
    }

    public List<Cliente> listarTodos(){
        return clientes;
    }

    public Cliente adicionar(Cliente cliente){
        Long novoId = (long) (clientes.size() + 1);
        cliente.setId(novoId);
        clientes.add(cliente);
        return cliente;
    }
}