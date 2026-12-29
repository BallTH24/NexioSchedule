/* ==========================================================================
   Nexio Schedule (Thai & Global Edition) · Landing Page Script
   Zero dependencies. Theme / Language (TH/EN) / Scroll / Reveal / Spotlight
   Parallax / 3D Phone Tilt / Counters / Gallery Rail / Live GitHub Stats
   ========================================================================== */
(function () {
  'use strict';

  var root = document.documentElement;
  function $(s, c) { return (c || document).querySelector(s); }
  function $$(s, c) { return Array.prototype.slice.call((c || document).querySelectorAll(s)); }
  var reduce = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
  var fine = window.matchMedia('(hover: hover) and (pointer: fine)').matches;
  function raf(fn) {
    var t = null;
    return function () {
      if (t) return;
      t = requestAnimationFrame(function () { t = null; fn(); });
    };
  }
  function fmt(n) {
    if (n >= 10000) return (n / 1000).toFixed(1).replace(/\.0$/, '') + 'k';
    return n.toLocaleString('en-US');
  }

  /* ==================== Language Switch (TH / EN) ==================== */
  var langToggle = $('#lang-toggle');
  var currentLang = 'th';

  function getSavedLang() {
    var l = null;
    try { l = localStorage.getItem('lang'); } catch (e) {}
    if (l === 'th' || l === 'en') return l;
    return root.getAttribute('lang') === 'en' ? 'en' : 'th';
  }

  function applyLang(lang, save) {
    currentLang = lang === 'en' ? 'en' : 'th';
    root.setAttribute('lang', currentLang);
    if (save) {
      try { localStorage.setItem('lang', currentLang); } catch (e) {}
    }
    $$('[data-th][data-en]').forEach(function (el) {
      var val = el.getAttribute('data-' + currentLang);
      if (val == null) return;
      if (el.hasAttribute('data-html')) {
        el.innerHTML = val;
      } else {
        el.textContent = val;
      }
      if (el.hasAttribute('data-split')) {
        el.setAttribute('aria-label', el.textContent.replace(/\s+/g, ' ').trim());
        el.classList.add('is-in');
      }
    });
    $$('[data-aria-th][data-aria-en]').forEach(function (el) {
      el.setAttribute('aria-label', el.getAttribute('data-aria-' + currentLang));
    });
    $$('[data-alt-th][data-alt-en]').forEach(function (el) {
      el.setAttribute('alt', el.getAttribute('data-alt-' + currentLang));
    });
    var titleEl = $('title[data-th][data-en]');
    if (titleEl) {
      document.title = titleEl.getAttribute('data-' + currentLang);
    }
    var metaDesc = $('meta[name="description"][data-th][data-en]');
    if (metaDesc) {
      metaDesc.setAttribute('content', metaDesc.getAttribute('data-' + currentLang));
    }
    if (langToggle) {
      langToggle.textContent = currentLang === 'th' ? 'EN' : 'ไทย';
      langToggle.setAttribute('aria-label', currentLang === 'th' ? 'Switch to English' : 'สลับเป็นภาษาไทย');
    }
    updateThemeAria();
  }

  /* ==================== Opening Blur Focus Veil ==================== */
  (function () {
    var veil = $('#veil-intro');
    if (!veil) return;
    if (reduce) { veil.remove(); return; }
    var done = function () { if (veil.parentNode) veil.remove(); };
    veil.addEventListener('animationend', done, { once: true });
    setTimeout(done, 2400);
  })();

  /* ==================== Theme Toggle ==================== */
  var toggle = $('#theme-toggle');
  var meta = $('meta[name="theme-color"]');

  function updateThemeAria() {
    if (!toggle) return;
    var isDark = root.getAttribute('data-theme') === 'dark';
    var label = currentLang === 'th'
      ? (isDark ? 'สลับเป็นโหมดสว่าง' : 'สลับเป็นโหมดมืด')
      : (isDark ? 'Switch to light theme' : 'Switch to dark theme');
    toggle.setAttribute('aria-label', label);
    toggle.setAttribute('aria-pressed', String(isDark));
  }

  function paint(t) {
    root.setAttribute('data-theme', t);
    try { localStorage.setItem('theme', t); } catch (e) {}
    if (meta) meta.setAttribute('content', t === 'dark' ? '#070a12' : '#eef2f9');
    updateThemeAria();
  }

  function setTheme(next, x, y) {
    if (reduce || !document.startViewTransition) { paint(next); return; }
    var r = Math.hypot(Math.max(x, window.innerWidth - x), Math.max(y, window.innerHeight - y));
    try {
      var vt = document.startViewTransition(function () { paint(next); });
      vt.ready.then(function () {
        root.animate(
          { clipPath: ['circle(0px at ' + x + 'px ' + y + 'px)', 'circle(' + r + 'px at ' + x + 'px ' + y + 'px)'] },
          { duration: 620, easing: 'cubic-bezier(.22,1,.36,1)', pseudoElement: '::view-transition-new(root)' }
        );
      }).catch(function () {});
    } catch (e) { paint(next); }
  }

  if (toggle) {
    paint(root.getAttribute('data-theme') === 'dark' ? 'dark' : 'light');
    toggle.addEventListener('click', function (e) {
      var r = toggle.getBoundingClientRect();
      setTheme(root.getAttribute('data-theme') === 'dark' ? 'light' : 'dark', r.left + r.width / 2, r.top + r.height / 2);
      e.currentTarget.blur();
    });
  }

  applyLang(getSavedLang(), false);
  if (langToggle) {
    langToggle.addEventListener('click', function (e) {
      applyLang(currentLang === 'th' ? 'en' : 'th', true);
      e.currentTarget.blur();
    });
  }

  /* ==================== Navbar & Scroll State ==================== */
  var navbar = $('#navbar');
  var backTop = $('#back-to-top');
  var sections = $$('main section[id]');
  var navLinks = $$('[data-nav]');
  var dockLinks = $$('[data-dock]');
  var progress = $('.progress');
  var scrollTimeline = !reduce && window.CSS && CSS.supports && CSS.supports('animation-timeline', 'scroll()');

  var onScroll = raf(function () {
    var y = window.scrollY;
    if (navbar) navbar.classList.toggle('is-scrolled', y > 16);
    if (backTop) backTop.classList.toggle('is-show', y > 620);
    if (progress && !scrollTimeline) {
      var max = document.documentElement.scrollHeight - window.innerHeight;
      progress.style.transform = 'scaleX(' + (max > 0 ? Math.min(1, y / max) : 0).toFixed(4) + ')';
    }
    var mid = window.innerHeight * 0.38;
    var active = '';
    sections.forEach(function (s) {
      var r = s.getBoundingClientRect();
      if (r.top <= mid && r.bottom > mid) active = s.id;
    });
    navLinks.forEach(function (a) { a.classList.toggle('is-active', a.getAttribute('data-nav') === active); });
    dockLinks.forEach(function (a) { a.classList.toggle('is-active', a.getAttribute('data-dock') === active); });
  });

  window.addEventListener('scroll', onScroll, { passive: true });
  window.addEventListener('resize', onScroll, { passive: true });
  onScroll();

  if (backTop) {
    backTop.addEventListener('click', function () {
      window.scrollTo({ top: 0, behavior: reduce ? 'auto' : 'smooth' });
    });
  }

  /* ==================== Title Entrance ==================== */
  var titles = $$('[data-split]');

  /* ==================== Scroll Reveal ==================== */
  var revealEls = $$('.feat,.dl-card,.dl-links li,.ask,.sec-head .sec-sub,.sec-kicker');
  var heroFades = $$('.hero-copy [data-fade]');

  function showAll() {
    revealEls.forEach(function (el) { el.classList.add('is-in'); });
    heroFades.forEach(function (el) { el.classList.add('is-in'); });
    titles.forEach(function (el) { el.classList.add('is-in'); });
  }

  if (reduce || !('IntersectionObserver' in window)) {
    showAll();
  } else {
    var io = new IntersectionObserver(function (entries) {
      entries.forEach(function (e) {
        if (!e.isIntersecting) return;
        e.target.classList.add('is-in');
        io.unobserve(e.target);
      });
    }, { rootMargin: '0px 0px -8% 0px', threshold: 0.08 });

    revealEls.forEach(function (el, i) {
      el.classList.add('rv');
      el.style.transitionDelay = ((i % 4) * 70) + 'ms';
      io.observe(el);
    });

    titles.forEach(function (el) { io.observe(el); });

    var heroTitle = $('.hero-title');
    setTimeout(function () {
      if (heroTitle) heroTitle.classList.add('is-in');
      heroFades.forEach(function (el, i) {
        el.style.transitionDelay = (260 + i * 90) + 'ms';
        el.classList.add('is-in');
      });
    }, 120);
  }

  /* ==================== Cursor Spotlight on Glass Cards ==================== */
  if (fine && !reduce) {
    $$('.spot').forEach(function (card) {
      var set = raf(function (e) {
        var r = card.getBoundingClientRect();
        card.style.setProperty('--mx', (e.clientX - r.left).toFixed(1) + 'px');
        card.style.setProperty('--my', (e.clientY - r.top).toFixed(1) + 'px');
      });
      card.addEventListener('pointermove', set, { passive: true });
    });
  }

  /* ==================== Parallax ==================== */
  var parallaxEls = $$('[data-parallax]');
  if (parallaxEls.length && !reduce) {
    var applyParallax = raf(function () {
      var vh = window.innerHeight;
      var on = window.innerWidth > 720;
      parallaxEls.forEach(function (el) {
        var k = parseFloat(el.getAttribute('data-parallax')) || 0;
        var offset = on ? (el.getBoundingClientRect().top + el.getBoundingClientRect().height / 2 - vh / 2) * k : 0;
        if (el.id === 'phone') { el.style.setProperty('--py', offset.toFixed(1) + 'px'); return; }
        el.style.transform = on ? 'translate3d(0,' + offset.toFixed(1) + 'px,0)' : '';
      });
    });
    window.addEventListener('scroll', applyParallax, { passive: true });
    window.addEventListener('resize', applyParallax, { passive: true });
    applyParallax();
  }

  /* ==================== 3D Phone Tilt ==================== */
  var stage = $('#hero-stage');
  var phone = $('#phone');
  if (stage && phone && fine && !reduce) {
    var tx = 0, ty = 0, cx = 0, cy = 0, running = false;

    function tick() {
      cx += (tx - cx) * 0.1;
      cy += (ty - cy) * 0.1;
      phone.style.setProperty('--ry', cx.toFixed(2) + 'deg');
      phone.style.setProperty('--rx', cy.toFixed(2) + 'deg');
      if (Math.abs(tx - cx) > 0.05 || Math.abs(ty - cy) > 0.05) {
        requestAnimationFrame(tick);
      } else {
        running = false;
      }
    }

    stage.addEventListener('pointermove', function (e) {
      var r = stage.getBoundingClientRect();
      var nx = (e.clientX - r.left) / r.width - 0.5;
      var ny = (e.clientY - r.top) / r.height - 0.5;
      tx = nx * 14;
      ty = -ny * 12;
      if (!running) { running = true; requestAnimationFrame(tick); }
    }, { passive: true });

    stage.addEventListener('pointerleave', function () {
      tx = 0; ty = 0;
      if (!running) { running = true; requestAnimationFrame(tick); }
    });
  }

  /* ==================== Animated Counters ==================== */
  function countTo(el, to, suffix) {
    if (!el) return;
    suffix = suffix || '';
    if (reduce || to <= 0) { el.textContent = fmt(to) + suffix; return; }
    var start = performance.now();
    var dur = 1100;
    (function step(now) {
      var p = Math.min(1, (now - start) / dur);
      var e = 1 - Math.pow(1 - p, 4);
      el.textContent = fmt(Math.round(to * e)) + suffix;
      if (p < 1) requestAnimationFrame(step);
    })(start);
  }

  var stats = $('.stats');
  var starsEl = $('#stars-count');
  var dlEl = $('#downloads-count');
  var statsSeen = false;

  function runStats() {
    if (statsSeen) return;
    statsSeen = true;
    $$('.stats dd').forEach(function (dd) {
      var m = dd.textContent.trim().match(/^([\d,]+)(.*)$/);
      if (m) countTo(dd, parseInt(m[1].replace(/,/g, ''), 10), m[2]);
    });
  }

  if (stats && 'IntersectionObserver' in window && !reduce) {
    var sio = new IntersectionObserver(function (entries) {
      if (entries[0].isIntersecting) { runStats(); sio.disconnect(); }
    }, { threshold: 0.3 });
    sio.observe(stats);
  }

  /* ==================== Live GitHub Stats ==================== */
  (function () {
    var verEls = [$('#app-version'), $('#app-version-2')];
    var sizeEl = $('#apk-size');
    if (!starsEl && !dlEl) return;

    var KEY = 'gh_stats_ballth24_v1';
    var TTL = 30 * 60 * 1000;

    function render(d, animate) {
      if (animate && statsSeen) {
        countTo(starsEl, d.stars);
        countTo(dlEl, d.downloads);
      } else {
        if (starsEl) starsEl.textContent = fmt(d.stars);
        if (dlEl) dlEl.textContent = fmt(d.downloads);
      }
      if (d.tag) verEls.forEach(function (el) { if (el) el.textContent = d.tag; });
      if (sizeEl && d.size) {
        sizeEl.textContent = (d.size / 1048576).toFixed(1) + ' MB';
      }
    }

    function fail() {
      try {
        var stale = JSON.parse(localStorage.getItem(KEY));
        if (stale) { render(stale, false); return; }
      } catch (e) {}
    }

    try {
      var cached = JSON.parse(sessionStorage.getItem(KEY) || localStorage.getItem(KEY) || 'null');
      if (cached && Date.now() - cached.ts < TTL) { render(cached, false); return; }
    } catch (e) {}

    var ctrl = window.AbortController ? new AbortController() : null;
    var timer = ctrl ? setTimeout(function () { ctrl.abort(); }, 6000) : null;

    fetch('https://api.github.com/repos/BallTH24/NexioSchedule', ctrl ? { signal: ctrl.signal } : {})
      .then(function (r) { if (!r.ok) throw new Error(r.status); return r.json(); })
      .then(function (repo) {
        return fetch('https://api.github.com/repos/BallTH24/NexioSchedule/releases', ctrl ? { signal: ctrl.signal } : {})
          .then(function (r) { return r.ok ? r.json() : []; })
          .then(function (rel) {
            var dl = 0;
            if (Array.isArray(rel)) rel.forEach(function (x) { (x.assets || []).forEach(function (a) { dl += a.download_count || 0; }); });
            var tag = Array.isArray(rel) && rel[0] && rel[0].tag_name ? rel[0].tag_name : '';
            var size = 0;
            if (Array.isArray(rel) && rel[0]) {
              (rel[0].assets || []).forEach(function (a) {
                if (/\.apk$/i.test(a.name || '') && (a.size || 0) > size) size = a.size;
              });
            }
            var data = { stars: repo.stargazers_count || 0, downloads: dl, tag: tag, size: size, ts: Date.now() };
            render(data, true);
            try {
              sessionStorage.setItem(KEY, JSON.stringify(data));
              localStorage.setItem(KEY, JSON.stringify(data));
            } catch (e) {}
          });
      })
      .catch(fail)
      .finally(function () { if (timer) clearTimeout(timer); });
  })();

  /* ==================== Horizontal Screenshot Gallery Rail ==================== */
  (function () {
    var rail = $('#rail');
    var track = $('#rail-track');
    var idxEl = $('#rail-index');
    var prev = $('#rail-prev');
    var next = $('#rail-next');
    if (!rail || !track) return;
    var shots = $$('.shot', track);
    var total = shots.length;
    var pin = false;
    var maxShift = 0;
    var current = 0;

    function setIndex(i) {
      current = Math.max(0, Math.min(total - 1, i));
      if (idxEl) idxEl.textContent = String(current + 1);
      if (prev) prev.disabled = current === 0;
      if (next) next.disabled = current === total - 1;
    }

    function measure() {
      maxShift = pin
        ? Math.max(0, track.scrollWidth - window.innerWidth)
        : Math.max(0, track.scrollWidth - track.clientWidth);
    }

    function update() {
      if (!pin) {
        var mid = window.innerWidth / 2;
        var best = 0;
        var bestD = Infinity;
        shots.forEach(function (s, i) {
          var r = s.getBoundingClientRect();
          var d = Math.abs(r.left + r.width / 2 - mid);
          if (d < bestD) { bestD = d; best = i; }
        });
        setIndex(best);
        return;
      }
      var r = rail.getBoundingClientRect();
      var range = rail.offsetHeight - window.innerHeight;
      var p = range > 0 ? Math.min(1, Math.max(0, -r.top / range)) : 0;
      track.style.transform = 'translate3d(' + (-p * maxShift).toFixed(1) + 'px,0,0)';
      setIndex(Math.round(p * (total - 1)));
    }

    function setup() {
      var want = !reduce && window.innerWidth > 720;
      if (want) {
        track.style.transform = '';
        if (track.scrollWidth - window.innerWidth < 40) want = false;
      }
      if (want !== pin) {
        pin = want;
        rail.classList.toggle('is-pinned', pin);
        if (!pin) { track.style.transform = ''; track.scrollLeft = 0; }
      }
      measure();
      update();
    }

    function go(i) {
      i = Math.max(0, Math.min(total - 1, i));
      if (pin) {
        var range = rail.offsetHeight - window.innerHeight;
        var railTop = rail.getBoundingClientRect().top + window.scrollY;
        var top = railTop + (total > 1 ? (i / (total - 1)) * range : 0);
        window.scrollTo({ top: top, behavior: reduce ? 'auto' : 'smooth' });
      } else {
        var pad = parseFloat(getComputedStyle(track).paddingLeft) || 0;
        track.scrollTo({ left: Math.max(0, shots[i].offsetLeft - pad), behavior: reduce ? 'auto' : 'smooth' });
      }
    }

    if (prev) prev.addEventListener('click', function () { go(current - 1); });
    if (next) next.addEventListener('click', function () { go(current + 1); });

    window.addEventListener('keydown', function (e) {
      if (e.key !== 'ArrowLeft' && e.key !== 'ArrowRight') return;
      var r = rail.getBoundingClientRect();
      if (r.top > window.innerHeight * 0.8 || r.bottom < window.innerHeight * 0.2) return;
      if (document.activeElement && /INPUT|TEXTAREA|SELECT/.test(document.activeElement.tagName)) return;
      e.preventDefault();
      go(current + (e.key === 'ArrowRight' ? 1 : -1));
    });

    var onRailScroll = raf(update);
    window.addEventListener('scroll', onRailScroll, { passive: true });
    track.addEventListener('scroll', onRailScroll, { passive: true });
    window.addEventListener('resize', raf(setup));
    if (document.fonts && document.fonts.ready) document.fonts.ready.then(raf(setup));
    setup();
    setIndex(0);
  })();

  /* ==================== Subpage Mobile Menu Fallback ==================== */
  (function () {
    var btn = $('#hamburger');
    var menu = $('#mobile-menu');
    if (!btn || !menu || btn.dataset.bound) return;
    btn.dataset.bound = '1';
    btn.addEventListener('click', function () {
      var open = menu.classList.toggle('is-open');
      btn.classList.toggle('is-open', open);
      btn.setAttribute('aria-expanded', String(open));
      menu.setAttribute('aria-hidden', String(!open));
    });
  })();
})();
