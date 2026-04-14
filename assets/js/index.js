document.addEventListener('DOMContentLoaded', () => {
  const initCarousel = (id) => {
    const wrapper = document.getElementById(id);
    if (!wrapper) return;

    const track = wrapper.querySelector('.carousel-track') || wrapper.querySelector('.testimonials-track');
    const nextBtn = wrapper.querySelector('.next');
    const prevBtn = wrapper.querySelector('.prev');

    if (!track || !nextBtn || !prevBtn) return;

    let scrollAmount = 0;
    const step = 320;

    nextBtn.addEventListener('click', () => {
      const maxScroll = track.scrollWidth - wrapper.clientWidth;
      if (scrollAmount < maxScroll) {
        scrollAmount += step;
        track.style.transform = `translateX(-${scrollAmount}px)`;
      }
    });

    prevBtn.addEventListener('click', () => {
      if (scrollAmount > 0) {
        scrollAmount -= step;
        track.style.transform = `translateX(-${scrollAmount}px)`;
      }
    });
  };

  initCarousel('pros-carousel');

  const steps = document.querySelectorAll('.sim-step');
  const arrows = document.querySelectorAll('.sim-arrow');

  if (steps.length > 0) {
    const runCycle = () => {
      steps.forEach((step, i) => {
        setTimeout(() => {
          step.style.opacity = '1';
          step.style.transform = 'translateY(0)';
          if (arrows[i]) arrows[i].style.opacity = '1';
        }, i * 800);
      });

      setTimeout(() => {
        steps.forEach((step) => {
          step.style.opacity = '0.3';
        });
        arrows.forEach((arrow) => {
          arrow.style.opacity = '0.3';
        });
        setTimeout(runCycle, 1000);
      }, 5000);
    };

    steps.forEach((step) => {
      step.style.transition = 'all 0.5s ease';
      step.style.opacity = '0.3';
    });

    arrows.forEach((arrow) => {
      arrow.style.transition = 'all 0.5s ease';
      arrow.style.opacity = '0.3';
    });

    runCycle();
  }

  const items = document.querySelectorAll('.timeline-item, .bento-card, .pro-card');
  if (items.length > 0) {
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

    items.forEach((item) => {
      item.style.opacity = '0';
      item.style.transform = 'translateY(30px)';
      item.style.transition = 'all 0.6s ease-out';
      observer.observe(item);
    });
  }
});



