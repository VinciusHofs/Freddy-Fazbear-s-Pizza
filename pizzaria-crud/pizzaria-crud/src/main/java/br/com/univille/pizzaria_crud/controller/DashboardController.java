package br.com.univille.pizzaria_crud.controller;

import br.com.univille.pizzaria_crud.service.ClienteService;
import br.com.univille.pizzaria_crud.service.PedidoService;
import br.com.univille.pizzaria_crud.service.SaborService;
import br.com.univille.pizzaria_crud.service.ItemPedidoService;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class DashboardController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private SaborService saborService;

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ItemPedidoService itemPedidoService;

    @GetMapping("/")
    public String dashboard(Model model){

        model.addAttribute("totalClientes",
                clienteService.contarClientes());

        model.addAttribute("totalSabores",
                saborService.contarSabores());

        model.addAttribute("totalPedidos",
                pedidoService.contarPedidos());

        model.addAttribute("totalItens",
                itemPedidoService.contarItens());

        model.addAttribute("faturamento",
                pedidoService.faturamentoTotal());

        model.addAttribute("ticketMedio",
                pedidoService.ticketMedio());

        model.addAttribute("maiorPedido",
                itemPedidoService.maiorPedido());

        List<Object[]> sabores = itemPedidoService.listarSaboresMaisVendidos();

        if (!sabores.isEmpty()) {

            model.addAttribute("saborCampeao", sabores.get(0)[0]);

            model.addAttribute("quantidadeCampeao", sabores.get(0)[1]);

        } else {

            model.addAttribute("saborCampeao", "Nenhum");

            model.addAttribute("quantidadeCampeao", 0);

        }

        List<String> nomesSabores = new ArrayList<>();
        List<Integer> quantidadesSabores = new ArrayList<>();

        for (Object[] linha : sabores) {

            nomesSabores.add((String) linha[0]);

            quantidadesSabores.add(((Long) linha[1]).intValue());

        }

        model.addAttribute("nomesSabores", nomesSabores);
        model.addAttribute("quantidadesSabores", quantidadesSabores);

        return "index";
    }

}