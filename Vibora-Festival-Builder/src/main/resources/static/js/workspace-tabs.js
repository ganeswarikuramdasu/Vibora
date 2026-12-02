// Vibora website workspace: one selected module at a time.
(() => {
  const main = document.querySelector('body.studio-body .studio-container');
  if (!main || !document.querySelector('.v-site-menu')) return;
  const tabs = [...document.querySelectorAll('[data-workspace-tab]')];
  const modules = {
    overview: [document.querySelector('.studio-back'), document.querySelector('.studio-manage-hero'), document.getElementById('studio-overview')],
    registrations: [document.getElementById('module-registrations')],
    events: [document.querySelector('.studio-section-head'), document.getElementById('module-events')],
    operations: [document.getElementById('module-operations')],
    updates: [document.getElementById('module-updates')]
  };
  const moduleNav = document.querySelector('.studio-module-nav');
  if (moduleNav) moduleNav.hidden = true;
  // Announcements form belongs to Announcements, not Activities.
  const events = document.getElementById('module-events');
  const updates = document.getElementById('module-updates');
  const announcementForm = events?.querySelector('form[action$="/announcements"]');
  if (announcementForm && updates) {
    const panel = document.createElement('section');
    panel.className = 'panel workspace-announcement-editor';
    const heading = document.createElement('h2');
    heading.textContent = 'Publish an announcement';
    panel.append(heading, announcementForm);
    updates.prepend(panel);
  }
  const all = [...new Set(Object.values(modules).flat().filter(Boolean))];
  const labels = {overview:'Overview',events:'Activities & tickets',registrations:'Registrations & exports',operations:'Venue & crowd',updates:'Announcements'};
  function show(key, updateHash=true) {
    if (!modules[key]) key='overview';
    all.forEach(el => el.hidden = !modules[key].includes(el));
    tabs.forEach(a => {const active=a.dataset.workspaceTab===key;a.classList.toggle('is-active',active);if(active)a.setAttribute('aria-current','page');else a.removeAttribute('aria-current');});
    const title = document.querySelector('.v-workbar-title');
    if (title) title.textContent = labels[key];
    if (updateHash) history.replaceState(null,'','#'+({overview:'studio-overview',events:'module-events',registrations:'module-registrations',operations:'module-operations',updates:'module-updates'}[key]));
    window.scrollTo({top:0,behavior:'instant'});
  }
  tabs.forEach(a => a.addEventListener('click',e=>{e.preventDefault();show(a.dataset.workspaceTab)}));
  const hashMap={'#studio-overview':'overview','#module-events':'events','#module-registrations':'registrations','#module-operations':'operations','#module-updates':'updates'};
  show(hashMap[location.hash] || 'overview',false);
})();
