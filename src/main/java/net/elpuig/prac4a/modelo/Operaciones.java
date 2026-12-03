package net.elpuig.prac4a.modelo;

import net.elpuig.prac4a.basededatos.ConexBD;
import net.elpuig.prac4a.javabeans.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class Operaciones {

    private static ArrayList<Mensaje> mensajes = new ArrayList<>();

    public synchronized ArrayList<Mensaje> obtenerMensajes(String destino) throws SQLException {

        ArrayList<Mensaje> mensajesEncontrados=null;
        String sql =
                "SELECT remitente, destinatario, texto FROM mensajes WHERE destinatario=?";

        try (Connection c = ConexBD.getConnection();
             PreparedStatement sentencia = c.prepareStatement(sql)) {
            sentencia.setString(1, destino);
            try(ResultSet rs = sentencia.executeQuery()) {
                    while (rs.next()) {
                        Mensaje mensaje = new Mensaje(rs.getString("remitente"), rs.getString("destinatario"), rs.getString("texto"));
                    }
                }
                mensajes.add(mensaje);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
//        if (mensajes.size()>0) {
//            for (Mensaje m:mensajes) {
//                if (destino.equalsIgnoreCase(m.getDestino())) {
//                    if (mensajesEncontrados==null)
//                        mensajesEncontrados=new ArrayList<Mensaje>();
//
//                    mensajesEncontrados.add(m);
//                }
//            }
//        }

        return mensajes;
    }

    public synchronized void grabaMensaje(Mensaje m) {
        Operaciones.mensajes.add(m);
    }
}
