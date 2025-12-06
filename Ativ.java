<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <title>Incrementador com Fork</title>
    <style>
        button { padding: 10px; margin: 5px; }
        #incrementarButton { background-color: gray; }
        #forkButton { background-color: orange; } /* Estilo para o novo botão */
    </style>
</head>
<body>
    <button id="incrementarButton">Incrementar</button>
    <!-- Botão adicionado para o Fork/Reset -->
    <button id="forkButton">Fazer Fork (Resetar)</button>

    <ul id="itensUl"></ul>

    <script>
        let incrementarButton;
        let forkButton; // Variável para o novo botão
        let incremento;

        // Função que contém a lógica de inicialização movida para o onload
        function carregarEstadoInicial() {
          // Acesso aos elementos DOM movido para dentro da função de carregamento
          incrementarButton = document.getElementById('incrementarButton');
          forkButton = document.getElementById('forkButton'); // Acessa o novo botão

          incremento =
            localStorage.getItem('incremento') == null
              ? { valor: 1 }
              : JSON.parse(localStorage.getItem('incremento'));

          // Função auxiliar para renderizar a lista inicial
          renderizarItens(); 

          // Event Listeners para o botão Incrementar
          incrementarButton.onclick = incrementar;
          incrementarButton.onmouseover = (event) => {
            incrementarButton.style.backgroundColor = 'blue';
          };
          incrementarButton.onmouseout = (event) => {
            incrementarButton.style.backgroundColor = 'gray';
          };
          incrementarButton.addEventListener('dblclick', (event) => {
            console.log('Clicou no dblclick');
          });

          // Event Listener para o novo botão Fork/Reset
          forkButton.onclick = resetarContador; 
        }

        // Função auxiliar para renderizar itens (melhor organização)
        function renderizarItens() {
          const itensUl = document.getElementById('itensUl');
          itensUl.innerHTML = ''; // Limpa antes de renderizar
          let j = 1;
          while (j < incremento.valor) {
            itensUl.insertAdjacentHTML('beforeend', `<li>${j}</li>`);
            j++;
          }
        }

        // Função de incrementar (extraída para melhor clareza)
        function incrementar() {
            let itensUl = document.getElementById('itensUl');
            itensUl.insertAdjacentHTML('beforeend', `<li>${incremento.valor}</li>`);
            incremento.valor++;
            localStorage.setItem('incremento', JSON.stringify(incremento));
        }

        // NOVO: Função para resetar o contador (a funcionalidade "fork")
        function resetarContador() {
            if (confirm("Deseja realmente fazer um fork? Isso reiniciará o contador para 1.")) {
                incremento.valor = 1; // Redefine o valor
                localStorage.setItem('incremento', JSON.stringify(incremento)); // Salva o novo estado
                renderizarItens(); // Atualiza a UI para mostrar a lista vazia
                console.log('Contador resetado para 1.');
            }
        }

        window.onload = carregarEstadoInicial;
    </script>
</body>
</html>
