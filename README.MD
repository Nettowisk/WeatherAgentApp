WeatherAgentApp – Previsão do Tempo

Aluno:Itamar da Silva Bonfim Netto  
Curso: Sistemas de Informação
Período: 6
Disciplina: Programação III  
Professor: Eduardo Henrique Marques Ferreira  
Instituição: UEMG – Unidade Passos

*Descrição*
Aplicativo Android em Java que consome a API REST de previsão do tempo fornecida pelo professor, seguindo fielmente o Capítulo 7 do livro "Android for Programmers" (Deitel).

*Funcionalidades implementadas*
- Entrada da cidade (Cidade,Estado,País)
- Botão FAB para consulta
- Requisição em AsyncTask (thread separada)
- APPID e days = 7 corretos
- Processamento completo do JSON
- Exibição com data, descrição, temperaturas em °C, umidade e ícone emoji
- Tratamento de erros completo

*Exemplo de URL da requisição*
http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/api/weather?city=Passos,MG,BR&days=7&APPID=AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6