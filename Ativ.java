let incrementarButton;
let incremento;

// Função que contém a lógica de inicialização movida para o onload
function carregarEstadoInicial() {
  // Acesso aos elementos DOM movido para dentro da função de carregamento
  incrementarButton = document.getElementById('incrementarButton');

  incremento =
    localStorage.getItem('incremento') == null
      ? { valor: 1 }
      : JSON.parse(localStorage.getItem('incremento'));

  let j = 1;
  while (j < incremento.valor) {
    let itensUl = document.getElementById('itensUl');
    itensUl.insertAdjacentHTML('beforeend', `<li>${j}</li>`);
    j++;
  }

  incrementarButton.onclick = (event) => {
    let itensUl = document.getElementById('itensUl');
    itensUl.insertAdjacentHTML('beforeend', `<li>${incremento.valor}</li>`);

    incremento.valor++;
    localStorage.setItem('incremento', JSON.stringify(incremento));
  };

  incrementarButton.onmouseover = (event) => {
    incrementarButton.style.backgroundColor = 'blue';
  };

  incrementarButton.onmouseout = (event) => {
    incrementarButton.style.backgroundColor = 'gray';
  };

  incrementarButton.addEventListener('dblclick', (event) => {
    console.log('Clicou no dblclick');
  });
}
window.onload = carregarEstadoInicial;
