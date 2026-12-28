const formCliente = document.getElementById('formCliente');
const formPet = document.getElementById('formPet');

async function mostrar() {
  try {
    const [clientes, pets] = await Promise.all([api('/api/clientes'), api('/api/pets')]);
    const selDono = document.getElementById('pDono');
    selDono.innerHTML = '';
    clientes.forEach(c => selDono.add(new Option(c.nome, c.id)));
    const ulC = document.getElementById('listaClientes');
    ulC.innerHTML = '';
    clientes.forEach(c => { const li = document.createElement('li'); li.textContent = c.nome + ' - ' + c.telefone; ulC.appendChild(li); });
    const ulP = document.getElementById('listaPets');
    ulP.innerHTML = '';
    pets.forEach(p => {
      const li = document.createElement('li');
      li.textContent = p.nome + ' (' + p.porte.toLowerCase() + ') - dono: ' + p.dono.nome;
      ulP.appendChild(li);
    });
  } catch (e) {
    validarCampo(document.getElementById('cNome'), 'erroCNome', false, e.message);
  }
}

formCliente.addEventListener('submit', async e => {
  e.preventDefault();
  const nome = document.getElementById('cNome');
  const tel = document.getElementById('cTel');
  const okNome = validarCampo(nome, 'erroCNome', nomeValido(nome.value), 'Informe o nome (mínimo 2 letras).');
  const okTel = validarCampo(tel, 'erroCTel', telefoneValido(tel.value), 'Telefone inválido. Ex.: (13) 99999-0000');
  if (!okNome || !okTel) return;
  try {
    await enviar('/api/clientes', 'POST', { nome: nome.value, telefone: tel.value });
    formCliente.reset();
    mostrar();
  } catch (err) {
    validarCampo(nome, 'erroCNome', false, err.message);
  }
});

formPet.addEventListener('submit', async e => {
  e.preventDefault();
  const nome = document.getElementById('pNome');
  const dono = document.getElementById('pDono');
  const okNome = validarCampo(nome, 'erroPNome', nomeValido(nome.value), 'Informe o nome do pet.');
  const okDono = validarCampo(dono, 'erroPDono', dono.value !== '', 'Cadastre um cliente antes.');
  if (!okNome || !okDono) return;
  try {
    await enviar('/api/pets', 'POST', { nome: nome.value, porte: document.getElementById('pPorte').value, clienteId: Number(dono.value) });
    formPet.reset();
    mostrar();
  } catch (err) {
    validarCampo(nome, 'erroPNome', false, err.message);
  }
});

mostrar();
