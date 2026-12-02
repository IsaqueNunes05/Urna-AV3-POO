# Urna Eletronica Simulada - AV3 POO

Simulador de Urna Eletronica desenvolvido em Java Swing com arquitetura MVC e persistencia NoSQL via Firebase Firestore.

## Como Executar
1. Abra o arquivo `pom.xml` no IntelliJ IDEA selecionando **Open as Project**.
2. Aguarde o Maven baixar as dependencias do Firebase Admin SDK.
3. (Opcional) Coloque o arquivo `credenciais-firebase.json` gerado no console do Firebase na raiz do projeto. Caso o arquivo nao esteja presente, o sistema operara automaticamente em modo local.
4. Execute a classe `br.edu.unijorge.urna.AplicacaoUrna`.
5. Digite a senha `99999` e pressione **CONFIRMA** para exibir a zeresima e iniciar a votacao. Digite `99999` novamente e pressione **CONFIRMA** para encerrar e exibir o relatorio final.
