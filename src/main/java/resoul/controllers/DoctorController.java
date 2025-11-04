package resoul.controllers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import resoul.Models.DepartmentMaster;
import resoul.Models.DoctorMaster;
import resoul.interfaces.DepartmentInterface;
import resoul.interfaces.DoctoreInterface;

@Controller
public class DoctorController {
	
	@Autowired
	private DoctoreInterface _dr;
	@Autowired
	private DepartmentInterface _dep;

	@GetMapping("/doctors")
	public String GetList(Model model) {
		List<DoctorMaster> data = _dr.GetList();
		List<DepartmentMaster> departments = _dep.GetList();
		ArrayList<DoctorMaster> result = new ArrayList<DoctorMaster>();
		for (DoctorMaster dr : data) {
			
			for (DepartmentMaster dep : departments) {
				if(dr.getDepId().equals(dep.getDepId()))
				{
					dr.setDepId(dep.getDepName());
					break;
				}
			}
			result.add(dr);
		}
		model.addAttribute("data",result);
		return "doctor/index";
	}
	
	@GetMapping("/doctors/{id}")
	public String GetListByDep(Model model,
			@PathVariable("id") String id) {
		List<DoctorMaster> data = _dr.GetListByDep(id);
		model.addAttribute("data",data);
		return "doctor/index";
	}

	@GetMapping("/doctor/create")
	public String Create(Model model) {
		List<DepartmentMaster> depList = _dep.GetActiveList();
		model.addAttribute("departments",depList);
		return "doctor/create";
	}

	@PostMapping("/doctor/create")
	public String CreatePost(Model model,
			@ModelAttribute("DoctorMaster") DoctorMaster dm) {
		String response="";
		List<DepartmentMaster> depList = _dep.GetActiveList();
		model.addAttribute("departments",depList);
		try {
			response = _dr.CreateAndSave(dm);
			if(response.equals("Success"))
			{
				return "redirect:/doctors";
			}
			else {
				model.addAttribute("errorMessage",response);
			}
		}catch (Exception e) {
			model.addAttribute("errorMessage","Error Occurred");
		}
		return "doctor/create";
	}

//	@GetMapping("/doctor/edit/{id}")
//	public String Edit() {
//
//	}
//
//	@PostMapping("/doctor/edit/{id}")
//	public String EditPost() {
//
//	}
//	
//	
//	@GetMapping("/doctor/delete/{id}")
//	public String Delete() {
//
//	}

}
