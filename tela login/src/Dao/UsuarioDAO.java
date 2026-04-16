package dao;

import DTO.UsuarioDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public boolean logar(UsuarioDTO dto) {

        Connection conn = ConexaoDAO.conectar();

        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND senha = ?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, dto.getUsuario());
            pst.setString(2, dto.getSenha());

            ResultSet rs = pst.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.out.println("Erro no login: " + e.getMessage());
            return false;
        }
    }
}