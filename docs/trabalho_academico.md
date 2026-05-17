# SISTEMAS DE INFORMAÇÃO E SOCIEDADE

## Trabalho Acadêmico: SisMan-DP - Sistema Inteligente de Gestão de Manutenção Predial na Defensoria Pública do Rio de Janeiro

**Autor:** kikin (Estudante de ADS, Estácio)

---

## 1. DIAGNÓSTICO E TEORIZAÇÃO

### 1.1. Identificação das partes envolvidas e parceiros

O projeto "SisMan-DP" visa otimizar os processos de manutenção predial na Defensoria Pública do Estado do Rio de Janeiro (DPRJ) através da implementação de um Sistema de Informação (SI). As partes envolvidas e parceiros essenciais para o sucesso e a contextualização deste trabalho incluem:

*   **Estudante/Analista de Sistemas (kikin):** Responsável pela concepção, análise, desenvolvimento e implementação do SisMan-DP. Atua como elo entre as necessidades operacionais e as soluções tecnológicas, aplicando os conhecimentos adquiridos no curso de Análise e Desenvolvimento de Sistemas (ADS).
*   **Coordenador de Infraestrutura e Manutenção (Fictício):** Representa a gestão da área de manutenção da DPRJ. É o principal stakeholder que define as prioridades, aprova os processos e supervisiona a equipe de manutenção. Sua participação é crucial para a validação dos requisitos do sistema e para a adoção da nova ferramenta.
*   **Equipe de Manutenção Predial (Bombeiros, Eletricistas, Pintores, Gesseiros - Reais/Fictícios):** São os usuários finais do sistema em campo. Sua interação com o SisMan-DP será fundamental para o registro das ordens de serviço, atualização do status das tarefas e coleta de evidências fotográficas. A experiência prática desses profissionais é vital para o design de uma interface intuitiva e funcional.
*   **Setor de Engenharia e Arquitetura (Fictício):** Responsável pelo planejamento e fiscalização de obras e grandes reparos. Pode atuar como parceiro na definição de padrões de manutenção e na análise de dados gerados pelo sistema para decisões estratégicas.
*   **Secretarias Administrativas (Fictício):** Encarregadas da gestão de suprimentos e logística. Serão beneficiadas pela otimização da requisição e retirada de materiais, além de fornecerem dados sobre estoque e fornecedores.
*   **Defensor Público-Geral (Fictício):** Representa a autoridade máxima da instituição. Sua aprovação e assinatura digital nas ordens de serviço são um ponto crítico a ser automatizado, garantindo a legalidade e a agilidade dos processos.

### 1.2. Situação-problema identificada

A gestão da manutenção predial na Defensoria Pública do Rio de Janeiro enfrenta desafios significativos que comprometem a eficiência operacional, a transparência e a agilidade na resolução de problemas. A situação-problema central pode ser descrita pelos seguintes pontos:

*   **Processo Manual e Burocrático de Ordens de Serviço (OS):** As ordens de serviço são predominantemente impressas e requerem a assinatura física do defensor público responsável para sua validação e encerramento. Este processo manual gera lentidão, acúmulo de papelada, risco de extravio de documentos e dificulta o rastreamento do histórico das manutenções [1]. A ausência de um sistema centralizado impede a consulta rápida do status das OS e a geração de relatórios gerenciais eficazes.
*   **Logística de Materiais e Veículos Ineficiente:** A dependência de liberação de veículos de uma empresa terceirizada para o transporte de materiais e equipes, somada à demora na retirada de suprimentos essenciais (como gesso, tintas, fiações), cria gargalos significativos. Isso resulta em atrasos na execução das manutenções, aumento dos custos operacionais devido à ociosidade da equipe e insatisfação dos usuários internos [2]. A falta de um controle de estoque em tempo real agrava a situação, levando a compras emergenciais ou à falta de itens cruciais.
*   **Falta de Transparência e Dificuldade na Prestação de Contas:** A natureza manual dos processos dificulta a auditoria e a prestação de contas sobre os recursos utilizados na manutenção. A ausência de registros digitais padronizados e de um histórico acessível impede a análise de desempenho, a identificação de padrões de falha e a justificação de investimentos em infraestrutura [3].

### 1.3. Demanda sociocomunitária e motivação acadêmica

A demanda sociocomunitária para a otimização da gestão de manutenção predial em órgãos públicos, como a Defensoria Pública, reside na necessidade de **eficiência na aplicação dos recursos públicos** e na **melhoria contínua da infraestrutura** que serve à população. Um ambiente de trabalho adequado e funcional é essencial para que os defensores e servidores possam prestar um serviço de qualidade aos cidadãos, especialmente aqueles em situação de vulnerabilidade que dependem da assistência jurídica gratuita. A ineficiência na manutenção impacta diretamente a qualidade do serviço público, gerando custos desnecessários e atrasos que afetam a comunidade atendida.

Do ponto de vista da **motivação acadêmica**, este trabalho representa uma oportunidade ímpar para o estudante de ADS aplicar os conhecimentos teóricos e práticos adquiridos ao longo do curso em um cenário real e desafiador. A transição de carreira de um profissional da área de manutenção (gesseiro) para um especialista em Sistemas de Informação oferece uma perspectiva única para identificar problemas e propor soluções tecnológicas que realmente atendam às necessidades do dia a dia. A criação do SisMan-DP permite explorar conceitos de:

*   **Análise de Requisitos e Modelagem de Sistemas:** Traduzir as necessidades operacionais em especificações técnicas.
*   **Desenvolvimento de Software:** Utilizar linguagens como Java e Python para construir um sistema robusto e escalável.
*   **Gestão de Projetos de TI:** Planejar, executar e monitorar o desenvolvimento do sistema.
*   **Governança de TI e Segurança da Informação:** Garantir a integridade dos dados e a conformidade com a Lei Geral de Proteção de Dados (LGPD) e outras regulamentações aplicáveis ao setor público [4].
*   **Business Intelligence e Análise de Dados:** Transformar dados brutos de manutenção em informações estratégicas para a tomada de decisão.

Esta experiência acadêmica não só consolida o aprendizado, mas também serve como um **portfólio prático** para a nova carreira em tecnologia, demonstrando a capacidade de resolver problemas complexos com soluções inovadoras.

### 1.4. Objetivos a serem alcançados em relação à situação-problema identificada

Com base na situação-problema identificada, os objetivos do projeto SisMan-DP são:

*   **Automatizar o Processo de Ordens de Serviço:** Implementar um sistema digital para a criação, acompanhamento, aprovação e encerramento de ordens de serviço, eliminando a necessidade de papel e assinaturas físicas. Isso inclui a integração de um módulo de assinatura digital para o defensor público, garantindo a validade jurídica e a agilidade do processo [5].
*   **Otimizar a Logística de Materiais e Veículos:** Desenvolver funcionalidades para a gestão de estoque de materiais de manutenção, permitindo o controle em tempo real, a emissão automática de requisições e a otimização da retirada de suprimentos. Além disso, propor um módulo de agendamento e rastreamento de veículos para o transporte de equipes e materiais, visando reduzir o tempo de espera e os custos operacionais [2].
*   **Aumentar a Transparência e Facilitar a Prestação de Contas:** Criar um painel de controle (dashboard) com indicadores de desempenho (KPIs) da manutenção, permitindo a visualização em tempo real do status das OS, dos custos envolvidos e do histórico de reparos. Isso facilitará a auditoria, a identificação de gargalos e a geração de relatórios para a prestação de contas aos órgãos de controle e à sociedade [3].
*   **Melhorar a Comunicação e Colaboração:** Fornecer uma plataforma centralizada que permita a comunicação eficiente entre a equipe de manutenção, o setor de engenharia, as secretarias e a gestão, garantindo que todos os envolvidos tenham acesso às informações necessárias de forma rápida e organizada.
*   **Gerar Evidências e Portfólio para a Transição de Carreira:** Desenvolver protótipos, trechos de código (Java e Python), diagramas de arquitetura e dashboards no Google Looker Studio que sirvam como evidências concretas do trabalho realizado e como um portfólio robusto para a transição de carreira do estudante para a área de ADS.

---

## Referências

[1] Jusbrasil. *Tecnologia no setor público: benefícios, desafios e tendências*. Disponível em: [https://www.jusbrasil.com.br/artigos/tecnologia-no-setor-publico-beneficios-desafios-e-tendencias/1265088901](https://www.jusbrasil.com.br/artigos/tecnologia-no-setor-publico-beneficios-desafios-e-tendencias/1265088901).

[2] ENAP. *Uso de tecnologias de informação e comunicação na gestão pública*. Disponível em: [https://bibliotecadigital.enap.gov.br/bitstream/1/1613/1/Uso%20de%20tecnologias%20de%20informa%C3%A7%C3%A3o%20e%20comunica%C3%A7%C3%A3o%20na%20gest%C3%A3o%20p%C3%BAblica%20exemplos%20no%20governo%20federal.pdf](https://bibliotecadigital.enap.gov.br/bitstream/1/1613/1/Uso%20de%20tecnologias%20de%20informa%C3%A7%C3%A3o%20e%20comunica%C3%A7%C3%A3o%20na%20gest%C3%A3o%20p%C3%BAblica%20exemplos%20no%20governo%20federal.pdf).

[3] UFRN. *Gestão da manutenção predial no setor público a partir do estudo de caso do edifício da Escola de Ciências e Tecnologia/UFRN*. Disponível em: [https://repositorio.ufrn.br/bitstreams/eabc3cef-412a-4bf8-84df-1a3101750cbd/download](https://repositorio.ufrn.br/bitstreams/eabc3cef-412a-4bf8-84df-1a3101750cbd/download).

[4] UNESP. *Contratos e assinaturas digitais nas transações imobiliárias: uma análise da validade jurídica na era digital*. Disponível em: [https://repositorio.unesp.br/items/93c1d1bb-7126-4d52-a31c-6c5aa058cfd](https://repositorio.unesp.br/items/93c1d1bb-7126-4d52-a31c-6c5aa058cfd).

[5] UCB. *O impacto das tecnologias e inovações na eficiência da prestação de serviços pelas serventias extrajudiciais no Brasil*. Disponível em: [https://bdtd.ucb.br:8443/jspui/handle/tede/3552](https://bdtd.ucb.br:8443/jspui/handle/tede/3552).

## 2. PLANEJAMENTO PARA DESENVOLVIMENTO DO PROJETO

### 2.1. Plano de trabalho com cronograma das atividades

O desenvolvimento do SisMan-DP será dividido em fases, seguindo uma abordagem ágil, que permite adaptações e entregas incrementais. O cronograma abaixo apresenta as principais atividades e suas respectivas durações estimadas:

| Fase | Atividade | Duração Estimada |
| :--- | :-------- | :--------------- |
| **Fase 1: Análise e Design (2 semanas)** |
| | Levantamento detalhado de requisitos com stakeholders (Coordenador, Equipe de Manutenção, Secretarias) | 1 semana |
| | Modelagem de dados (ERD) e arquitetura do sistema (backend Java, frontend web/mobile) | 1 semana |
| **Fase 2: Desenvolvimento do Backend (4 semanas)** |
| | Configuração do ambiente de desenvolvimento (Java, Spring Boot, Banco de Dados) | 0.5 semana |
| | Implementação das APIs REST para gestão de OS, usuários, materiais e logística | 2 semanas |
| | Desenvolvimento do módulo de assinatura digital do Defensor | 1.5 semana |
| **Fase 3: Desenvolvimento do Frontend (Web e Mobile) (4 semanas)** |
| | Design da interface do usuário (UI/UX) para web (engenharia/gestão) e mobile (equipe de manutenção) | 1 semana |
| | Implementação do frontend web (React/Angular/Vue.js) | 2 semanas |
| | Implementação do frontend mobile (React Native/Flutter) | 1 semana |
| **Fase 4: Integração e Testes (2 semanas)** |
| | Integração entre backend e frontends | 1 semana |
| | Testes unitários, de integração e de sistema | 1 semana |
| **Fase 5: Implantação e Treinamento (1 semana)** |
| | Preparação do ambiente de produção e implantação inicial | 0.5 semana |
| | Treinamento dos usuários-chave (equipe de manutenção, coordenadores) | 0.5 semana |
| **Fase 6: Otimização e Análise de Dados (2 semanas)** |
| | Desenvolvimento de scripts Python para análise de dados e geração de relatórios | 1 semana |
| | Criação de dashboards no Google Looker Studio | 1 semana |

### 2.2. Metodologia

A metodologia a ser empregada no desenvolvimento do SisMan-DP será híbrida, combinando elementos do **Scrum** para a gestão do projeto e do **Domain-Driven Design (DDD)** para a arquitetura de software. Essa abordagem permite flexibilidade para lidar com mudanças de requisitos e garante que o sistema reflita de forma precisa o domínio de negócio da manutenção predial na Defensoria Pública.

*   **Scrum:** Serão realizadas reuniões diárias (Daily Scrums) para acompanhamento do progresso, planejamento de Sprints (ciclos de desenvolvimento de 1 a 2 semanas) e revisões periódicas (Sprint Reviews) com os stakeholders para feedback e validação das entregas. Isso garante a adaptação contínua e a entrega de valor de forma incremental.
*   **Domain-Driven Design (DDD):** A arquitetura do sistema será orientada pelo domínio de negócio, com a identificação de contextos delimitados (Bounded Contexts) como "Gestão de Ordens de Serviço", "Gestão de Materiais" e "Logística de Veículos". Isso promove a modularidade, a manutenibilidade e a escalabilidade do sistema, facilitando futuras expansões e integrações.
*   **Desenvolvimento Orientado a Testes (TDD):** A escrita de testes automatizados antes da implementação do código garantirá a qualidade do software, a detecção precoce de falhas e a facilidade de refatoração.
*   **Controle de Versão com Git e GitHub:** Todo o código-fonte será versionado no GitHub, permitindo o trabalho colaborativo, o rastreamento de alterações e a integração contínua.

### 2.3. Avaliação dos resultados alcançados

A avaliação dos resultados do SisMan-DP será contínua e baseada em métricas claras, alinhadas aos objetivos do projeto. Os principais indicadores de sucesso incluem:

*   **Redução do Tempo de Resolução de OS:** Medição do tempo médio desde a abertura até o encerramento de uma ordem de serviço, buscando uma redução significativa em comparação com o processo manual.
*   **Diminuição da Burocracia e Uso de Papel:** Quantificação da redução no volume de documentos impressos e assinaturas físicas, com o objetivo de digitalizar 100% das OS.
*   **Otimização da Logística:** Acompanhamento do tempo de espera por veículos e materiais, visando a redução de atrasos e a melhoria da disponibilidade de recursos.
*   **Satisfação dos Usuários:** Pesquisas de satisfação com a equipe de manutenção, coordenadores e secretarias para avaliar a usabilidade do sistema e a percepção de melhoria nos processos.
*   **Transparência e Acurácia dos Dados:** Avaliação da qualidade dos dados registrados no sistema e da capacidade de gerar relatórios precisos para auditoria e prestação de contas.
*   **Economia de Custos:** Análise da redução de custos operacionais decorrentes da otimização de processos, como menor gasto com papel, impressão e horas extras devido a atrasos.

---

## 3. ENCERRAMENTO DO PROJETO

### 3.1. Evidências das atividades realizadas

Para demonstrar a aplicabilidade e o potencial do SisMan-DP, serão apresentadas diversas evidências, incluindo protótipos, trechos de código e um guia para a criação de um portfólio no GitHub e dashboards no Google Looker Studio.

#### 3.1.1. Protótipos de Telas (Wireframes/Mockups)

Serão desenvolvidos wireframes e mockups das principais telas do sistema, como:

*   **Tela de Abertura de OS (Mobile):** Para a equipe de manutenção registrar novas solicitações, anexar fotos e descrever o problema.
*   **Tela de Acompanhamento de OS (Web):** Para a gestão visualizar o status das ordens, atribuir técnicos e priorizar tarefas.
*   **Tela de Assinatura Digital (Web):** Interface simplificada para o defensor público aprovar e assinar digitalmente as OS.
*   **Tela de Gestão de Materiais (Web):** Para controle de estoque, requisição e baixa de itens.

#### 3.1.2. Trechos de Código (Java e Python)

Serão apresentados exemplos de código-fonte que ilustram a implementação de funcionalidades-chave do SisMan-DP. Estes trechos servirão como base para o desenvolvimento real e como evidência das habilidades de programação.

##### Exemplo de Código Java (Spring Boot - Backend)

```java
// Exemplo de Controller para Gerenciamento de Ordem de Serviço
@RestController
@RequestMapping("/api/os")
public class OrdemServicoController {

    @Autowired
    private OrdemServicoService ordemServicoService;

    @GetMapping
    public ResponseEntity<List<OrdemServico>> getAllOrdensServico() {
        List<OrdemServico> ordens = ordemServicoService.findAll();
        return ResponseEntity.ok(ordens);
    }

    @PostMapping
    public ResponseEntity<OrdemServico> createOrdemServico(@RequestBody OrdemServico ordemServico) {
        OrdemServico newOrdem = ordemServicoService.save(ordemServico);
        return ResponseEntity.status(HttpStatus.CREATED).body(newOrdem);
    }

    @PutMapping("/{id}/assinar")
    public ResponseEntity<OrdemServico> assinarOrdemServico(@PathVariable Long id, @RequestBody AssinaturaDigitalDTO assinaturaDTO) {
        OrdemServico ordemAssinada = ordemServicoService.assinar(id, assinaturaDTO);
        return ResponseEntity.ok(ordemAssinada);
    }
}

// Exemplo simplificado de Entidade OrdemServico
@Entity
public class OrdemServico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;
    private String status;
    private String local;
    private Date dataAbertura;
    private Date dataFechamento;
    private String assinaturaDefensor;
    // Getters e Setters
}
```

##### Exemplo de Código Python (Análise de Dados/Logística)

```python
# Exemplo de script Python para análise de dados de OS
import pandas as pd

def analisar_ordens_servico(caminho_arquivo_csv):
    df = pd.read_csv(caminho_arquivo_csv)

    # Convertendo colunas de data
    df['dataAbertura'] = pd.to_datetime(df['dataAbertura'])
    df['dataFechamento'] = pd.to_datetime(df['dataFechamento'])

    # Calculando tempo de resolução
    df['tempoResolucao'] = (df['dataFechamento'] - df['dataAbertura']).dt.days

    print("\nEstatísticas do Tempo de Resolução (dias):")
    print(df['tempoResolucao'].describe())

    print("\nContagem de OS por Status:")
    print(df['status'].value_counts())

    print("\nTop 5 Locais com mais OS:")
    print(df['local'].value_counts().head(5))

    return df

# Exemplo de uso:
# df_os = analisar_ordens_servico('dados_ordens_servico.csv')
# print(df_os.head())
```

#### 3.1.3. Guia para Portfólio no GitHub

Para transformar este trabalho em um portfólio robusto, o estudante deverá:

1.  **Criar um Repositório no GitHub:** Nomear o repositório como `sisman-dp-estacio-ads`.
2.  **Estrutura de Pastas:** Organizar o repositório com pastas claras, como `docs` (para o trabalho acadêmico e wireframes), `backend-java` (para o código Java), `data-analysis-python` (para os scripts Python) e `frontend-web` / `frontend-mobile` (para protótipos ou código frontend).
3.  **README.md Detalhado:** Criar um arquivo `README.md` na raiz do repositório explicando o projeto, os problemas que ele resolve, as tecnologias utilizadas, como rodar o código (se aplicável) e os resultados esperados. Incluir links para os dashboards do Google Looker Studio.
4.  **Commits Significativos:** Realizar commits frequentes e com mensagens claras, demonstrando o processo de desenvolvimento.

#### 3.1.4. Guia para Dashboards no Google Looker Studio (Antigo Google Data Studio)

Para criar evidências visuais e demonstrar a capacidade de análise de dados, o estudante pode desenvolver dashboards interativos no Google Looker Studio, utilizando dados simulados ou anonimizados de ordens de serviço.

1.  **Preparação dos Dados:** Exportar os dados de OS (simulados) para um arquivo CSV ou Google Sheets, contendo campos como `id_os`, `descricao`, `status`, `local`, `data_abertura`, `data_fechamento`, `tipo_servico`, `custo_material`, `custo_mao_de_obra`.
2.  **Conexão com o Looker Studio:** Abrir o Google Looker Studio, criar um novo relatório e conectar a fonte de dados (Google Sheets ou upload de CSV).
3.  **Criação de Gráficos e Tabelas:** Desenvolver gráficos que visualizem:
    *   **Status das OS:** Gráfico de pizza ou barras mostrando a proporção de OS abertas, em andamento e concluídas.
    *   **Tempo Médio de Resolução:** Gráfico de linha ou barras para acompanhar a evolução do tempo médio de resolução das OS ao longo do tempo.
    *   **OS por Local/Setor:** Gráfico de barras para identificar os locais com maior demanda de manutenção.
    *   **Custos por Tipo de Serviço:** Gráfico de barras para analisar os custos associados a diferentes tipos de manutenção.
    *   **Tabela de OS Recentes:** Uma tabela detalhada com as últimas ordens de serviço, permitindo filtros e ordenação.
4.  **Compartilhamento:** Compartilhar o dashboard publicamente (ou com permissão de visualização) e incluir o link no `README.md` do GitHub e no trabalho acadêmico como evidência.

---

## Referências

[1] Jusbrasil. *Tecnologia no setor público: benefícios, desafios e tendências*. Disponível em: [https://www.jusbrasil.com.br/artigos/tecnologia-no-setor-publico-beneficios-desafios-e-tendencias/1265088901](https://www.jusbrasil.com.br/artigos/tecnologia-no-setor-publico-beneficios-desafios-e-tendencias/1265088901).

[2] ENAP. *Uso de tecnologias de informação e comunicação na gestão pública*. Disponível em: [https://bibliotecadigital.enap.gov.br/bitstream/1/1613/1/Uso%20de%20tecnologias%20de%20informa%C3%A7%C3%A3o%20e%20comunica%C3%A7%C3%A3o%20na%20gest%C3%A3o%20p%C3%BAblica%20exemplos%20no%20governo%20federal.pdf](https://bibliotecadigital.enap.gov.br/bitstream/1/1613/1/Uso%20de%20tecnologias%20de%20informa%C3%A7%C3%A3o%20e%20comunica%C3%A7%C3%A3o%20na%20gest%C3%A3o%20p%C3%BAblica%20exemplos%20no%20governo%20federal.pdf).

[3] UFRN. *Gestão da manutenção predial no setor público a partir do estudo de caso do edifício da Escola de Ciências e Tecnologia/UFRN*. Disponível em: [https://repositorio.ufrn.br/bitstreams/eabc3cef-412a-4bf8-84df-1a3101750cbd/download](https://repositorio.ufrn.br/bitstreams/eabc3cef-412a-4bf8-84df-1a3101750cbd/download).

[4] UNESP. *Contratos e assinaturas digitais nas transações imobiliárias: uma análise da validade jurídica na era digital*. Disponível em: [https://repositorio.unesp.br/items/93c1d1bb-7126-4d52-a31c-6c5aa058cfd](https://repositorio.unesp.br/items/93c1d1bb-7126-4d52-a31c-6c5aa058cfd).

[5] UCB. *O impacto das tecnologias e inovações na eficiência da prestação de serviços pelas serventias extrajudiciais no Brasil*. Disponível em: [https://bdtd.ucb.br:8443/jspui/handle/tede/3552](https://bdtd.ucb.br:8443/jspui/handle/tede/3552).
