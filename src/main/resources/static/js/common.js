// =========================================
// Backend API Configuration
// =========================================

const API_BASE_URL = "/api/v1/hall-bookings";
const AUTH_API_URL = "/api/v1/auth";
const VENUES_API_URL = "/api/v1/venues";

//const API_BASE_URL = "http://localhost:8080/api/v1/hall-bookings";
//const AUTH_API_URL = "http://localhost:8080/api/v1/auth";
//const VENUES_API_URL = "http://localhost:8080/api/v1/venues";
// =========================================
// Indian Marriage Hall Catalog (Used across User Pages)
// =========================================
const MARRIAGE_HALLS = [
    {
        id: "royal-palace",
        hallName: "Royal Palace Hall",
        city: "Bengaluru",
        address: "MG Road, Indiranagar, Bengaluru",
        hallCapacity: 500,
        rentAmount: 85000.00,
        rating: 4.8,
        timeSlots: "Full Day (6:00 AM - 11:00 PM)",
        image: "https://images.unsplash.com/photo-1519167758481-83f550bb49b3?auto=format&fit=crop&w=900&q=80",
        description: "Grand heritage banquet hall designed for traditional South & North Indian weddings with a royal chandelier stage and spacious dining hall.",
        features: [
            "Traditional Mandap & Muhurtham Stage",
            "Centralized AC Banquet & Dining Hall",
            "Separate Veg & Jain Kitchen Area",
            "4 Luxury AC Bridal & Groom Suites",
            "Valet Parking for 150+ Cars",
            "100% DG Power Backup & Sound System",
            "In-house Flower & Lighting Decor Support"
        ]
    },
    {
        id: "sri-venkateshwara",
        hallName: "Sri Venkateshwara Kalyana Mantapa",
        city: "Mangaluru",
        address: "Bejai Main Road, Mangaluru",
        hallCapacity: 650,
        rentAmount: 65000.00,
        rating: 4.7,
        timeSlots: "Full Day (5:30 AM - 10:30 PM)",
        image: "https://images.unsplash.com/photo-1511795409834-ef04bbd61622?auto=format&fit=crop&w=900&q=80",
        description: "Auspicious traditional Kalyana Mantapa featuring Vastu-compliant Mandapam, dedicated banana-leaf dining hall, and ample guest rooms.",
        features: [
            "Vastu-Compliant Muhurtham Mandapam",
            "Dedicated Banana-Leaf Dining Hall (300/batch)",
            "6 Guest Rooms + Bridal Changing Suite",
            "Nadaswaram & Live Music Stage Setup",
            "Pure Veg Traditional Catering Kitchen",
            "Covered Parking for 120 Vehicles",
            "24/7 Power Backup & CCTV Security"
        ]
    },
    {
        id: "grand-lotus",
        hallName: "Grand Lotus Convention Centre",
        city: "Mysuru",
        address: "Ring Road, Vijayanagar, Mysuru",
        hallCapacity: 1000,
        rentAmount: 120000.00,
        rating: 4.9,
        timeSlots: "Full Day + Sangeet Night (7:00 AM - 11:30 PM)",
        image: "https://images.unsplash.com/photo-1464366400600-7168b8af9bc3?auto=format&fit=crop&w=900&q=80",
        description: "Luxury mega convention hall ideal for grand Indian weddings, receptions, Sangeet nights, and Haldi lawn celebrations.",
        features: [
            "Open Lawn for Haldi, Mehendi & Baraat",
            "Grand AC Reception Hall (1000 Guests)",
            "DJ, Stage Lighting & LED Wall Ready",
            "8 AC Family Suites with Attached Bath",
            "Multi-Cuisine & Regional Catering Support",
            "Valet Parking for 300+ Cars & Buses",
            "Wheelchair Accessible & Elevator Facility"
        ]
    },
    {
        id: "shree-sai-heritage",
        hallName: "Shree Sai Heritage Banquet",
        city: "Hubballi",
        address: "Vidyanagar Main Road, Hubballi",
        hallCapacity: 350,
        rentAmount: 45000.00,
        rating: 4.5,
        timeSlots: "Full Day (6:00 AM - 10:00 PM)",
        image: "https://images.unsplash.com/photo-1505236858219-8359eb29e329?auto=format&fit=crop&w=900&q=80",
        description: "Elegant budget-friendly wedding venue tailored for intimate ceremonies, engagements, and family receptions.",
        features: [
            "Decorated Wedding & Engagement Stage",
            "Fully Air-Conditioned Main Hall",
            "2 AC Bridal & Groom Rooms",
            "Hygienic Kitchen & Buffet Counters",
            "Parking for 80 Vehicles",
            "Backup Generator & PA Audio System"
        ]
    },
    {
        id: "emerald-gardens",
        hallName: "Emerald Gardens & Mandap",
        city: "Belagavi",
        address: "Tilakwadi, Belagavi",
        hallCapacity: 800,
        rentAmount: 95000.00,
        rating: 4.8,
        timeSlots: "Full Day (6:00 AM - 11:00 PM)",
        image: "https://images.unsplash.com/photo-1520854221256-17451cc331bf?auto=format&fit=crop&w=900&q=80",
        description: "Lush landscaped wedding lawn paired with a pillarless AC banquet hall, perfect for royal Baraat processions and evening receptions.",
        features: [
            "Grand Baraat Entryway & Outdoor Lawn",
            "Pillarless AC Banquet Hall",
            "Dedicated Phera & Havan Ventilation Setup",
            "6 Luxury AC Rooms for Family Stay",
            "Dedicated Catering & Live Chaat Counters",
            "Valet Parking for 200+ Vehicles",
            "24/7 Power Backup & Security Staff"
        ]
    }
];

// =========================================
// Theme Switcher (Default: Light / White)
// =========================================
function initTheme() {
    const savedTheme = localStorage.getItem("abhihall_theme") || "light";
    document.documentElement.setAttribute("data-theme", savedTheme);
    renderThemeToggleButton(savedTheme);
}

function renderThemeToggleButton(currentTheme) {
    let btn = document.getElementById("themeToggleCorner");
    if (!btn) {
        btn = document.createElement("button");
        btn.id = "themeToggleCorner";
        btn.className = "theme-toggle-corner";
        btn.title = "Switch Light / Dark Theme";
        btn.addEventListener("click", toggleTheme);
        document.body.appendChild(btn);
    }
    btn.innerHTML = currentTheme === "dark"
        ? '<i class="bi bi-sun-fill"></i>'
        : '<i class="bi bi-moon-stars-fill"></i>';
}

function toggleTheme() {
    const current = document.documentElement.getAttribute("data-theme") || "light";
    const next = current === "dark" ? "light" : "dark";
    document.documentElement.setAttribute("data-theme", next);
    localStorage.setItem("abhihall_theme", next);
    renderThemeToggleButton(next);
}

// =========================================
// Simple Role-Based Session Helpers
// =========================================
function getSessionUser() {
    const raw = localStorage.getItem("abhihall_user");
    return raw ? JSON.parse(raw) : null;
}

function setSessionUser(userObj) {
    localStorage.setItem("abhihall_user", JSON.stringify(userObj));
}

function logoutUser() {
    localStorage.removeItem("abhihall_user");
    window.location.href = "index.html";
}

function renderAuthNavSlot() {
    const slot = document.getElementById("navAuthSlot");
    if (!slot) return;

    const user = getSessionUser();
    if (!user) {
        slot.innerHTML = `<a href="login.html" class="btn btn-brand btn-sm px-3"><i class="bi bi-person-circle me-1"></i>Login / Admin</a>`;
    } else if (user.role === "ADMIN") {
        slot.innerHTML = `
            <a href="admin.html" class="btn btn-outline-brand btn-sm me-2"><i class="bi bi-speedometer2 me-1"></i>Admin Panel</a>
            <button onclick="logoutUser()" class="btn btn-sm btn-secondary"><i class="bi bi-box-arrow-right me-1"></i>Logout</button>
        `;
    } else {
        slot.innerHTML = `
            <span class="me-2 small fw-semibold"><i class="bi bi-person-check-fill text-success me-1"></i>${escapeHtml(user.name)}</span>
            <button onclick="logoutUser()" class="btn btn-sm btn-outline-secondary">Logout</button>
        `;
    }
}

// =========================================
// Date, Currency & Validation Helpers
// =========================================
function getTomorrowDateISO() {
    const d = new Date();
    d.setDate(d.getDate() + 1);
    return d.toISOString().split("T")[0];
}

function isFutureDate(dateStr) {
    if (!dateStr) return false;
    const today = new Date();
    today.setHours(0, 0, 0, 0);
    const input = new Date(dateStr + "T00:00:00");
    return input > today;
}

function formatINR(amount) {
    return new Intl.NumberFormat("en-IN", {
        style: "currency",
        currency: "INR",
        maximumFractionDigits: 2
    }).format(Number(amount || 0));
}

function formatBookingId(id) {
    return "ABHIN" + String(id).padStart(3, "0");
}

function getStatusBadge(status) {
    const s = (status || "").toUpperCase();
    if (s === "CONFIRMED") return `<span class="badge badge-confirmed px-2 py-1">CONFIRMED</span>`;
    if (s === "PENDING") return `<span class="badge badge-pending px-2 py-1">PENDING</span>`;
    if (s === "CANCELLED") return `<span class="badge badge-cancelled px-2 py-1">CANCELLED</span>`;
    return `<span class="badge bg-secondary px-2 py-1">${escapeHtml(s)}</span>`;
}

function escapeHtml(str) {
    const div = document.createElement("div");
    div.textContent = String(str ?? "");
    return div.innerHTML;
}

// =========================================
// Toast Notification Helper
// =========================================
function showToast(message, type = "success") {
    let container = document.getElementById("toastContainer");
    if (!container) {
        container = document.createElement("div");
        container.id = "toastContainer";
        container.className = "toast-container position-fixed top-0 end-0 p-3";
        container.style.zIndex = "1100";
        document.body.appendChild(container);
    }

    const bgClass = type === "danger" ? "text-bg-danger"
                  : type === "warning" ? "text-bg-warning"
                  : "text-bg-success";

    const toastEl = document.createElement("div");
    toastEl.className = `toast align-items-center ${bgClass} border-0 mb-2`;
    toastEl.role = "alert";
    toastEl.innerHTML = `
        <div class="d-flex">
            <div class="toast-body fw-medium">${escapeHtml(message)}</div>
            <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast"></button>
        </div>
    `;
    container.appendChild(toastEl);

    const toast = new bootstrap.Toast(toastEl, { delay: 3500 });
    toast.show();
    toastEl.addEventListener("hidden.bs.toast", () => toastEl.remove());
}

// =========================================
// Venue Storage Sync (Admin <-> User Pages)
// =========================================
// Load Venues Live from MySQL (/api/v1/venues)
// =========================================
async function fetchVenuesFromBackend() {
    try {
        const res = await fetch(VENUES_API_URL);
        if (!res.ok) throw new Error("Failed to load venues");
        const data = await res.json();

        MARRIAGE_HALLS.length = 0;
        data.forEach(v => {
            MARRIAGE_HALLS.push({
                id: String(v.id),
                hallName: v.hallName,
                city: v.city,
                address: v.address,
                hallCapacity: v.hallCapacity,
                rentAmount: Number(v.rentAmount),
                rating: v.rating,
                timeSlots: v.timeSlots,
                image: v.image || "https://images.unsplash.com/photo-1519167758481-83f550bb49b3?auto=format&fit=crop&w=900&q=80",
                description: v.description || "",
                features: (v.features || "")
                    .split(",")
                    .map(s => s.trim())
                    .filter(Boolean)
            });
        });
    } catch (err) {
        console.warn("Could not load venues from backend, using fallback list.", err);
    }
}

// =========================================
// Populate Autocomplete Suggestions (Halls & Cities)
// =========================================
function populateSearchSuggestions(datalistId) {
    const dl = document.getElementById(datalistId);
    if (!dl) return;

    const suggestions = new Set();
    MARRIAGE_HALLS.forEach(h => {
        if (h.city) suggestions.add(h.city);
        if (h.hallName) suggestions.add(h.hallName);
    });

    dl.innerHTML = Array.from(suggestions)
        .sort()
        .map(item => `<option value="${escapeHtml(item)}">`)
        .join("");
}

// Auto-initialize on every page
document.addEventListener("DOMContentLoaded", () => {
    initTheme();
    renderAuthNavSlot();
});