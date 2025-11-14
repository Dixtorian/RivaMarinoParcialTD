package com.rober.usuarios.dto;


public class UsuarioDTO {
    private String noidUsuarioDTO;
    private String nonombreDTO;
    private String noclaveDTO;

    public String getNoidUsuarioDTO() {
        return noidUsuarioDTO;
    }

    public void setNoidUsuarioDTO(String noidUsuarioDTO) {
        this.noidUsuarioDTO = noidUsuarioDTO;
    }

    public String getNonombreDTO() {
        return nonombreDTO;
    }

    public void setNonombreDTO(String nonombreDTO) {
        this.nonombreDTO = nonombreDTO;
    }

    public String getNoclaveDTO() {
        return noclaveDTO;
    }

    public void setNoclaveDTO(String noclaveDTO) {
        this.noclaveDTO = noclaveDTO;
    }

    public UsuarioDTO(String noclaveDTO, String nonombreDTO) {
        this.noclaveDTO = noclaveDTO;
        this.nonombreDTO = nonombreDTO;
    }
}
