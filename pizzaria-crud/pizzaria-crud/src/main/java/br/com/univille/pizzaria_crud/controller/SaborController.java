package br.com.univille.pizzaria_crud.controller;

import br.com.univille.pizzaria_crud.model.Sabor;
import br.com.univille.pizzaria_crud.service.SaborService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sabores")
public class SaborController {

    @Autowired
    private SaborService service;

    @GetMapping
    public String listar(
            @RequestParam(required = false) String nome,
            Model model) {

        if (nome != null && !nome.isBlank()) {
            model.addAttribute("sabores",
                    service.buscarPorNome(nome));
        } else {
            model.addAttribute("sabores",
                    service.listarTodos());
        }

        model.addAttribute("nome", nome);

        return "sabor/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model){

        model.addAttribute("sabor", new Sabor());

        return "sabor/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Sabor sabor){

        service.salvar(sabor);

        return "redirect:/sabores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){

        model.addAttribute("sabor", service.buscarPorId(id));

        return "sabor/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id){

        service.excluir(id);

        return "redirect:/sabores";
    }

}