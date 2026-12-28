const campoDia = document.getElementById('dia');
campoDia.value = hoje();

function celula(linha, texto) {
  const td = document.createElement('td');
  td.textContent = texto;
  linha.appendChild(td);
}

async function mostrarAgenda() {
  const corpo = document.getElementById('lista');
  const vazio = document.getElementById('vazio');
  let dia;
  try {
    dia = await api('/api/agendamentos?dia=' + campoDia.value);
  } catch (e) {
    corpo.innerHTML = '';
    vazio.textContent = e.message;
    vazio.hidden = false;
    return;
  }
  corpo.innerHTML = '';
  vazio.textContent = 'Nenhum agendamento neste dia.';
  vazio.hidden = dia.length > 0;
  dia.forEach(a => {
    const tr = document.createElement('tr');
    celula(tr, a.dataHora.slice(11, 16));
    celula(tr, a.pet.nome);
    celula(tr, a.pet.dono.nome);
    celula(tr, NOMES_SERVICO[a.tipo]);
    celula(tr, formatarReais(a.valor));
    const td = document.createElement('td');
    const botao = document.createElement('button');
    botao.textContent = 'Cancelar';
    botao.className = 'perigo';
    botao.addEventListener('click', async () => {
      if (!confirm('Cancelar este agendamento?')) return;
      try { await api('/api/agendamentos/' + a.id, { method: 'DELETE' }); } catch (e) { alert(e.message); }
      mostrarAgenda();
    });
    td.appendChild(botao);
    tr.appendChild(td);
    corpo.appendChild(tr);
  });
}

campoDia.addEventListener('change', mostrarAgenda);
mostrarAgenda();
