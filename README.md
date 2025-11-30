# ATVV - Automanager Microserviços

Este repositório contém dois micro-serviços Spring Boot de exemplo para a atividade:

- `sistema` (porta 8080): fornece dados (clientes, funcionários, produtos/serviços, veículos, vendas) e autenticação JWT.
- `api` (porta 8081): gateway simples que faz login em `sistema` e repassa dados (proxies para clientes, funcionários, produtos, veículos e vendas).

Observações importantes:
- O projeto foi desenvolvido com Java 17 e Spring Boot 2.7.0.
- Os jars executáveis foram gerados em `sistema/target/sistema-0.0.1-SNAPSHOT.jar` e `api/target/api-0.0.1-SNAPSHOT.jar`.

Instruções rápidas(Windows PowerShell):

1) Verificar Java 17 instalado:
```powershell
java -version
```

2) Rodar os serviços (dois terminais):
```powershell
# Terminal 1 - sistema (porta 8080)
cd C:\caminho\para\repositorio\sistema\target
java -jar sistema-0.0.1-SNAPSHOT.jar

# Terminal 2 - api (porta 8081)
cd C:\caminho\para\repositorio\api\target
java -jar api-0.0.1-SNAPSHOT.jar
```

3) Testes (após ambos iniciados):
```powershell
# Obter token direto no sistema
$body = @{ username='admin'; password='password' } | ConvertTo-Json
Invoke-RestMethod -Uri http://localhost:8080/auth/login -Method POST -Body $body -ContentType 'application/json'

# Chamar gateway (api) que já autentica automaticamente
Invoke-RestMethod -Uri 'http://localhost:8081/api-clientes?empresa=Toyota-SP' -Method GET
Invoke-RestMethod -Uri "http://localhost:8081/api-vendas?empresa=Toyota-SP&inicio=2025-11-01&fim=2025-11-30" -Method GET
```

