# 🎪 EventSpace — Full-Stack Event Booking System

A complete event booking platform with a **Java Spring Boot** backend and a clean **HTML/CSS/JS** frontend.

---

## 📁 Project Structure

```
event-booking-system/
├── backend/                        ← Java Spring Boot (REST API)
│   ├── pom.xml
│   └── src/main/java/com/eventbooking/
│       ├── EventBookingApplication.java
│       ├── model/
│       │   ├── Event.java
│       │   └── Booking.java
│       ├── repository/
│       │   ├── EventRepository.java
│       │   └── BookingRepository.java
│       ├── service/
│       │   ├── EventService.java
│       │   └── BookingService.java
│       ├── controller/
│       │   ├── EventController.java
│       │   └── BookingController.java
│       └── config/
│           ├── WebConfig.java      ← CORS config
│           └── DataSeeder.java     ← Sample data on startup
│
└── frontend/                       ← Static HTML/CSS/JS
    ├── index.html                  ← Homepage (Browse Events)
    ├── css/
    │   └── style.css
    ├── js/
    │   ├── api.js                  ← All API calls
    │   └── utils.js                ← Shared helpers
    └── pages/
        ├── bookings.html           ← My Bookings
        ├── admin.html              ← Admin Panel
        └── event-detail.html      ← Event Detail + Booking
```

---

## ⚙️ Prerequisites

| Tool       | Version   | Download |
|------------|-----------|----------|
| Java JDK   | 17+       | https://adoptium.net |
| Maven      | 3.8+      | https://maven.apache.org |
| Browser    | Any modern| — |

> **Note:** No Node.js required. The frontend is pure HTML/CSS/JS.

---

## 🚀 How to Run

### Step 1 — Start the Backend

```bash
cd event-booking-system/backend
mvn spring-boot:run
```

You should see:
```
✅ Event Booking System is running!
📌 API Base URL : http://localhost:8080/api
🗄️  H2 Console  : http://localhost:8080/h2-console
```

The backend auto-seeds **8 sample events** on first run.

---

### Step 2 — Open the Frontend

Simply open `frontend/index.html` in your browser:

**Option A — Double-click**
```
Double-click: event-booking-system/frontend/index.html
```

**Option B — VS Code Live Server**
1. Install the "Live Server" extension in VS Code
2. Right-click `index.html` → "Open with Live Server"

**Option C — Python HTTP server**
```bash
cd event-booking-system/frontend
python -m http.server 3000
# Open: http://localhost:3000
```

---

## 🌐 REST API Reference

### Events

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/events` | Get all active events |
| GET | `/api/events?search=jazz&category=Music` | Filter events |
| GET | `/api/events/{id}` | Get event by ID |
| GET | `/api/events/categories` | Get all categories |
| POST | `/api/events` | Create new event |
| PUT | `/api/events/{id}` | Update event |
| DELETE | `/api/events/{id}` | Cancel event (soft delete) |

### Bookings

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/bookings` | Create a booking |
| GET | `/api/bookings/my?email=user@email.com` | Get bookings by email |
| GET | `/api/bookings/{reference}` | Get booking by reference |
| GET | `/api/bookings/event/{eventId}` | Get bookings for an event |
| DELETE | `/api/bookings/{reference}/cancel` | Cancel a booking |

### Example: Create Booking

```http
POST http://localhost:8080/api/bookings
Content-Type: application/json

{
  "eventId": 1,
  "fullName": "Rajan Sharma",
  "email": "rajan@example.com",
  "phone": "+91 98765 43210",
  "numberOfTickets": 2
}
```

### Example: Create Event

```http
POST http://localhost:8080/api/events
Content-Type: application/json

{
  "name": "Rock Night",
  "category": "Music",
  "icon": "🎸",
  "date": "2026-05-15",
  "time": "19:00",
  "venue": "Open Air Theatre",
  "location": "Chandigarh",
  "price": 999,
  "totalSeats": 200,
  "description": "A night of classic rock.",
  "organizerName": "Rock Club India"
}
```

---

## 🗄️ Database

- **Development:** H2 in-memory database (auto-configured, no setup needed)
- **H2 Console:** http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:eventdb`
  - Username: `sa` | Password: *(empty)*

### Switch to MySQL (Production)

1. Uncomment MySQL dependency in `pom.xml`
2. In `application.properties`, comment out the H2 block and uncomment the MySQL block:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/eventbooking
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   ```
3. Create database: `CREATE DATABASE eventbooking;`

---

## ✨ Features

### Frontend
- 🏠 **Homepage** — Browse events with live search + category filters
- 📋 **Event Detail** — Full event page with seat progress bar + inline booking
- 🎟️ **My Bookings** — Look up all bookings by email, cancel bookings
- 🛠️ **Admin Panel** — Stats dashboard, create/edit/cancel events, view all bookings
- 📱 **Responsive** — Works on mobile, tablet, and desktop

### Backend
- ✅ Full CRUD for Events
- ✅ Booking creation with seat validation (prevents overbooking)
- ✅ Booking cancellation with seat release
- ✅ Unique booking reference generation
- ✅ Search and filter events
- ✅ CORS enabled for frontend access
- ✅ Sample data seeded on startup
- ✅ Transactional booking to prevent race conditions

---

## 🔧 Customization

- **Change port:** Edit `server.port` in `application.properties`
- **Add categories:** Edit the `<select>` in `admin.html`
- **Styling:** All styles are in `frontend/css/style.css` with CSS variables at the top for easy theming
- **API URL:** If the backend runs on a different port, update `API_BASE` in `frontend/js/api.js`

---

## 🧑‍💻 Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 17, Spring Boot 3.2, Spring Data JPA |
| Database | H2 (dev) / MySQL (prod) |
| ORM | Hibernate |
| Frontend | HTML5, CSS3, Vanilla JS |
| Fonts | Google Fonts (Playfair Display + DM Sans) |
| Build | Maven |
