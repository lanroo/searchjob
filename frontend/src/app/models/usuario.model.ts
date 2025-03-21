export interface Usuario {
  id?: number;
  nome: string;
  email: string;
  senha?: string;
  telefone?: string;
  fotoPerfil?: string;
  biografia?: string;
  tipoUsuario: string;
  dataCriacao?: string;
  dataAtualizacao?: string;
  ativo: boolean;
}
