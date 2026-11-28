# :office: Sistema de Imobiliária

Sistema desktop de uma **imobiliária**, feito como **trabalho final de
Programação Orientada a Objetos**. Permite cadastrar corretores, vendedores,
compradores e imóveis, manter um catálogo, agendar visitas, registrar propostas
e gerar relatórios por período.

Feito em **Java (Swing)** com arquitetura **MVC**, no NetBeans/Ant.

![executing](/executing.gif)

## :jigsaw: Arquitetura (MVC)

```
src/
  Model/        # entidades (Pessoa, Corretor, Vendedor, Comprador, Imovel,
                #  Proposta, Visita) + utilidades e persistência
  View/         # telas Swing (classes "Limite...")
  Controler/    # regras e orquestração (classes "Controle...")
  TestaImpl.java  # ponto de entrada (main)
```

A persistência é feita por **serialização Java**: cada lista de objetos é gravada
em um arquivo `.tmp` e lida de volta na inicialização.

## :hammer_and_wrench: Como compilar e rodar

É um projeto **NetBeans + Ant**. A forma mais simples:

1. Abra a pasta no **NetBeans** (8.2 ou mais novo) como projeto.
2. Clique em **Run** (a classe principal é `TestaImpl`).

Pela linha de comando (sem NetBeans):

```sh
# compilar
mkdir -p build/classes
javac -d build/classes $(find src -name "*.java")

# rodar (precisa da pasta de imagens no classpath)
java -cp build/classes:src TestaImpl
```

> Requer **JDK 8+**. O projeto tem como alvo o Java 8.

## :shield: Segurança

A leitura dos arquivos `.tmp` usa um **`SafeObjectInputStream`** que só permite
desserializar classes de pacotes conhecidos (`Model`, `java.util`, `java.lang`,
`java.time`). Isso mitiga a **desserialização de dados não confiáveis
(CWE-502)** — se um `.tmp` for adulterado com um objeto de outra classe, a
leitura é rejeitada em vez de instanciá-lo.

## :open_file_folder: Observações

- Os arquivos `.tmp` (dados), a pasta `build/` e o `dist/` são gerados pela
  aplicação/compilação e **não são versionados** (veja o `.gitignore`).
- Os cadastros de exemplo (nomes e e-mails em `ControlePrincipal`/`TestaImpl`)
  são **fictícios**, só para demonstração.
