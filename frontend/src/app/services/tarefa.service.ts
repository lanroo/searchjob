import { Injectable } from "@angular/core";
import { HttpClient, HttpParams } from "@angular/common/http";
import { Observable } from "rxjs";
import { Tarefa } from "../models/tarefa.model";

@Injectable({
  providedIn: "root",
})
export class TarefaService {
  private apiUrl = "/api/tarefas";

  constructor(private http: HttpClient) {}

  listarTarefas(concluida?: boolean, titulo?: string): Observable<Tarefa[]> {
    let params = new HttpParams();

    if (concluida !== undefined) {
      params = params.set("concluida", concluida.toString());
    }

    if (titulo) {
      params = params.set("titulo", titulo);
    }

    return this.http.get<Tarefa[]>(this.apiUrl, { params });
  }

  obterTarefa(id: number): Observable<Tarefa> {
    return this.http.get<Tarefa>(`${this.apiUrl}/${id}`);
  }

  criarTarefa(tarefa: Tarefa): Observable<Tarefa> {
    return this.http.post<Tarefa>(this.apiUrl, tarefa);
  }

  atualizarTarefa(id: number, tarefa: Tarefa): Observable<Tarefa> {
    return this.http.put<Tarefa>(`${this.apiUrl}/${id}`, tarefa);
  }

  deletarTarefa(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
