package br.com.univille.pizzaria_crud.controller;

import br.com.univille.pizzaria_crud.model.Pedido;
import br.com.univille.pizzaria_crud.service.ClienteService;
import br.com.univille.pizzaria_crud.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listar(
            @RequestParam(required = false) String nome,
            Model model) {

        if (nome != null && !nome.isBlank()) {
            model.addAttribute("pedidos",
                    pedidoService.buscarPorCliente(nome));
        } else {
            model.addAttribute("pedidos",
                    pedidoService.listarTodos());
        }

        model.addAttribute("nome", nome);

        return "pedido/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model){

        model.addAttribute("pedido", new Pedido());

        model.addAttribute("clientes",
                clienteService.listarTodos());

        return "pedido/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){

        model.addAttribute("pedido",
                pedidoService.buscarPorId(id));

        model.addAttribute("clientes",
                clienteService.listarTodos());

        return "pedido/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id){

        pedidoService.excluir(id);

        return "redirect:/pedidos";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Pedido pedido){

        pedidoService.salvar(pedido);

        return "redirect:/pedidos";
    }

    @GetMapping("/{id}")
    public String detalhes(@PathVariable Long id, Model model) {

        Pedido pedido = pedidoService.buscarPorId(id);

        model.addAttribute("pedido", pedido);

        model.addAttribute("itens", pedido.getItens());

        return "pedido/detalhes";
    }

}