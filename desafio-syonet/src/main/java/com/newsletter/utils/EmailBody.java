package com.newsletter.utils;

import com.newsletter.entities.noticia.Noticia;
import com.newsletter.entities.cliente.Cliente;

import java.time.LocalDate;
import java.util.List;

public class EmailBody {

    public static String gerarCorpoEmail(Cliente cliente, List<Noticia> noticias) {
        StringBuilder corpo = new StringBuilder();
        corpo.append("<html><body>");
        corpo.append("<p>Bom dia, ").append(cliente.getNome()).append(".</p>");
        
        if (cliente.getDataNascimento() != null && cliente.getDataNascimento().equals(LocalDate.now())) {
            corpo.append("<p>Feliz aniversário!</p>");
        }
        
        corpo.append("<p>Segue as notícias de hoje:</p>");
        corpo.append("<ul>");
        
        for (Noticia noticia : noticias) {
            corpo.append("<li>");
            if (noticia.getLink() != null && !noticia.getLink().isEmpty()) {
                corpo.append("<a href=\"").append(noticia.getLink())
                .append("\">").append(noticia.getTitulo()).append("</a>");
            } else {
                corpo.append(noticia.getTitulo());
            }
            corpo.append("<p>").append(noticia.getDescricao()).append("</p>");
            corpo.append("</li>");
        }
        
        corpo.append("</ul>");
        corpo.append("<p>Até a próxima.</p>");
        corpo.append("</body></html>");
        
        return corpo.toString();
    }
}
