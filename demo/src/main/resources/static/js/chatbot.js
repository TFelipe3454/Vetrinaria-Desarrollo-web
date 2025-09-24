const respuestas = {
  "tos": "Podría tratarse de una infección respiratoria.",
  "fiebre": "La fiebre puede ser síntoma de infección o inflamación.",
  "vomito": "El vómito puede estar relacionado con problemas digestivos o intoxicación.",
  "diarrea": "La diarrea suele estar asociada a infecciones, parásitos o intolerancias.",
  "letargo": "El letargo puede indicar fiebre, dolor o enfermedad general."
};

function sendMessage() {
  const input = document.getElementById("user-input");
  const log = document.getElementById("chat-log");
  const userText = input.value.toLowerCase().trim();

  if (userText === "") return;

  log.innerHTML += `<p><strong>Tú:</strong> ${userText}</p>`;

  let respuesta = "Lo siento, no tengo información suficiente. Te recomiendo consultar con un veterinario.";
  for (let sintoma in respuestas) {
    if (userText.includes(sintoma)) {
      respuesta = respuestas[sintoma] + " Te recomiendo llevar a tu mascota al veterinario.";
      break;
    }
  }

  log.innerHTML += `<p><strong>Bot:</strong> ${respuesta}</p>`;
  input.value = "";
  log.scrollTop = log.scrollHeight;
}

// Evento click en botón
document.getElementById("send-btn").addEventListener("click", sendMessage);

// Evento enter en input
document.getElementById("user-input").addEventListener("keypress", function(e) {
  if (e.key === "Enter") sendMessage();
});
