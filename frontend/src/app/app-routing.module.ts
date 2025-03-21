import { NgModule } from "@angular/core";
import { RouterModule, Routes } from "@angular/router";
import { VagaListComponent } from "./components/vaga-list/vaga-list.component";
import { HomeComponent } from "./components/home/home.component";

// Posteriormente esses imports serão atualizados quando criarmos os novos componentes
// import { VagaListComponent } from "./components/vaga-list/vaga-list.component";
// import { VagaFormComponent } from "./components/vaga-form/vaga-form.component";
// import { LoginComponent } from "./components/login/login.component";
// import { CadastroComponent } from "./components/cadastro/cadastro.component";
// import { PerfilComponent } from "./components/perfil/perfil.component";

const routes: Routes = [
  { path: "", component: HomeComponent },
  { path: "vagas", component: VagaListComponent },
  { path: "**", redirectTo: "/" },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
