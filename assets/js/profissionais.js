document.addEventListener('DOMContentLoaded', () => {
  const pins = document.querySelectorAll('.mapa-interativo__pin');
  pins.forEach((pin) => {
    pin.addEventListener('click', () => {
      const nameNode = pin.querySelector('strong');
      const profName = nameNode ? nameNode.innerText : 'Profissional';
      alert(`Abrindo perfil de: ${profName}`);
    });
  });

  const scaleSelect = document.querySelector('select[name="escala"]');
  if (scaleSelect) {
    scaleSelect.addEventListener('change', (e) => {
      const value = e.target.value;
      const btn = document.querySelector('.busca-rapida__form button');
      if (!btn) return;

      if (value === 'grande') {
        btn.style.backgroundColor = 'var(--color-accent)';
        btn.innerText = 'Ver Projetos de Grande Escala';
      } else {
        btn.style.backgroundColor = 'var(--color-primary)';
        btn.innerText = 'Visualizar Profissionais';
      }
    });
  }

  const searchForm = document.querySelector('.busca-rapida__form');
  if (searchForm) {
    searchForm.addEventListener('submit', (e) => {
      const inputs = searchForm.querySelectorAll('input[required]');
      let valid = true;

      inputs.forEach((input) => {
        if (!input.value) {
          input.parentElement.style.borderColor = '#e74c3c';
          valid = false;
        } else {
          input.parentElement.style.borderColor = 'var(--color-border)';
        }
      });

      if (!valid) {
        e.preventDefault();
        console.log('Por favor, preencha todos os campos obrigatorios.');
      }
    });
  }

  const observer = new IntersectionObserver(
    (entries) => {
      entries.forEach((entry) => {
        if (entry.isIntersecting) {
          entry.target.style.opacity = '1';
          entry.target.style.transform = 'translateY(0)';
        }
      });
    },
    { threshold: 0.1 }
  );

  document.querySelectorAll('.prof-card, .testimonial-card').forEach((el) => {
    el.style.opacity = '0';
    el.style.transform = 'translateY(20px)';
    el.style.transition = 'all 0.6s ease-out';
    observer.observe(el);
  });
});



