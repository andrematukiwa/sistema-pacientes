function carregarPacientesMock() {
  const lista = document.getElementById("listaPacientes");
  lista.innerHTML = `
    <div class="card">
      <h3>Nome: André</h3>
      <p>Telefone: (41) 99999-9999</p>
      <p>Motivo: Consulta de rotina</p>
      <p>Última Alteração: 19/08/2025</p>
      <div class="card-buttons">
        <button class="btn-edit">Editar</button>
        <button class="btn-confirm">Confirmar Presença</button>
      </div>
    </div>
  `;
}
carregarPacientesMock();
