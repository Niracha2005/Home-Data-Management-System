// Toggle แผงค้นหา
  const panel = document.getElementById('searchPanel');
  const backdrop = document.getElementById('searchBackdrop');
  const openBtn = document.getElementById('openSearchPanel');
  const closeBtn = document.getElementById('closeSearchPanel');
  const cancelBtn = document.getElementById('cancelSearchPanel');
 
  const openPanel = () => {
    panel.classList.add('open');
    panel.setAttribute('aria-hidden','false');
    backdrop.classList.add('show');
    window.scrollTo({top:0, behavior:'smooth'});
  };
  const closePanel = () => {
    panel.classList.remove('open');
    panel.setAttribute('aria-hidden','true');
    backdrop.classList.remove('show');
  };
 
  openBtn.addEventListener('click', openPanel);
  closeBtn.addEventListener('click', closePanel);
  cancelBtn.addEventListener('click', closePanel);
  backdrop.addEventListener('click', closePanel);
  document.addEventListener('keydown', (e)=>{ if(e.key === 'Escape') closePanel(); });