package resoul.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import resoul.Models.DepartmentMaster;
import resoul.Repository.DepartmentRepository;
import resoul.interfaces.DepartmentInterface;

@Controller
public class DepartmentController {
	
	@Autowired
	private DepartmentInterface _dep;

	@GetMapping("/departments")
	public String index(Model model) {
		List<DepartmentMaster> data = _dep.GetList();
		model.addAttribute("departments",data);
		return "department/index";
	}
	
	@GetMapping("/department/create")
	public String create(Model model) {
		
		return "department/create";
	}
	
	@PostMapping("/department/create")
	public String createPost(
			Model model,
			@ModelAttribute("DepartmentMaster") DepartmentMaster dep) {
		String response="";
		try {
			String result = _dep.CreateAndSave(dep);
			if(result.equals("Success"))
			{
				return "redirect:/departments";	
			}
			else {
				model.addAttribute("errorMessage",result);
			}
		}
		catch (Exception e) {
			model.addAttribute("errorMessage","Error Occurred");
		}
		
		return "department/create";
	}
	
	
	@GetMapping("/department/edit/{id}")
	public String edit(Model model,@PathVariable("id") String id) {
		DepartmentMaster data = _dep.GetByDepId(id);
		model.addAttribute("data",data);
		return "department/edit";
	}
	
	@PostMapping("/department/edit/{id}")
	public String editPost(Model model,
			@PathVariable("id") String id,
			@ModelAttribute("DepartmentMaster") DepartmentMaster dep) {
		DepartmentMaster data = _dep.GetByDepId(id);
		model.addAttribute("data",data);
		try {
			dep.setDepId(id);
			String result = _dep.CreateAndSave(dep);
			if(result.equals("Success"))
			{
				return "redirect:/departments";
			}
			else {
				model.addAttribute("errorMessage",result);
			}
		}catch (Exception e) {
			model.addAttribute("errorMessage","Error Occurred");
		}
		
		return "department/edit";
	}
	
	@GetMapping("/department/delete/{id}")
	public String Delete(@PathVariable("id") String id) {
		String deleteDepartment = _dep.DeleteDepartment(id);
		return "redirect:/departments";
	}
	
}
