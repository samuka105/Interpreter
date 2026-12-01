# Padrão Interpreter

Cálculo da conta das mesas de um restaurante. Cada restaurante cobra de um jeito: um bar cobra só o
que foi consumido, outro cobra 10% de serviço, uma churrascaria cobra couvert por pessoa. Em vez de
escrever um método para cada regra, a regra é um texto, como `"pessoas * 12 + consumo * 1.1"`, que o
dono pode trocar a qualquer momento com `setFormula`.

Para calcular a conta, o `Restaurante` troca `pessoas` e `consumo` pelos valores da mesa e passa a
expressão para o interpretador. 

Calcula o couvert, soma o
consumo, aplica o serviço e divide pelo número de pessoas.

## Conteúdo do repositório

- Código-fonte (`Restaurante`, `Mesa` e as classes do interpretador)
- Casos de teste JUnit (`InterpretadorExpressaoTest`, `RestauranteTest` e `MesaTest`)
- Diagrama UML (`diagrama_interpreter.drawio`)
