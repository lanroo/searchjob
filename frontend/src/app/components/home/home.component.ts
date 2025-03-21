import { Component } from "@angular/core";

@Component({
  selector: "app-home",
  templateUrl: "./home.component.html",
  styleUrls: ["./home.component.scss"],
})
export class HomeComponent {
  title = "EmpregoFácil";
  subtitle = "Sua plataforma de empregos";
  description = "Conectando profissionais talentosos a oportunidades incríveis";
  features = [
    {
      icon: "bi-search",
      title: "Busca Inteligente",
      description: "Encontre vagas que combinam com seu perfil profissional",
    },
    {
      icon: "bi-briefcase",
      title: "Vagas Exclusivas",
      description: "Acesse oportunidades em empresas de destaque no mercado",
    },
    {
      icon: "bi-person-check",
      title: "Perfil Profissional",
      description:
        "Destaque suas habilidades e experiências para os recrutadores",
    },
  ];
}
