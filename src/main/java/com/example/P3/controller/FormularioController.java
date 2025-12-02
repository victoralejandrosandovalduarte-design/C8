    package com.example.P3.controller;

    import com.example.P3.Servicio.UsuarioServicio;
    import com.example.P3.Model.Usuario;
import jakarta.servlet.http.HttpSession;
    import org.springframework.stereotype.Controller;
    //import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PostMapping;


    //import com.example.P3.model.Usuario;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
   
    @Controller

    public class FormularioController {

        @Autowired
        private UsuarioServicio usuarioServicio;

        @GetMapping("/")
        public String inicio (Model model){

               model.addAttribute("usuario", new Usuario());
               return "registrarse";
        }
        @PostMapping("/usuario")
        public String guardar (@ModelAttribute Usuario usuario, Model model){
            //Validar contraseña
            if (!usuario.getClave().equals(usuario.getConfirmarClave())){
            model.addAttribute("errorClave", "Las claves no coinciden");
            model.addAttribute("usuario", usuario);
            return "registrarse";
            
            }
         usuarioServicio.guardar(usuario);    
          return "redirect:/usuarios";

        }

        @GetMapping("/usuarios")
        public String obtenerTodos(Model model){

            model.addAttribute("usuarios", usuarioServicio.listar());
            return "listado";

        }
        @GetMapping("/editar/{id}")
        public String editar(@PathVariable Long id,Model model){
            Usuario usuario = usuarioServicio.buscarporId(id);
            model.addAttribute("usuario", usuario);
            return "form";
        
        }
        @GetMapping("/eliminar/{id}")
        public String eliminar (@PathVariable Long id,Model model){
            System.out.println("este id: " + id);
            usuarioServicio.eliminar(id);
            model.addAttribute("usuarios", usuarioServicio.listar());
            return "listado";
        }
        
        @GetMapping("/login")
        public String login(Model model){
            model.addAttribute("usuario", new Usuario());
            return "login";
        }
        @PostMapping("/principal")
        public String procesarLogin(@ModelAttribute Usuario usuario,Model model){
            Usuario autenticado =usuarioServicio.autenticar(usuario.getEmail(), usuario.getClave());
            if(autenticado !=null){
            model.addAttribute("email", autenticado.getEmail());
            return "principal";
            } else{
                model.addAttribute("errorLogin", "Email o clave incorrectos");
                return "login";
            }
        }
        
        @PostMapping("/logout")
        public String logout(HttpSession sesion,Model model){
        sesion.invalidate();
        model.addAttribute("usuario", new Usuario());
        return "registrarse";
        }
    }
    /*
        //Muestra el formulario GET- 
        //sirve para manejar solicitudes HTTP GET especialmente (se usan para definir endpoints que obtienen datos)
        @GetMapping("/formulario")

        public String mostrarformulario(Model model){
        model.addAttribute("usuario", new Usuario());
        return "form"; //form.htlm
        }
    //Procesa los datos enviados POSTMapping
        @PostMapping("/procesar")
        public String procesarFormulario(Usuario usuario, Model model){
            model.addAttribute("usuario", usuario);
            return "resultado";//resultado.html

        }

       @GetMapping("/")
    public String inicio() {
        return "index";
    }

        */

