// js/utils.js — Shared utilities

const utils = {
  formatPrice(price) {
    if (price === 0) return '<span class="free-badge">FREE</span>';
    return '₹' + Number(price).toLocaleString('en-IN');
  },

  formatDate(dateStr) {
    const date = new Date(dateStr);
    return date.toLocaleDateString('en-IN', { weekday: 'short', day: 'numeric', month: 'short', year: 'numeric' });
  },

  formatTime(timeStr) {
    if (!timeStr) return '';
    const [h, m] = timeStr.split(':');
    const d = new Date(); d.setHours(+h, +m);
    return d.toLocaleTimeString('en-IN', { hour: '2-digit', minute: '2-digit', hour12: true });
  },

  formatDateTime(dtStr) {
    const d = new Date(dtStr);
    return d.toLocaleDateString('en-IN', { day: 'numeric', month: 'short', year: 'numeric' }) +
      ' · ' + d.toLocaleTimeString('en-IN', { hour: '2-digit', minute: '2-digit', hour12: true });
  },

  getAvailabilityBadge(event) {
    const avail = event.totalSeats - event.bookedSeats;
    if (avail <= 0)  return { text: 'Sold Out', cls: 'badge-sold' };
    if (avail <= 15) return { text: `${avail} left`, cls: 'badge-limited' };
    return { text: 'Available', cls: 'badge-avail' };
  },

  showToast(message, type = 'info') {
    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.textContent = message;
    document.body.appendChild(toast);
    setTimeout(() => toast.classList.add('show'), 10);
    setTimeout(() => { toast.classList.remove('show'); setTimeout(() => toast.remove(), 300); }, 3500);
  },

  setLoading(el, loading, text = '') {
    if (loading) {
      el.disabled = true;
      el._orig = el.innerHTML;
      el.innerHTML = `<span class="spinner"></span>${text || 'Loading...'}`;
    } else {
      el.disabled = false;
      el.innerHTML = el._orig || el.innerHTML;
    }
  },

  saveLocal(key, val) { localStorage.setItem(key, JSON.stringify(val)); },
  getLocal(key, fallback = null) {
    try { return JSON.parse(localStorage.getItem(key)) ?? fallback; }
    catch { return fallback; }
  },

  buildEventIcon(icon, color) {
    const colors = {
      Music: '#1D9E75', Tech: '#378ADD', Art: '#D4537E',
      Food: '#D85A30', Sports: '#7F77DD', Wellness: '#639922',
      Culture: '#BA7517', Default: '#888780',
    };
    return { icon: icon || '🎪', color: colors[color] || colors.Default };
  },
};
