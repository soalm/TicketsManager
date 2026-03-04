const API_URL = "http://localhost:8080/tickets";

document.addEventListener("DOMContentLoaded", loadTickets);

function formatDate(dateString) {
    const date = new Date(dateString);

    return date.toLocaleString("pt-BR", {
        day: "2-digit",
        month: "2-digit",
        year: "numeric",
        hour: "2-digit",
        minute: "2-digit"
    });
}

async function loadTickets() {
    try {
        const response = await fetch(API_URL);
        const tickets = await response.json();

        const list = document.getElementById("ticketList");
        list.innerHTML = "";

    tickets.forEach(ticket => {
        list.innerHTML += `
            <div class="ticket">
                <div class="ticket-header">
                    <strong>${ticket.title}</strong>
                    <span class="status ${ticket.status}">
                        ${ticket.status}
                    </span>
                </div>

                <p>${ticket.description}</p>
                <small>Criado em: ${formatDate(ticket.createdAt)}</small>

                <div class="actions">
                    <button class="btn secondary" onclick="updateStatus(${ticket.id}, 'IN_PROGRESS')">
                        In Progress
                    </button>
                    <button class="btn primary" onclick="updateStatus(${ticket.id}, 'CLOSED')">
                        Close
                    </button>
                    <button class="btn danger" onclick="deleteTicket(${ticket.id})">
                        Delete
                    </button>
                </div>
            </div>
        `;
    });

    } catch (error) {
        showMessage("Erro ao carregar tickets", true);
    }
}

async function createTicket() {
    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ title, description })
        });

        if (!response.ok) {
            const error = await response.json();
            showMessage(JSON.stringify(error), true);
            return;
        }

        showMessage("Ticket criado com sucesso!");
        loadTickets();

    } catch (error) {
        showMessage("Erro ao criar ticket", true);
    }
}

async function updateStatus(id, status) {
    try {
        const response = await fetch(`${API_URL}/${id}?status=${status}`, {
            method: "PUT"
        });

        if (!response.ok) {
            showMessage("Erro ao atualizar status", true);
            return;
        }

        showMessage("Status atualizado!");
        loadTickets();

    } catch (error) {
        showMessage("Erro ao atualizar", true);
    }
}

async function deleteTicket(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            showMessage("Erro ao deletar", true);
            return;
        }

        showMessage("Ticket removido!");
        loadTickets();

    } catch (error) {
        showMessage("Erro ao deletar", true);
    }
}

function showMessage(message, isError = false) {
    const toast = document.getElementById("toast");
    toast.className = isError ? "error" : "success";
    toast.innerText = message;
    toast.style.display = "block";

    setTimeout(() => {
        toast.style.display = "none";
    }, 3000);
}