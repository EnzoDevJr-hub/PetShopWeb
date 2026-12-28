const form = document.getElementById('formAgenda');
const selPet = document.getElementById('pet');
const selServico = document.getElementById('servico');
const campoData = document.getElementById('data');
const campoHora = document.getElementById('hora');
const msg = document.getElementById('mensagem');
let pets = [];

campoData.min = hoje();
campoData.value = hoje();

function avisar(texto, falha) {
  msg.textContent = texto;
  msg.classList.toggle('falha', falha);
  msg.hidden = false;
}

async function atualizarPreco() {
  const pet = pets.find(p => p.id === Number(selPet.value));
  const campo = document.getElementById('preco');
  if (!pet) { campo.textContent = '-'; return; }
  try {
    const valor = await api('/api/preco?servico=' + selServico.value + '&porte=' + pet.porte);
    campo.textContent = formatarReais(valor);
  } catch (e) {
    campo.textContent = '-';
    avisar(e.message, true);
  }
}

async function carregarPets() {
  try {
    pets = await api('/api/pets');
    pets.forEach(p => selPet.add(new Option(p.nome + ' (' + p.dono.nome + ')', p.id)));
    atualizarPreco();
  } catch (e) {
    avisar(e.message, true);
  }
}

selPet.addEventListener('change', atualizarPreco);
selServico.addEventListener('change', atualizarPreco);

form.addEventListener('submit', async e => {
  e.preventDefault();
  msg.hidden = true;
  const okPet = validarCampo(selPet, 'erroPet', selPet.value !== '', 'Cadastre um pet antes de agendar.');
  const okData = validarCampo(campoData, 'erroData', campoData.value >= hoje(), 'Escolha hoje ou uma data futura.');
  const okHora = validarCampo(campoHora, 'erroHora', horaValida(campoHora.value), 'Escolha um horário entre 08:00 e 18:00.');
  if (!okPet || !okData || !okHora) return;
  try {
    await enviar('/api/agendamentos', 'POST', {
      petId: Number(selPet.value), servico: selServico.value,
      dataHora: campoData.value + 'T' + campoHora.value });
    avisar('Agendamento realizado!', false);
  } catch (err) {
    avisar(err.message, true);
  }
});

carregarPets();
