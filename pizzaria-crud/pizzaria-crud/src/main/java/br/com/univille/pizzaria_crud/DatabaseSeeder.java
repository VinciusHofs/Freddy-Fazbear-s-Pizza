package br.com.univille.pizzaria_crud;

import br.com.univille.pizzaria_crud.repository.ClienteRepository;
import br.com.univille.pizzaria_crud.model.Cliente;
import br.com.univille.pizzaria_crud.repository.ItemPedidoRepository;
import br.com.univille.pizzaria_crud.model.ItemPedido;
import br.com.univille.pizzaria_crud.repository.PedidoRepository;
import br.com.univille.pizzaria_crud.model.Pedido;
import br.com.univille.pizzaria_crud.repository.SaborRepository;
import br.com.univille.pizzaria_crud.model.Sabor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private SaborRepository saborRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    @Override
    public void run(String... args) {

        if(clienteRepository.count() > 0){
            return;
        }

        Cliente c1 = new Cliente();
        c1.setNome("Vinicius Hoffmann");
        c1.setTelefone("(47) 99999-1111");
        c1.setEmail("vinicius@freddypizza.com");

        Cliente c2 = new Cliente();
        c2.setNome("Gabriel Martins");
        c2.setTelefone("(47) 99999-2222");
        c2.setEmail("gabriel@freddypizza.com");

        Cliente c3 = new Cliente();
        c3.setNome("Maria Oliveira");
        c3.setTelefone("(47) 99999-3333");
        c3.setEmail("maria@freddypizza.com");

        Cliente c4 = new Cliente();
        c4.setNome("João Pedro");
        c4.setTelefone("(47) 99999-4444");
        c4.setEmail("joao@freddypizza.com");

        Cliente c5 = new Cliente();
        c5.setNome("Ana Souza");
        c5.setTelefone("(47) 99999-5555");
        c5.setEmail("ana@freddypizza.com");

        clienteRepository.save(c1);
        clienteRepository.save(c2);
        clienteRepository.save(c3);
        clienteRepository.save(c4);
        clienteRepository.save(c5);

        Sabor s1 = new Sabor();
        s1.setNome("Calabresa");
        s1.setDescricao("Calabresa com cebola");
        s1.setPreco(49.90);

        Sabor s2 = new Sabor();
        s2.setNome("Mussarela");
        s2.setDescricao("Muito queijo");
        s2.setPreco(45.90);

        Sabor s3 = new Sabor();
        s3.setNome("Portuguesa");
        s3.setDescricao("Presunto, ovos e cebola");
        s3.setPreco(54.90);

        Sabor s4 = new Sabor();
        s4.setNome("Quatro Queijos");
        s4.setDescricao("Mix de quatro queijos");
        s4.setPreco(56.90);

        Sabor s5 = new Sabor();
        s5.setNome("Frango Catupiry");
        s5.setDescricao("Frango desfiado com Catupiry");
        s5.setPreco(57.90);

        Sabor s6 = new Sabor();
        s6.setNome("Pepperoni");
        s6.setDescricao("Pepperoni especial");
        s6.setPreco(59.90);

        Sabor s7 = new Sabor();
        s7.setNome("Chocolate");
        s7.setDescricao("Chocolate ao leite");
        s7.setPreco(42.90);

        Sabor s8 = new Sabor();
        s8.setNome("Freddy Especial");
        s8.setDescricao("A pizza da casa");
        s8.setPreco(64.90);

        saborRepository.save(s1);
        saborRepository.save(s2);
        saborRepository.save(s3);
        saborRepository.save(s4);
        saborRepository.save(s5);
        saborRepository.save(s6);
        saborRepository.save(s7);
        saborRepository.save(s8);

        Pedido p1 = new Pedido();
        p1.setCliente(c1);

        Pedido p2 = new Pedido();
        p2.setCliente(c2);

        Pedido p3 = new Pedido();
        p3.setCliente(c3);

        Pedido p4 = new Pedido();
        p4.setCliente(c4);

        Pedido p5 = new Pedido();
        p5.setCliente(c5);

        Pedido p6 = new Pedido();
        p6.setCliente(c1);

        Pedido p7 = new Pedido();
        p7.setCliente(c3);

        Pedido p8 = new Pedido();
        p8.setCliente(c2);

        pedidoRepository.save(p1);
        pedidoRepository.save(p2);
        pedidoRepository.save(p3);
        pedidoRepository.save(p4);
        pedidoRepository.save(p5);
        pedidoRepository.save(p6);
        pedidoRepository.save(p7);
        pedidoRepository.save(p8);

        ItemPedido i1 = new ItemPedido();
        i1.setPedido(p1);
        i1.setSabor(s1);
        i1.setQuantidade(2);

        ItemPedido i2 = new ItemPedido();
        i2.setPedido(p1);
        i2.setSabor(s4);
        i2.setQuantidade(1);

        ItemPedido i3 = new ItemPedido();
        i3.setPedido(p2);
        i3.setSabor(s2);
        i3.setQuantidade(3);

        ItemPedido i4 = new ItemPedido();
        i4.setPedido(p3);
        i4.setSabor(s6);
        i4.setQuantidade(2);

        ItemPedido i5 = new ItemPedido();
        i5.setPedido(p4);
        i5.setSabor(s1);
        i5.setQuantidade(1);

        ItemPedido i6 = new ItemPedido();
        i6.setPedido(p5);
        i6.setSabor(s8);
        i6.setQuantidade(4);

        ItemPedido i7 = new ItemPedido();
        i7.setPedido(p6);
        i7.setSabor(s5);
        i7.setQuantidade(2);

        ItemPedido i8 = new ItemPedido();
        i8.setPedido(p7);
        i8.setSabor(s3);
        i8.setQuantidade(1);

        ItemPedido i9 = new ItemPedido();
        i9.setPedido(p8);
        i9.setSabor(s1);
        i9.setQuantidade(3);

        itemPedidoRepository.save(i1);
        itemPedidoRepository.save(i2);
        itemPedidoRepository.save(i3);
        itemPedidoRepository.save(i4);
        itemPedidoRepository.save(i5);
        itemPedidoRepository.save(i6);
        itemPedidoRepository.save(i7);
        itemPedidoRepository.save(i8);
        itemPedidoRepository.save(i9);
    }

}