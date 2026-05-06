package com.ss9.bt2;

@GetMapping("/home")
public String homePage(@CookieValue(name = "guest_name", required = false, defaultValue = "Khách lạ") String guestName,
                       Model model) {
    if ("Khách lạ".equals(guestName)) {
        model.addAttribute("msg", "Chào khách lạ!");
    } else {
        model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
    }
    return "home-page";
}

