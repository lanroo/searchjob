import { Component, OnInit } from "@angular/core";
import { Vaga } from "../../models/vaga.model";
import { VagaService } from "../../services/vaga.service";

@Component({
  selector: "app-vaga-list",
  templateUrl: "./vaga-list.component.html",
  styleUrls: ["./vaga-list.component.scss"],
})
export class VagaListComponent implements OnInit {
  vagas: any[] = [];
  filtros: any = {
    titulo: "",
    localizacao: "",
    modalidadeTrabalho: "",
    tipoContrato: "",
  };
  carregando: boolean = false;
  erro: string | null = null;
  tituloPagina: string = "Vagas de Emprego Disponíveis";
  subtituloPagina: string = "Encontre as melhores oportunidades de trabalho";

  // Arrays para dropdowns de filtros
  modalidades = [
    { valor: "", label: "Todas modalidades" },
    { valor: "PRESENCIAL", label: "Presencial" },
    { valor: "REMOTO", label: "Remoto" },
    { valor: "HIBRIDO", label: "Híbrido" },
  ];

  tiposContrato = [
    { valor: "", label: "Todos contratos" },
    { valor: "CLT", label: "CLT" },
    { valor: "PJ", label: "PJ" },
    { valor: "TEMPORARIO", label: "Temporário" },
    { valor: "ESTAGIO", label: "Estágio" },
    { valor: "FREELANCER", label: "Freelancer" },
  ];

  // Dados mockados para visualização
  vagasMock = [
    {
      id: 1,
      titulo: "Desenvolvedor Full Stack Senior",
      empresa: { nome: "Tech Solutions" },
      descricao:
        "Procuramos um desenvolvedor full stack experiente para liderar projetos desafiadores...",
      localizacao: "São Paulo, SP",
      modalidadeTrabalho: "REMOTO",
      tipoContrato: "CLT",
      salarioMinimo: 8000,
      salarioMaximo: 12000,
      habilidades: ["React", "Node.js", "TypeScript", "AWS"],
      dataCriacao: new Date(),
    },
  ];

  constructor(private vagaService: VagaService) {}

  ngOnInit(): void {
    // Por enquanto não vamos carregar do backend
    // this.carregarVagas();
  }

  carregarVagas(): void {
    this.carregando = true;
    this.erro = null;

    // Implementar quando conectar com backend
    setTimeout(() => {
      this.carregando = false;
    }, 1000);
  }

  aplicarFiltro(): void {
    this.carregarVagas();
  }

  limparFiltros(): void {
    this.filtros = {
      titulo: "",
      localizacao: "",
      modalidadeTrabalho: "",
      tipoContrato: "",
    };
    this.carregarVagas();
  }

  candidatar(vagaId: number): void {
    console.log("Candidatura para vaga:", vagaId);
  }
}
