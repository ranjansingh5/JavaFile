// Sports Store - JavaScript
// Handles: Navigation, Products rendering, Filters/Sorting, Cart with localStorage, Contact form validation

const STORAGE_KEY = 'sports_store_cart';
const CURRENCY = 'USD';

// Demo product catalog
const PRODUCTS = [
  { id: 'shoe-m-run1', name: "Men's Running Shoes", price: 79.99, category: 'men', image: 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?q=80&w=1470&auto=format&fit=crop' },
  { id: 'shoe-w-run1', name: "Women's Running Shoes", price: 84.99, category: 'women', image: 'https://images.unsplash.com/photo-1520975922284-6c1e2a6bb63b?q=80&w=1470&auto=format&fit=crop' },
  { id: 'jersey-m-football', name: "Men's Football Jersey", price: 59.99, category: 'men', image: 'https://images.unsplash.com/photo-1547347298-4074fc3086f0?q=80&w=1480&auto=format&fit=crop' },
  { id: 'jersey-w-basketball', name: "Women's Basketball Jersey", price: 54.99, category: 'women', image: 'https://images.unsplash.com/photo-1546519638-68e109498ffc?q=80&w=1470&auto=format&fit=crop' },
  { id: 'ball-k-soccer', name: 'Kids Soccer Ball', price: 19.99, category: 'kids', image: 'https://images.unsplash.com/photo-1600971317247-776e9a4ab7cb?q=80&w=1480&auto=format&fit=crop' },
  { id: 'tracksuit-k', name: 'Kids Tracksuit', price: 39.99, category: 'kids', image: 'https://images.unsplash.com/photo-1540574163026-643ea20ade25?q=80&w=1480&auto=format&fit=crop' },
  { id: 'shorts-m-training', name: "Men's Training Shorts", price: 24.99, category: 'men', image: 'https://images.unsplash.com/photo-1592945403244-b3e7cf767b11?q=80&w=1470&auto=format&fit=crop' },
  { id: 'pants-w-yoga', name: "Women's Yoga Pants", price: 29.99, category: 'women', image: 'https://images.unsplash.com/photo-1540206276207-3af25c08abc4?q=80&w=1470&auto=format&fit=crop' },
  { id: 'hoodie-m', name: "Men's Performance Hoodie", price: 49.99, category: 'men', image: 'https://images.unsplash.com/photo-1571907480495-9d1f49f2e86d?q=80&w=1480&auto=format&fit=crop' },
  { id: 'hoodie-w', name: "Women's Performance Hoodie", price: 49.99, category: 'women', image: 'https://images.unsplash.com/photo-1693152799856-b0274ec7ab8c?q=80&w=1480&auto=format&fit=crop' },
  { id: 'sneaker-k', name: 'Kids Sneakers', price: 34.99, category: 'kids', image: 'https://images.unsplash.com/photo-1539185441755-769473a23570?q=80&w=1470&auto=format&fit=crop' },
  { id: 'bottle', name: 'Insulated Water Bottle', price: 14.99, category: 'men', image: 'https://images.unsplash.com/photo-1523365280197-f1783db9fe62?q=80&w=1470&auto=format&fit=crop' },
];

// ---------- Utilities ----------
const formatCurrency = (value) => new Intl.NumberFormat(undefined, { style: 'currency', currency: CURRENCY }).format(value);
const qs = (sel, el = document) => el.querySelector(sel);
const qsa = (sel, el = document) => Array.from(el.querySelectorAll(sel));

function getUrlParams() {
  try { return new URLSearchParams(location.search); } catch { return new URLSearchParams(''); }
}

function addImageFallbackHandlers(root=document) {
  qsa('img', root).forEach(img => {
    img.addEventListener('error', () => {
      if (!img.dataset.fallbackApplied) {
        img.src = './assets/images/placeholder.svg';
        img.dataset.fallbackApplied = 'true';
      }
    }, { once: true });
  });
}

// ---------- Cart State ----------
let cart = [];

function loadCart() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    cart = raw ? JSON.parse(raw) : [];
  } catch {
    cart = [];
  }
}

function saveCart() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(cart));
}

function getCartCount() {
  return cart.reduce((sum, item) => sum + item.quantity, 0);
}

function getCartTotal() {
  return cart.reduce((sum, item) => sum + item.price * item.quantity, 0);
}

function updateCartCountBadge() {
  const badge = qs('#cartCount');
  if (badge) {
    badge.textContent = String(getCartCount());
  }
}

function openCart() {
  qs('#cartOverlay')?.classList.add('active');
  qs('#cartSidebar')?.classList.add('open');
}

function closeCart() {
  qs('#cartOverlay')?.classList.remove('active');
  qs('#cartSidebar')?.classList.remove('open');
}

function renderCart() {
  const container = qs('#cartItems');
  if (!container) return;
  if (cart.length === 0) {
    container.innerHTML = '<p>Your cart is empty.</p>';
  } else {
    container.innerHTML = cart.map((item) => `
      <div class="cart-item" data-id="${item.id}">
        <img src="${item.image}" alt="${item.name}" />
        <div>
          <p class="title">${item.name}</p>
          <p class="sub">${formatCurrency(item.price)}</p>
          <div class="qty-controls">
            <button class="qty-btn" data-action="dec">−</button>
            <input class="qty-input" type="number" min="1" value="${item.quantity}" />
            <button class="qty-btn" data-action="inc">+</button>
          </div>
        </div>
        <div>
          <button class="remove-button" data-action="remove">Remove</button>
        </div>
      </div>
    `).join('');
  }
  const totalEl = qs('#cartTotal');
  if (totalEl) totalEl.textContent = formatCurrency(getCartTotal());
  updateCartCountBadge();
  addImageFallbackHandlers(container);
}

function addToCart(productId) {
  const product = PRODUCTS.find((p) => p.id === productId);
  if (!product) return;
  const existing = cart.find((i) => i.id === productId);
  if (existing) {
    existing.quantity += 1;
  } else {
    cart.push({ id: product.id, name: product.name, price: product.price, image: product.image, quantity: 1 });
  }
  saveCart();
  renderCart();
  // Pulse cart badge
  const badge = qs('#cartCount');
  if (badge) {
    badge.classList.remove('pulse');
    // force reflow to restart animation
    void badge.offsetWidth;
    badge.classList.add('pulse');
  }
  openCart();
}

function removeFromCart(productId) {
  cart = cart.filter((i) => i.id !== productId);
  saveCart();
  renderCart();
}

function updateItemQty(productId, newQty) {
  const item = cart.find((i) => i.id === productId);
  if (!item) return;
  item.quantity = Math.max(1, Number(newQty) || 1);
  saveCart();
  renderCart();
}

// ---------- Rendering: Products ----------
function productCardTemplate(product) {
  return `
    <article class="product-card" data-id="${product.id}">
      <img src="${product.image}" alt="${product.name}" />
      <div class="card-body">
        <h3 class="name">${product.name}</h3>
        <p class="price">${formatCurrency(product.price)}</p>
      </div>
      <div class="card-actions">
        <button class="btn btn-primary btn-add" data-action="add-to-cart">Add to Cart</button>
      </div>
    </article>
  `;
}

function renderFeaturedProducts() {
  const container = qs('#featuredProducts');
  if (!container) return;
  const featured = PRODUCTS.slice(0, 6);
  container.innerHTML = featured.map(productCardTemplate).join('');
  addImageFallbackHandlers(container);
}

function renderShopProducts() {
  const grid = qs('#productsGrid');
  if (!grid) return;
  const params = getUrlParams();
  const initialCategory = params.get('category');

  const categorySelect = qs('#categoryFilter');
  const sortSelect = qs('#sortSelect');

  let filtered = [...PRODUCTS];
  const selectedCategory = (categorySelect?.value || initialCategory || 'all').toLowerCase();
  if (categorySelect && !categorySelect.value && initialCategory) {
    categorySelect.value = initialCategory;
  }
  if (selectedCategory !== 'all') {
    filtered = filtered.filter((p) => p.category === selectedCategory);
  }

  const sortValue = sortSelect?.value || 'default';
  if (sortValue === 'price-asc') filtered.sort((a, b) => a.price - b.price);
  if (sortValue === 'price-desc') filtered.sort((a, b) => b.price - a.price);

  grid.innerHTML = filtered.map(productCardTemplate).join('');
  addImageFallbackHandlers(grid);
}

// ---------- Navigation ----------
function initNavigation() {
  // Mobile nav
  const toggle = qs('#navToggle');
  const links = qs('#navLinks');
  if (toggle && links) {
    toggle.addEventListener('click', () => {
      const expanded = toggle.getAttribute('aria-expanded') === 'true';
      toggle.setAttribute('aria-expanded', String(!expanded));
      links.classList.toggle('open');
    });
  }

  // Dropdown
  const dropdown = qs('.nav-dropdown');
  const dropdownBtn = qs('.nav-dropdown .dropdown-toggle');
  if (dropdown && dropdownBtn) {
    const close = () => dropdown.classList.remove('open');
    dropdownBtn.addEventListener('click', (e) => {
      e.stopPropagation();
      dropdown.classList.toggle('open');
      dropdownBtn.setAttribute('aria-expanded', dropdown.classList.contains('open'));
    });
    document.addEventListener('click', (e) => {
      if (!dropdown.contains(e.target)) close();
    });
  }
}

// ---------- Cart interactions ----------
function initCartUI() {
  qs('#cartButton')?.addEventListener('click', openCart);
  qs('#closeCart')?.addEventListener('click', closeCart);
  qs('#cartOverlay')?.addEventListener('click', closeCart);
  qs('#checkoutBtn')?.addEventListener('click', () => {
    alert('Checkout coming soon!');
  });

  // Event delegation for cart item controls
  qs('#cartItems')?.addEventListener('click', (e) => {
    const target = e.target;
    const itemEl = target.closest('.cart-item');
    if (!itemEl) return;
    const id = itemEl.getAttribute('data-id');
    if (target.matches('[data-action="remove"]')) {
      removeFromCart(id);
    }
    if (target.matches('[data-action="inc"]')) {
      const item = cart.find((i) => i.id === id);
      updateItemQty(id, (item?.quantity || 1) + 1);
    }
    if (target.matches('[data-action="dec"]')) {
      const item = cart.find((i) => i.id === id);
      updateItemQty(id, Math.max(1, (item?.quantity || 1) - 1));
    }
  });

  qs('#cartItems')?.addEventListener('change', (e) => {
    const input = e.target;
    if (!input.classList.contains('qty-input')) return;
    const itemEl = input.closest('.cart-item');
    const id = itemEl?.getAttribute('data-id');
    if (id) updateItemQty(id, Number(input.value));
  });
}

// ---------- Global click: add to cart ----------
document.addEventListener('click', (e) => {
  const target = e.target;
  if (target && target.matches('[data-action="add-to-cart"]')) {
    const card = target.closest('.product-card');
    const id = card?.getAttribute('data-id');
    if (id) addToCart(id);
  }
});

// ---------- Contact form ----------
function initContactForm() {
  const form = qs('#contactForm');
  if (!form) return;
  const nameEl = qs('#name');
  const emailEl = qs('#email');
  const messageEl = qs('#message');
  const statusEl = qs('#formStatus');

  const showError = (el, msg) => {
    const errorEl = qs(`#${el.id}Error`);
    if (errorEl) {
      errorEl.textContent = msg;
      errorEl.classList.add('visible');
    }
    el.setAttribute('aria-invalid', 'true');
  };
  const clearError = (el) => {
    const errorEl = qs(`#${el.id}Error`);
    if (errorEl) errorEl.classList.remove('visible');
    el.removeAttribute('aria-invalid');
  };

  form.addEventListener('submit', (e) => {
    e.preventDefault();
    let valid = true;
    clearError(nameEl); clearError(emailEl); clearError(messageEl);

    if (!nameEl.value || nameEl.value.trim().length < 2) {
      showError(nameEl, 'Please enter your full name.');
      valid = false;
    }
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailPattern.test(emailEl.value)) {
      showError(emailEl, 'Please enter a valid email address.');
      valid = false;
    }
    if (!messageEl.value || messageEl.value.trim().length < 10) {
      showError(messageEl, 'Message should be at least 10 characters.');
      valid = false;
    }

    if (!valid) return;
    statusEl.textContent = 'Thanks! Your message has been sent.';
    form.reset();
  });
}

// ---------- Page bootstrap ----------
function setActiveNav() {
  const page = document.body.getAttribute('data-page');
  const map = { home: './index.html', shop: './shop.html', about: './about.html', contact: './contact.html' };
  qsa('.nav-link').forEach((a) => {
    if (a.getAttribute('href') === map[page]) a.classList.add('active');
    else a.classList.remove('active');
  });
}

function initYear() {
  const yearEl = qs('#year');
  if (yearEl) yearEl.textContent = String(new Date().getFullYear());
}

function initPage() {
  setActiveNav();
  const page = document.body.getAttribute('data-page');
  if (page === 'home') renderFeaturedProducts();
  if (page === 'shop') renderShopProducts();
  if (page === 'contact') initContactForm();

  // Filters listeners (shop)
  qs('#categoryFilter')?.addEventListener('change', renderShopProducts);
  qs('#sortSelect')?.addEventListener('change', renderShopProducts);
  qs('#resetFilters')?.addEventListener('click', () => {
    const cat = qs('#categoryFilter');
    const sort = qs('#sortSelect');
    if (cat) cat.value = 'all';
    if (sort) sort.value = 'default';
    renderShopProducts();
    history.replaceState({}, '', './shop.html');
  });
}

document.addEventListener('DOMContentLoaded', () => {
  loadCart();
  initNavigation();
  initCartUI();
  renderCart();
  updateCartCountBadge();
  initPage();
  initYear();
  document.body.classList.add('page-ready');
  addImageFallbackHandlers(document);
});

