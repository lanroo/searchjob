import { Component, OnInit } from "@angular/core";
import { FormBuilder, FormGroup, Validators } from "@angular/forms";
import { ActivatedRoute, Router } from "@angular/router";
import { Tarefa } from "../../models/tarefa.model";
import { TarefaService } from "../../services/tarefa.service";

@Component({
  selector: "app-tarefa-form",
  templateUrl: "./tarefa-form.component.html",
  styleUrls: ["./tarefa-form.component.scss"],
})
export class TarefaFormComponent implements OnInit {
  tarefaForm: FormGroup;
  isEdicao: boolean = false;
  tarefaId: number | null = null;
  carregando: boolean = false;
  salvando: boolean = false;
  erro: string | null = null;

  constructor(
    private formBuilder: FormBuilder,
    private tarefaService: TarefaService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.tarefaForm = this.formBuilder.group({
      titulo: ["", [Validators.required, Validators.minLength(3)]],
      descricao: ["", [Validators.required]],
      concluida: [false],
    });
  }

  ngOnInit(): void {
    this.route.params.subscribe((params) => {
      if (params["id"]) {
        this.isEdicao = true;
        this.tarefaId = +params["id"];
        this.carregarTarefa(this.tarefaId);
      }
    });
  }

  carregarTarefa(id: number): void {
    this.carregando = true;
    this.tarefaService.obterTarefa(id).subscribe({
      next: (tarefa) => {
        this.tarefaForm.patchValue({
          titulo: tarefa.titulo,
          descricao: tarefa.descricao,
          concluida: tarefa.concluida,
        });
        this.carregando = false;
      },
      error: (error) => {
        this.erro = "Erro ao carregar tarefa. Verifique se ela existe.";
        this.carregando = false;
        console.error("Erro ao carregar tarefa:", error);
      },
    });
  }

  onSubmit(): void {
    if (this.tarefaForm.invalid) {
      this.tarefaForm.markAllAsTouched();
      return;
    }

    this.salvando = true;
    const tarefa: Tarefa = this.tarefaForm.value;

    if (this.isEdicao && this.tarefaId) {
      this.tarefaService.atualizarTarefa(this.tarefaId, tarefa).subscribe({
        next: () => {
          this.salvando = false;
          this.router.navigate(["/tarefas"]);
        },
        error: (error) => {
          this.salvando = false;
          this.erro = "Erro ao atualizar tarefa. Tente novamente mais tarde.";
          console.error("Erro ao atualizar tarefa:", error);
        },
      });
    } else {
      this.tarefaService.criarTarefa(tarefa).subscribe({
        next: () => {
          this.salvando = false;
          this.router.navigate(["/tarefas"]);
        },
        error: (error) => {
          this.salvando = false;
          this.erro = "Erro ao criar tarefa. Tente novamente mais tarde.";
          console.error("Erro ao criar tarefa:", error);
        },
      });
    }
  }

  cancelar(): void {
    this.router.navigate(["/tarefas"]);
  }
}
