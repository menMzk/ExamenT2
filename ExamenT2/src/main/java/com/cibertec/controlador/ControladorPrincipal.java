package com.cibertec.controlador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cibertec.modelo.Producto;

import jakarta.servlet.http.HttpSession;

@Controller
public class ControladorPrincipal {

    private List<Producto> listaProducto = new ArrayList<>();

    @GetMapping("/")
    public String login() {
        return "sesion";
    }

    @PostMapping("/login")
    public String ingresar(
            @RequestParam String usuario,
            @RequestParam String contrasena,
            HttpSession session,
            Model model) {

        if (("Administrador".equalsIgnoreCase(usuario) && "123".equals(contrasena)) ||
            ("Recepcion".equalsIgnoreCase(usuario) && "456".equals(contrasena))) {

            session.setAttribute("usuarioLogueado", usuario);
            return "redirect:/mantenimiento";
        }

        model.addAttribute("error", "Credenciales incorrectas");
        return "sesion";
    }

    @GetMapping("/mantenimiento")
    public String mostrarFormulario(HttpSession session, Model model) {
        String logueado = (String) session.getAttribute("usuarioLogueado");
        if (logueado == null) {
            return "redirect:/";
        }

        model.addAttribute("username", logueado);
        return "formulario";
    }

    @PostMapping("/productos/guardar")
    public String guardar(
            @RequestParam int id,
            @RequestParam String nombre,
            @RequestParam double precio,
            @RequestParam int cantidad) {

        Producto nuevoProducto = new Producto(id, nombre, precio, cantidad);
        listaProducto.add(nuevoProducto);

        return "redirect:/reporte";
    }

    @GetMapping("/reporte")
    public String reporte(HttpSession session, Model model) {
        String logueado = (String) session.getAttribute("usuarioLogueado");
        if (logueado == null) {
            return "redirect:/";
        }

        model.addAttribute("username", logueado);
        model.addAttribute("listaProducto", listaProducto);
        return "productos";
    }

    @GetMapping("/cerrarsession")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}