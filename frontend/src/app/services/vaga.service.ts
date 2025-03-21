import { Injectable } from "@angular/core";
import { HttpClient, HttpParams } from "@angular/common/http";
import { Observable } from "rxjs";
import { Vaga } from "../models/vaga.model";

@Injectable({
  providedIn: "root",
})
export class VagaService {
  private apiUrl = "/api/vagas";

  constructor(private http: HttpClient) {}

  listarVagas(params?: any): Observable<Vaga[]> {
    let httpParams = new HttpParams();

    if (params) {
      if (params.titulo) {
        httpParams = httpParams.set("titulo", params.titulo);
      }
      if (params.localizacao) {
        httpParams = httpParams.set("localizacao", params.localizacao);
      }
      if (params.modalidadeTrabalho) {
        httpParams = httpParams.set(
          "modalidadeTrabalho",
          params.modalidadeTrabalho
        );
      }
      if (params.tipoContrato) {
        httpParams = httpParams.set("tipoContrato", params.tipoContrato);
      }
      if (params.nivelExperiencia) {
        httpParams = httpParams.set(
          "nivelExperiencia",
          params.nivelExperiencia
        );
      }
      if (params.salarioMinimo) {
        httpParams = httpParams.set("salarioMinimo", params.salarioMinimo);
      }
      if (params.salarioMaximo) {
        httpParams = httpParams.set("salarioMaximo", params.salarioMaximo);
      }
      if (params.empresaId) {
        httpParams = httpParams.set("empresaId", params.empresaId);
      }
      if (params.habilidadeId) {
        httpParams = httpParams.set("habilidadeId", params.habilidadeId);
      }
    }

    return this.http.get<Vaga[]>(this.apiUrl, { params: httpParams });
  }

  obterVaga(id: number): Observable<Vaga> {
    return this.http.get<Vaga>(`${this.apiUrl}/${id}`);
  }

  criarVaga(vaga: Vaga): Observable<Vaga> {
    return this.http.post<Vaga>(this.apiUrl, vaga);
  }

  atualizarVaga(id: number, vaga: Vaga): Observable<Vaga> {
    return this.http.put<Vaga>(`${this.apiUrl}/${id}`, vaga);
  }

  deletarVaga(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  candidatar(vagaId: number): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/${vagaId}/candidaturas`, {});
  }
}
