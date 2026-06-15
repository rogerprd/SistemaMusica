package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.stereotype.Controller;

@Controller
public class MusicaWebController {

    @Autowired
    private MusicaDAO dao;


    @GetMapping("/musicas")
    public String listar(Model model) {
        model.addAttribute("listaMusicas", dao.findAll());
        model.addAttribute("musicaNova", new Musica());
        return "lista_musica";
    }


    @GetMapping("/musicas/incluir")
    public String abrirFormulario(Model model) {
        model.addAttribute("musica", new Musica());
        return "cad_musica";
    }

    @PostMapping("/musicas")
    public String salvar(Musica musica, RedirectAttributes redirectAttributes) {
        dao.save(musica);
        redirectAttributes.addFlashAttribute("mensagem", "Música salva com sucesso!");
        return "redirect:/musicas";
    }
    
    
    @GetMapping("/musicas/editar/{id}")
    public String abrirFormularioEditar(@PathVariable Integer id, Model model) {
    	Musica musica = dao.findById(id).get();
    	model.addAttribute("musica", musica);
    	return "cad_musica";
    }
    
    
    @PostMapping("/musicas/editar")
    public String editar(Musica musica, RedirectAttributes redirectAttributes) {
    	dao.save(musica);
    	redirectAttributes.addFlashAttribute("mensagem", "Música editada com sucesso!");
    	return "redirect:/musicas";
    }
    
    
    @GetMapping("/musicas/excluir/{id}")
    public String excluirMusica(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
    	dao.deleteById(id);
    	redirectAttributes.addFlashAttribute("mensagem", "Música excluída com sucesso!");
    	return "redirect:/musicas";
    }
    
}