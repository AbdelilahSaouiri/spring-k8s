package net.ensah.k8s.controller;

import net.ensah.k8s.dao.UserDao;
import net.ensah.k8s.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class HomeController {

    private final UserDao dao;

    public HomeController(UserDao dao) {
        this.dao = dao;
    }

    @GetMapping
    public List<User> getUsers() {
        return dao.findAll();
    }
    @GetMapping("/home")
    public String home(){
        return "Hello k8s from spring boot pool !";
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> create(@RequestBody User request){
        dao.save(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
