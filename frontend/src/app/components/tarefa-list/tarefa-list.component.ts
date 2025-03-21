import { Component, OnInit } from "@angular/core";
import { Tarefa } from "../../models/tarefa.model";
import { TarefaService } from "../../services/tarefa.service";

@Component({
  selector: "app-tarefa-list",
  templateUrl: "./tarefa-list.component.html",
  styleUrls: ["./tarefa-list.component.scss"],
})
export class TarefaListComponent implements OnInit {
  tarefas: Tarefa[] = [];
  filtroStatus: string = "todas";
  termoBusca: string = "";
  carregando: boolean = false;
  erro: string | null = null;
  tituloPagina: string = "Vagas de Emprego Disponíveis";
  subtituloPagina: string = "Encontre as melhores oportunidades de trabalho";

  constructor(private tarefaService: TarefaService) {}

  ngOnInit(): void {
    this.carregarTarefas();
  }

  carregarTarefas(): void {
    this.carregando = true;
    this.erro = null;

    let concluida: boolean | undefined;
    if (this.filtroStatus === "pendentes") {
      concluida = false;
    } else if (this.filtroStatus === "concluidas") {
      concluida = true;
    }

    this.tarefaService.listarTarefas(concluida, this.termoBusca).subscribe({
      next: (tarefas) => {
        this.tarefas = tarefas;
        this.carregando = false;
      },
      error: (error) => {
        this.erro = "Erro ao carregar vagas. Tente novamente mais tarde.";
        this.carregando = false;
        console.error("Erro ao carregar vagas:", error);
      },
    });
  }

  alternarStatus(tarefa: Tarefa): void {
    const tarefaAtualizada = { ...tarefa, concluida: !tarefa.concluida };

    this.tarefaService.atualizarTarefa(tarefa.id!, tarefaAtualizada).subscribe({
      next: (tarefaResposta) => {
        const index = this.tarefas.findIndex((t) => t.id === tarefa.id);
        if (index !== -1) {
          this.tarefas[index] = tarefaResposta;
        }
      },
      error: (error) => {
        console.error("Erro ao atualizar vaga:", error);
        this.erro = "Erro ao atualizar vaga. Tente novamente mais tarde.";
      },
    });
  }

  deletarTarefa(id: number): void {
    if (confirm("Tem certeza que deseja excluir esta vaga?")) {
      this.tarefaService.deletarTarefa(id).subscribe({
        next: () => {
          this.tarefas = this.tarefas.filter((tarefa) => tarefa.id !== id);
        },
        error: (error) => {
          console.error("Erro ao excluir vaga:", error);
          this.erro = "Erro ao excluir vaga. Tente novamente mais tarde.";
        },
      });
    }
  }

  aplicarFiltro(): void {
    this.carregarTarefas();
  }

  limparFiltros(): void {
    this.filtroStatus = "todas";
    this.termoBusca = "";
    this.carregarTarefas();
  }
}
