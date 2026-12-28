const REGEX_TELEFONE = /^\(?\d{2}\)?\s?9?\d{4}-?\d{4}$/;

function nomeValido(texto) { return texto.trim().length >= 2; }
function telefoneValido(texto) { return REGEX_TELEFONE.test(texto.trim()); }
function horaValida(texto) { return texto !== '' && texto >= '08:00' && texto <= '18:00'; }

// Mostra ou limpa a mensagem de erro de um campo. Devolve true se estiver válido.
function validarCampo(campo, erroId, ok, mensagem) {
  document.getElementById(erroId).textContent = ok ? '' : mensagem;
  campo.classList.toggle('invalido', !ok);
  return ok;
}
