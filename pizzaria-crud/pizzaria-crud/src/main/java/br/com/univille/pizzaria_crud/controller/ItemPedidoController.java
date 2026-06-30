package br.com.univille.pizzaria_crud.controller;

import br.com.univille.pizzaria_crud.model.ItemPedido;
import br.com.univille.pizzaria_crud.service.ItemPedidoService;
import br.com.univille.pizzaria_crud.service.PedidoService;
import br.com.univille.pizzaria_crud.service.SaborService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/itens")
public class ItemPedidoController {

    @Autowired
    private ItemPedidoService itemService;

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private SaborService saborService;

    @GetMapping
    public String listar(
            @RequestParam(required =false) String nome,
            Model model){

        if(nome != null && !nome.isBlank()){
            model.addAttribute("itens",
                    itemService.buscarPorSabor(nome));
        }else{
            model.addAttribute("itens",
                    itemService.listarTodos());
        }

        model.addAttribute("nome", nome);

        return "itempedido/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model){

        model.addAttribute("itemPedido", new ItemPedido());

        model.addAttribute("pedidos", pedidoService.listarTodos());

        model.addAttribute("sabores", saborService.listarTodos());

        return "itempedido/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        model.addAttribute("itemPedido",
                itemService.buscarPorId(id));

        model.addAttribute("pedidos",
                pedidoService.listarTodos());

        model.addAttribute("sabores",
                saborService.listarTodos());

        return "itempedido/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {

        itemService.excluir(id);

        return "redirect:/itens";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute ItemPedido item){

        itemService.salvar(item);

        return "redirect:/itens";
    }

}