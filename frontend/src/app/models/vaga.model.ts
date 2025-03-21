export interface Vaga {
  id?: number;
  titulo: string;
  descricao: string;
  empresa?: any;
  empresaId?: number;
  localizacao: string;
  tipoContrato: string;
  salarioMinimo?: number;
  salarioMaximo?: number;
  requisitos?: string;
  beneficios?: string;
  nivelExperiencia: string;
  habilidades?: any[];
  modalidadeTrabalho: string;
  dataExpiracao: string;
  dataCriacao?: string;
  dataAtualizacao?: string;
  ativa: boolean;
  numVagas: number;
}
