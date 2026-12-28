// Comunicação com o back-end Spring (API REST em /api).
async function api(url, opcoes) {
  let resposta;
  try {
    resposta = await fetch(url, opcoes);
  } catch (e) {
    throw new Error('Servidor indisponível');
  }
  if (resposta.status === 204) return null;
  const corpo = await resposta.json().catch(() => ({}));
  if (!resposta.ok) throw new Error(corpo.erro || 'Erro inesperado (' + resposta.status + ')');
  return corpo;
}

function enviar(url, metodo, dados) {
  return api(url, {
    method: metodo,
    headers: { 'Content-Type': 'application/json' },
    body: dados ? JSON.stringify(dados) : undefined
  });
}

const NOMES_SERVICO = { BANHO: 'Banho', TOSA: 'Tosa', CONSULTA: 'Consulta' };

function formatarReais(valor) {
  return valor.toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' });
}

function hoje() {
  const d = new Date();
  return new Date(d.getTime() - d.getTimezoneOffset() * 60000).toISOString().slice(0, 10);
}
