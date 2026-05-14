// js/api.js — All API calls to the backend

const API_BASE = 'http://localhost:8080/api';

const api = {
  // ── Events ──────────────────────────────────────────────
  async getEvents(params = {}) {
    const query = new URLSearchParams();
    if (params.category) query.set('category', params.category);
    if (params.search)   query.set('search', params.search);
    const res = await fetch(`${API_BASE}/events?${query}`);
    if (!res.ok) throw new Error('Failed to fetch events');
    return res.json();
  },

  async getEvent(id) {
    const res = await fetch(`${API_BASE}/events/${id}`);
    if (!res.ok) throw new Error('Event not found');
    return res.json();
  },

  async getCategories() {
    const res = await fetch(`${API_BASE}/events/categories`);
    if (!res.ok) throw new Error('Failed to fetch categories');
    return res.json();
  },

  async createEvent(data) {
    const res = await fetch(`${API_BASE}/events`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(data),
    });
    const json = await res.json();
    if (!res.ok) throw new Error(json.error || 'Failed to create event');
    return json;
  },

  async updateEvent(id, data) {
    const res = await fetch(`${API_BASE}/events/${id}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(data),
    });
    const json = await res.json();
    if (!res.ok) throw new Error(json.error || 'Failed to update event');
    return json;
  },

  async deleteEvent(id) {
    const res = await fetch(`${API_BASE}/events/${id}`, { method: 'DELETE' });
    const json = await res.json();
    if (!res.ok) throw new Error(json.error || 'Failed to delete event');
    return json;
  },

  // ── Bookings ──────────────────────────────────────────────
  async createBooking(data) {
    const res = await fetch(`${API_BASE}/bookings`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(data),
    });
    const json = await res.json();
    if (!res.ok) throw new Error(json.error || 'Booking failed');
    return json;
  },

  async getMyBookings(email) {
    const res = await fetch(`${API_BASE}/bookings/my?email=${encodeURIComponent(email)}`);
    if (!res.ok) throw new Error('Failed to fetch bookings');
    return res.json();
  },

  async getBooking(reference) {
    const res = await fetch(`${API_BASE}/bookings/${reference}`);
    if (!res.ok) throw new Error('Booking not found');
    return res.json();
  },

  async cancelBooking(reference) {
    const res = await fetch(`${API_BASE}/bookings/${reference}/cancel`, { method: 'DELETE' });
    const json = await res.json();
    if (!res.ok) throw new Error(json.error || 'Cancel failed');
    return json;
  },
};
