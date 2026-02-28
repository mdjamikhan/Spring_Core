package com.lpu;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller

public class controller {

	@RequestMapping("/ho")
	public String homePage() {
		return "home";

	}

	private EmpDao empo = new EmpDao();

	@RequestMapping("/hi")
	public String takeRequstHii() {
		return "page";
	}

	@RequestMapping("/data")
	public String sendData(Model model) {
		model.addAttribute("name", "jami");
		model.addAttribute("phone", 977364);
		return "display";

	}

	@RequestMapping("/data2")

	public ModelAndView sendData2(ModelAndView mv) {
		mv.addObject("name", "MD jami khan");
		mv.addObject("phone", 122334);
		mv.setViewName("display");

		return mv;

	}
// 	@RequestMapping("/reg")
// 	//public ModelAndView register(@RequestParam (value="name")String name, @RequestParam(value="phone")String phone,@RequestParam(value="email")String email ) {
// 	System.out.println(name);
// 	System.out.println(email);
// 	System.out.println(phone);
// 	
// 	ModelAndView mv=new ModelAndView();
// 	mv.addObject("name",name);
// 	mv.addObject("phone",phone);
// 	
// 	mv.addObject("email",email);
// 	
// 	mv.setViewName("display.jsp");
// 	return mv;

	@RequestMapping("/reg2")
	public ModelAndView register(@ModelAttribute Student s) {
		// ModelAndView mv=new ModelAndView();

		System.out.println(s.getName());
		System.out.println(s.getEmail());
		System.out.println(s.getPhone());

		ModelAndView mv = new ModelAndView();
		mv.addObject("name", s.getName());
		mv.addObject("phone", s.getPhone());
		mv.addObject("email", s.getEmail());
		mv.setViewName("display");
		return mv;

	}

	@RequestMapping("/emp")
	public String EmployeeDetails(@ModelAttribute Employee e) {
		empo.saveData(e);
		ModelAndView mv = new ModelAndView();
		mv.addObject("id", e.getId());
		mv.addObject("name", e.getName());
		mv.addObject("email", e.getEmail());

		return "redirect:/all";

		// mv.setViewName("display");

	}

	@RequestMapping("/register")
	public String sendData() {
		return "EmployeeDisplay";
	}

	@RequestMapping("/update")
	public ModelAndView updateData(@RequestParam(value = "id") int id) {

		Employee emp = empo.fetchData(id);
		ModelAndView mv = new ModelAndView();

		mv.addObject("emp", emp);
		mv.setViewName("updateEmp");

		return mv;

	}

	@RequestMapping("/saveData")
	public String saveUpdateedData(@ModelAttribute Employee e) {
		empo.updateData(e);
		ModelAndView mv = new ModelAndView();
		mv.addObject("id", e.getId());
		mv.addObject("name", e.getName());
		mv.addObject("email", e.getEmail());

		return "redirect:/all";

	}

	@RequestMapping("/delete")
	public String DeleteData(@RequestParam(value = "id") int id) {
		ModelAndView mv = new ModelAndView();

		int val = empo.deleteData(id);

		if (val == 1) {

			mv.addObject("msg", "Employee with ID " + id + " deleted successfully");

			// mv.setViewName("deleteMessage");

			return "redirect:/all";
		}

		return "redirect:/all";

	}

	@RequestMapping("/all")
	public ModelAndView fetchAll() {
		List<Employee> list = empo.fetchAll();
		ModelAndView mv = new ModelAndView();
		mv.addObject("list", list);
		mv.setViewName("/allEmployees");
		return mv;
	}

	@RequestMapping("/find")
	public ModelAndView findEmployee(@RequestParam(value = "id") int id) {

		Employee data = empo.fetchData(id);
		ModelAndView mv = new ModelAndView();
		mv.addObject("id", data.getId());
		mv.addObject("name", data.getName());
		mv.addObject("email", data.getEmail());

		mv.setViewName("display");

		return mv;

	}
	
	
 
    // Open registration page
    @RequestMapping("/registerPage")
    public String openRegister() {
        return "register";   // register.jsp
    }

    // Save registration
    @RequestMapping("/register")
    public ModelAndView registerUser(@ModelAttribute User user) {

        empo.saveUser(user);

        ModelAndView mv = new ModelAndView();
        mv.addObject("msg", "Registration Successful!");
        mv.setViewName("login");  // redirect to login page
        return mv;
    }

    // Open login page
    @RequestMapping("/loginPage")
    public String openLogin() {
        return "login";  // login.jsp
    }

    // Login check
    @RequestMapping("/login")
    public ModelAndView loginUser(@RequestParam String email,
                                  @RequestParam String password) {

        User user = empo.login(email, password);

        ModelAndView mv = new ModelAndView();

        if (user != null) {
            mv.addObject("username", user.getUsername());
            mv.setViewName("home");   // home.jsp
        } else {
            mv.addObject("msg", "Invalid Email or Password");
            mv.setViewName("login");
        }

        return mv;
    }


}
