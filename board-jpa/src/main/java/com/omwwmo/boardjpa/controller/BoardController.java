package com.omwwmo.boardjpa.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.omwwmo.boardjpa.domain.Board;
import com.omwwmo.boardjpa.service.BoardService;
import com.omwwmo.boardjpa.service.BoardUserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {
	private final BoardService boardService;
	private final BoardUserService boardUserService;
	
	private List<Board> articleList;
	
	@GetMapping({"/list", "/"})
	public String getArticleList(Model model) {
		articleList = boardService.listArticles();
		model.addAttribute("dataList", articleList);
		return "list";
	}
	
	@GetMapping({"/list/{name}"})
	public String getArticleByName(Model model, @PathVariable("name") String paramName) {
		articleList = boardService.listByName(paramName);
		model.addAttribute("dataList", articleList);
		return "list";
	}
	
	@GetMapping("/add")
	public String writeArticle() {
		return "write";
	}
	
	@PostMapping("/addarticle")
	public String addArticle(@RequestParam(value="i_title") String title, @RequestParam(value="i_content") String content, Principal principal) {
		Board board = new Board();
		board.setTitle(title);
		board.setContent(content);
		board.setWriter(boardUserService.getUser(principal.getName()));
		
		boardService.addArticle(board);
		return "redirect:list";
	}
	
	@GetMapping("/view")
	public ModelAndView viewArticle(@RequestParam(value="no") String articleNo) {
		Board board = boardService.viewArticle(Integer.parseInt(articleNo));
		ModelAndView mv = new ModelAndView();
		mv.setViewName("view");
		mv.addObject("article", board);
		return mv;
	}
	
	@PostMapping("/remove")
	public String removeArticle(@RequestParam String articleNo) {
		boardService.removeArticle(Integer.parseInt(articleNo));
		return "redirect:list";
	}
	
	@PostMapping("/edit")
	public String editArticle(@RequestParam String articleNo, @RequestParam String title, @RequestParam String content,
			RedirectAttributes redirectAttr) {
		Board board = new Board();
		board.setId(Integer.parseInt(articleNo));
		board.setTitle(title);
		board.setContent(content);
		boardService.editArticle(board);
		redirectAttr.addAttribute("no", articleNo);
		return "redirect:view";
	}
	
}
