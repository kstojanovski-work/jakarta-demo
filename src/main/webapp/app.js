const title = document.getElementById("title");
const message = document.getElementById("message");
const stack = document.getElementById("stack");
const date = document.getElementById("date");
const guestbookEntries = document.getElementById("guestbookEntries");
const showcaseItems = document.getElementById("showcaseItems");
const readyShowcaseItems = document.getElementById("readyShowcaseItems");
const moduleTags = document.getElementById("moduleTags");
const reloadButton = document.getElementById("reloadButton");
const resetDemoButton = document.getElementById("resetDemoButton");
const h2JdbcUrl = document.getElementById("h2JdbcUrl");
const copyJdbcButton = document.getElementById("copyJdbcButton");
const jdbcCopyStatus = document.getElementById("jdbcCopyStatus");
const entryForm = document.getElementById("entryForm");
const authorInput = document.getElementById("authorInput");
const messageInput = document.getElementById("messageInput");
const submitButton = document.getElementById("submitButton");
const formStatus = document.getElementById("formStatus");
const entriesList = document.getElementById("entriesList");
const showcaseList = document.getElementById("showcaseList");
const resetShowcaseButton = document.getElementById("resetShowcaseButton");

function createElement(tagName, className, textContent) {
    const element = document.createElement(tagName);
    if (className) {
        element.className = className;
    }
    if (textContent !== undefined) {
        element.textContent = textContent;
    }
    return element;
}

function setListMessage(listElement, itemClassName, text) {
    const item = createElement("li", `${itemClassName} muted`, text);
    listElement.replaceChildren(item);
}

function setJdbcCopyStatus(text) {
    jdbcCopyStatus.textContent = text;
}

async function loadMessage() {
    reloadButton.disabled = true;
    reloadButton.textContent = "Loading...";

    try {
        const response = await fetch("api/dashboard");
        if (!response.ok) {
            throw new Error(`Request failed with status ${response.status}`);
        }

        const data = await response.json();
        title.textContent = data.title;
        message.textContent = data.message;
        stack.textContent = data.stack;
        date.textContent = data.date;
        h2JdbcUrl.textContent = data.h2JdbcUrl;
        guestbookEntries.textContent = data.guestbookEntries;
        showcaseItems.textContent = data.showcaseItems;
        readyShowcaseItems.textContent = data.readyShowcaseItems;
        const tags = data.modules.map((moduleName) => createElement("span", "module-pill", moduleName));
        moduleTags.replaceChildren(...tags);
    } catch (error) {
        title.textContent = "Connection error";
        message.textContent = "The frontend could not read the backend response.";
        stack.textContent = error.message;
        date.textContent = "Unavailable";
        h2JdbcUrl.textContent = "Unavailable";
        setJdbcCopyStatus("Copy this into the H2 console");
        guestbookEntries.textContent = "Unavailable";
        showcaseItems.textContent = "Unavailable";
        readyShowcaseItems.textContent = "Unavailable";
        moduleTags.replaceChildren();
    } finally {
        reloadButton.disabled = false;
        reloadButton.textContent = "Reload dashboard";
    }
}

function renderEntries(entries) {
    if (entries.length === 0) {
        setListMessage(entriesList, "entry-card", "No entries saved yet.");
        return;
    }

    const items = entries.map((entry) => {
        const item = createElement("li", "entry-card");
        const header = createElement("header");
        const meta = createElement("div", "entry-meta");
        const author = createElement("strong", "", entry.author);
        const createdAt = createElement("span", "", new Date(entry.createdAt).toLocaleString());
        const deleteButton = createElement("button", "icon-button");
        const icon = createElement("span", "", "x");
        const messageText = createElement("p", "", entry.message);

        deleteButton.type = "button";
        deleteButton.dataset.entryId = entry.id;
        deleteButton.setAttribute("aria-label", "Delete entry");
        deleteButton.title = "Delete entry";
        icon.setAttribute("aria-hidden", "true");

        meta.append(author, createdAt);
        deleteButton.append(icon);
        header.append(meta, deleteButton);
        item.append(header, messageText);
        return item;
    });

    entriesList.replaceChildren(...items);
}

function renderShowcase(items) {
    if (items.length === 0) {
        setListMessage(showcaseList, "showcase-card", "No showcase items available.");
        return;
    }

    const cards = items.map((item) => {
        const card = createElement("li", "showcase-card");
        const head = createElement("div", "showcase-head");
        const moduleName = createElement("span", "module-pill", item.moduleName);
        const status = createElement("span", `status-badge status-${item.status.toLowerCase()}`,
                item.status.replace("_", " "));
        const title = createElement("h3", "", item.title);
        const summary = createElement("p", "", item.summary);
        const advanceButton = createElement("button", "advance-button",
                item.status === "READY" ? "Ready" : "Advance stage");

        advanceButton.type = "button";
        advanceButton.dataset.showcaseId = item.id;
        advanceButton.disabled = item.status === "READY";

        head.append(moduleName, status);
        card.append(head, title, summary, advanceButton);
        return card;
    });

    showcaseList.replaceChildren(...cards);
}

async function loadEntries() {
    try {
        const response = await fetch("api/entries");
        if (!response.ok) {
            throw new Error(`Request failed with status ${response.status}`);
        }

        const entries = await response.json();
        renderEntries(entries);
    } catch (error) {
        setListMessage(entriesList, "entry-card", error.message);
    }
}

async function loadShowcase() {
    try {
        const response = await fetch("api/showcase");
        if (!response.ok) {
            throw new Error(`Request failed with status ${response.status}`);
        }

        const items = await response.json();
        renderShowcase(items);
    } catch (error) {
        setListMessage(showcaseList, "showcase-card", error.message);
    }
}

async function resetDemo() {
    formStatus.textContent = "";
    resetDemoButton.disabled = true;
    resetDemoButton.textContent = "Resetting...";

    try {
        const response = await fetch("api/demo/reset", {
            method: "POST"
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || `Request failed with status ${response.status}`);
        }

        formStatus.textContent = "Demo reset to the initial state.";
        await Promise.all([loadMessage(), loadEntries(), loadShowcase()]);
    } catch (error) {
        formStatus.textContent = error.message;
    } finally {
        resetDemoButton.disabled = false;
        resetDemoButton.textContent = "Reset demo";
    }
}

async function saveEntry(event) {
    event.preventDefault();
    submitButton.disabled = true;
    submitButton.textContent = "Saving...";
    formStatus.textContent = "";

    try {
        const response = await fetch("api/entries", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                author: authorInput.value,
                message: messageInput.value
            })
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || `Request failed with status ${response.status}`);
        }

        entryForm.reset();
        formStatus.textContent = "Entry saved successfully.";
        await Promise.all([loadMessage(), loadEntries(), loadShowcase()]);
    } catch (error) {
        formStatus.textContent = error.message;
    } finally {
        submitButton.disabled = false;
        submitButton.textContent = "Save entry";
    }
}

async function deleteEntry(id) {
    formStatus.textContent = "";

    try {
        const response = await fetch(`api/entries/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || `Request failed with status ${response.status}`);
        }

        formStatus.textContent = "Entry deleted successfully.";
        await Promise.all([loadMessage(), loadEntries(), loadShowcase()]);
    } catch (error) {
        formStatus.textContent = error.message;
    }
}

async function advanceShowcaseItem(id) {
    formStatus.textContent = "";

    try {
        const response = await fetch(`api/showcase/${id}/advance`, {
            method: "POST"
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || `Request failed with status ${response.status}`);
        }

        formStatus.textContent = "Showcase item advanced.";
        await Promise.all([loadMessage(), loadEntries(), loadShowcase()]);
    } catch (error) {
        formStatus.textContent = error.message;
    }
}

async function resetShowcaseBoard() {
    formStatus.textContent = "";
    resetShowcaseButton.disabled = true;
    resetShowcaseButton.textContent = "Resetting...";

    try {
        const response = await fetch("api/showcase/reset", {
            method: "POST"
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || `Request failed with status ${response.status}`);
        }

        formStatus.textContent = "Showcase board reset.";
        await Promise.all([loadMessage(), loadEntries(), loadShowcase()]);
    } catch (error) {
        formStatus.textContent = error.message;
    } finally {
        resetShowcaseButton.disabled = false;
        resetShowcaseButton.textContent = "Reset board";
    }
}

async function copyJdbcUrl() {
    const jdbcUrl = h2JdbcUrl.textContent;
    if (!jdbcUrl || jdbcUrl === "Loading..." || jdbcUrl === "Unavailable") {
        setJdbcCopyStatus("JDBC URL not ready yet");
        return;
    }

    try {
        await navigator.clipboard.writeText(jdbcUrl);
        setJdbcCopyStatus("Copied to clipboard");
    } catch (error) {
        setJdbcCopyStatus("Copy failed");
    }
}

reloadButton.addEventListener("click", loadMessage);
resetDemoButton.addEventListener("click", resetDemo);
copyJdbcButton.addEventListener("click", copyJdbcUrl);
entryForm.addEventListener("submit", saveEntry);
entriesList.addEventListener("click", (event) => {
    const deleteButton = event.target.closest("[data-entry-id]");
    if (!deleteButton) {
        return;
    }

    deleteEntry(deleteButton.dataset.entryId);
});
showcaseList.addEventListener("click", (event) => {
    const advanceButton = event.target.closest("[data-showcase-id]");
    if (!advanceButton || advanceButton.disabled) {
        return;
    }

    advanceShowcaseItem(advanceButton.dataset.showcaseId);
});
resetShowcaseButton.addEventListener("click", resetShowcaseBoard);

Promise.all([loadMessage(), loadEntries(), loadShowcase()]);
